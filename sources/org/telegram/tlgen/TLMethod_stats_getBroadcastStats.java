package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_stats_getBroadcastStats extends TLMethod<TL_stats.TL_broadcastStats> {
    public TLRPC.InputChannel channel;
    public boolean dark;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1421720550);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stats.TL_broadcastStats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.TL_broadcastStats.TLdeserialize(inputSerializedData, i, z);
    }
}
