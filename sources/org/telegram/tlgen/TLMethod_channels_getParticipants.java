package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_channels_getParticipants extends TLMethod<TLRPC.channels_ChannelParticipants> {
    public TLRPC.InputChannel channel;
    public TLRPC.ChannelParticipantsFilter filter;
    public long hash;
    public int limit;
    public int offset;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2010044880);
        this.channel.serializeToStream(outputSerializedData);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.channels_ChannelParticipants deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.channels_ChannelParticipants.TLdeserialize(inputSerializedData, i, z);
    }
}
