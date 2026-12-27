// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class rlc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static rlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        tlc tlcVar;
        if (i == -1071681560) {
            tlcVar = new tlc();
        } else if (i == -130358751) {
            slc slcVar = new slc();
            slcVar.dialogs = new ArrayList<>();
            slcVar.messages = new ArrayList<>();
            slcVar.chats = new ArrayList<>();
            slcVar.users = new ArrayList<>();
            tlcVar = slcVar;
        } else if (i != 1153080793) {
            tlcVar = null;
        } else {
            ulc ulcVar = new ulc();
            ulcVar.dialogs = new ArrayList<>();
            ulcVar.messages = new ArrayList<>();
            ulcVar.chats = new ArrayList<>();
            ulcVar.users = new ArrayList<>();
            tlcVar = ulcVar;
        }
        return (rlc) TLObject.TLdeserialize("messages.SavedDialogs", tlcVar, inputSerializedData, i, z);
    }
}
