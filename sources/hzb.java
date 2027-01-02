// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hzb extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static hzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hzb) TLObject.TLdeserialize("InputDocument", i != 448771445 ? i != 1928391342 ? null : new izb((byte) 1) : new izb((byte) 0), inputSerializedData, i, z);
    }
}
