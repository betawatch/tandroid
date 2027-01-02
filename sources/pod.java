// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class pod extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static pod a(InputSerializedData inputSerializedData, int i, boolean z) {
        rod rodVar;
        if (i == -1071681560) {
            rodVar = new rod();
        } else if (i == -130358751) {
            qod qodVar = new qod();
            qodVar.dialogs = new ArrayList<>();
            qodVar.messages = new ArrayList<>();
            qodVar.chats = new ArrayList<>();
            qodVar.users = new ArrayList<>();
            rodVar = qodVar;
        } else if (i != 1153080793) {
            rodVar = null;
        } else {
            sod sodVar = new sod();
            sodVar.dialogs = new ArrayList<>();
            sodVar.messages = new ArrayList<>();
            sodVar.chats = new ArrayList<>();
            sodVar.users = new ArrayList<>();
            rodVar = sodVar;
        }
        return (pod) TLObject.TLdeserialize("messages.SavedDialogs", rodVar, inputSerializedData, i, z);
    }
}
