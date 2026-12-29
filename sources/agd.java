// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class agd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static agd a(InputSerializedData inputSerializedData, int i, boolean z) {
        dgd dgdVar;
        if (i == -1071681560) {
            dgdVar = new dgd();
        } else if (i == -130358751) {
            cgd cgdVar = new cgd();
            cgdVar.dialogs = new ArrayList<>();
            cgdVar.messages = new ArrayList<>();
            cgdVar.chats = new ArrayList<>();
            cgdVar.users = new ArrayList<>();
            dgdVar = cgdVar;
        } else if (i != 1153080793) {
            dgdVar = null;
        } else {
            egd egdVar = new egd();
            egdVar.dialogs = new ArrayList<>();
            egdVar.messages = new ArrayList<>();
            egdVar.chats = new ArrayList<>();
            egdVar.users = new ArrayList<>();
            dgdVar = egdVar;
        }
        return (agd) TLObject.TLdeserialize("messages.SavedDialogs", dgdVar, inputSerializedData, i, z);
    }
}
