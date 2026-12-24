package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_communities_toggleParticipantBanned extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputChannel community;
    private int flags;
    public TLRPC.InputPeer participant;
    public boolean unban;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1721258737);
        int flag = TLObject.setFlag(this.flags, 1, this.unban);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.community.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
