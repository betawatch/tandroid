// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kod extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static kod a(InputSerializedData inputSerializedData, int i, boolean z) {
        mod modVar;
        if (i == -1071681560) {
            modVar = new mod();
        } else if (i == -130358751) {
            lod lodVar = new lod();
            lodVar.dialogs = new ArrayList<>();
            lodVar.messages = new ArrayList<>();
            lodVar.chats = new ArrayList<>();
            lodVar.users = new ArrayList<>();
            modVar = lodVar;
        } else if (i != 1153080793) {
            modVar = null;
        } else {
            nod nodVar = new nod();
            nodVar.dialogs = new ArrayList<>();
            nodVar.messages = new ArrayList<>();
            nodVar.chats = new ArrayList<>();
            nodVar.users = new ArrayList<>();
            modVar = nodVar;
        }
        return (kod) TLObject.TLdeserialize("messages.SavedDialogs", modVar, inputSerializedData, i, z);
    }
}
