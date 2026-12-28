// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class qzb extends TLObject {
    public byte[] bytes;
    public int chat_id;
    public int date;
    public mzb file;

    public static qzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qzb) TLObject.TLdeserialize("EncryptedMessage", i != -317144808 ? i != 594758406 ? null : new szb() : new rzb(), inputSerializedData, i, z);
    }
}
