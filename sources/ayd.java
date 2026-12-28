// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ayd extends TLMethod {
    public boolean exclude_pinned;
    public int flags;
    public int folder_id;
    public long hash;
    public int limit;
    public int offset_date;
    public int offset_id;
    public p5c offset_peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ebd) TLObject.TLdeserialize("messages.Dialogs", i != -780898236 ? i != -253500010 ? i != 771611027 ? null : new fbd() : new gbd() : new hbd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getDialogs";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1594569905);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_pinned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        outputSerializedData.writeInt32(this.offset_date);
        outputSerializedData.writeInt32(this.offset_id);
        this.offset_peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
