// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class toc extends TLObject {
    public bnc added_by;
    public int date;
    public v2c input_media;
    public mfc media;
    public byte[] option;
    public long shuffle_hash;
    public TLRPC.TL_textWithEntities text = new TLRPC.TL_textWithEntities();
    public int unshuffled_index;

    public static toc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject zocVar;
        switch (i) {
            case -15277366:
                zocVar = new zoc();
                break;
            case 429911446:
                zocVar = new woc();
                break;
            case 1266514026:
                zocVar = new xoc();
                break;
            case 1823064809:
                zocVar = new yoc();
                break;
            default:
                zocVar = null;
                break;
        }
        return (toc) TLObject.TLdeserialize("PollAnswer", zocVar, inputSerializedData, i, z);
    }
}
