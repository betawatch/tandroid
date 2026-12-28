// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class efc extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static efc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (efc) TLObject.TLdeserialize("MessageExtendedMedia", i != -1386050360 ? i != -297296796 ? null : new ffc() : new gfc(), inputSerializedData, i, z);
    }
}
