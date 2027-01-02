// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nwb extends TLObject {
    public int date;
    public boolean from_admin;
    public ylc from_id;
    public int id;
    public h1d message;
    public long paid_message_stars;

    public static nwb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nwb) TLObject.TLdeserialize("GroupCallMessage", i != -1870862194 ? i != 445316222 ? null : new owb() : new TLRPC.TL_groupCallMessage_layer216(), inputSerializedData, i, z);
    }
}
