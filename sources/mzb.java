// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class mzb extends TLObject {
    public long access_hash;
    public int dc_id;
    public long id;
    public int key_fingerprint;
    public long size;

    public static mzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mzb) TLObject.TLdeserialize("EncryptedFile", i != -1476358952 ? i != -1038136962 ? i != 1248893260 ? null : new pzb() : new ozb() : new nzb(), inputSerializedData, i, z);
    }
}
