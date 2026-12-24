package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_channels_getParticipant extends TLMethod<TLRPC.TL_channels_channelParticipant> {
    public TLRPC.InputChannel channel;
    public TLRPC.InputPeer participant;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1599378234);
        this.channel.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_channels_channelParticipant deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_channels_channelParticipant.TLdeserialize(inputSerializedData, i, z);
    }
}
