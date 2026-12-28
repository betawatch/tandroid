// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class udd extends TLObject {
    public int date;
    public mzb file;

    public static udd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (udd) TLObject.TLdeserialize("messages.SentEncryptedMessage", i != -1802240206 ? i != 1443858741 ? null : new vdd((byte) 1) : new vdd((byte) 0), inputSerializedData, i, z);
    }
}
