// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class nbd extends TLObject {
    public static nbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        nbd nbdVar;
        if (i != -2011186869) {
            nbdVar = i != 1874111879 ? null : new pbd();
        } else {
            obd obdVar = new obd();
            obdVar.groups = new ArrayList<>();
            nbdVar = obdVar;
        }
        return (nbd) TLObject.TLdeserialize("messages.EmojiGroups", nbdVar, inputSerializedData, i, z);
    }
}
