// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dpb extends tnb {
    public TLRPC.ChannelParticipant new_participant;
    public TLRPC.ChannelParticipant prev_participant;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionParticipantToggleAdmin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-714643696);
        this.prev_participant.serializeToStream(outputSerializedData);
        this.new_participant.serializeToStream(outputSerializedData);
    }
}
