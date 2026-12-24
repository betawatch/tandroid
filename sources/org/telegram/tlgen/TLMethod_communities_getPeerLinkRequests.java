package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class TLMethod_communities_getPeerLinkRequests extends TLMethod<TL_communities.PeerLinkRequests> {
    public TLRPC.InputChannel community;
    public int limit;
    public String offset;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1820904636);
        this.community.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_communities.PeerLinkRequests deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_communities.PeerLinkRequests.TLdeserialize(inputSerializedData, i, z);
    }
}
