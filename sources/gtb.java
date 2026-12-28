// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gtb extends esb {
    public String new_rank;
    public String prev_rank;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionParticipantEditRank";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.prev_rank = inputSerializedData.readString(z);
        this.new_rank = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1476834540);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.prev_rank);
        outputSerializedData.writeString(this.new_rank);
    }
}
