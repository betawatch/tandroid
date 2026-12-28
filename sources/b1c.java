// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class b1c extends TLObject {
    public int date;
    public boolean from_admin;
    public cic from_id;
    public int id;
    public TLRPC.TL_textWithEntities message;
    public long paid_message_stars;

    public static b1c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (b1c) TLObject.TLdeserialize("GroupCallMessage", i != -1870862194 ? i != 445316222 ? null : new c1c() : new TLRPC.TL_groupCallMessage_layer216(), inputSerializedData, i, z);
    }
}
