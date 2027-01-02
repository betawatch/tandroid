// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class boc extends TLObject {
    public ylc added_by;
    public int date;
    public c1c input_media;
    public fec media;
    public byte[] option;
    public long shuffle_hash;
    public h1d text = new h1d();
    public int unshuffled_index;

    public static boc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject hocVar;
        switch (i) {
            case -15277366:
                hocVar = new hoc((byte) 1);
                break;
            case 429911446:
                hocVar = new foc();
                break;
            case 1266514026:
                hocVar = new goc();
                break;
            case 1823064809:
                hocVar = new hoc((byte) 0);
                break;
            default:
                hocVar = null;
                break;
        }
        return (boc) TLObject.TLdeserialize("PollAnswer", hocVar, inputSerializedData, i, z);
    }
}
