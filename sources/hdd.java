// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class hdd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static hdd a(InputSerializedData inputSerializedData, int i, boolean z) {
        jdd jddVar;
        if (i == -1071681560) {
            jddVar = new jdd();
        } else if (i == -130358751) {
            idd iddVar = new idd();
            iddVar.dialogs = new ArrayList<>();
            iddVar.messages = new ArrayList<>();
            iddVar.chats = new ArrayList<>();
            iddVar.users = new ArrayList<>();
            jddVar = iddVar;
        } else if (i != 1153080793) {
            jddVar = null;
        } else {
            kdd kddVar = new kdd();
            kddVar.dialogs = new ArrayList<>();
            kddVar.messages = new ArrayList<>();
            kddVar.chats = new ArrayList<>();
            kddVar.users = new ArrayList<>();
            jddVar = kddVar;
        }
        return (hdd) TLObject.TLdeserialize("messages.SavedDialogs", jddVar, inputSerializedData, i, z);
    }
}
