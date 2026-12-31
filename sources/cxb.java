// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class cxb extends TLObject {
    public byte[] bytes;
    public int chat_id;
    public int date;
    public ywb file;

    public static cxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cxb) TLObject.TLdeserialize("EncryptedMessage", i != -317144808 ? i != 594758406 ? null : new exb() : new dxb(), inputSerializedData, i, z);
    }
}
