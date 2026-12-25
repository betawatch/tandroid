package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class TLMethod_help_getPeerProfileColors extends TLMethod<TLRPC.help_PeerColors> {
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1412453891);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.help_PeerColors deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_PeerColors.TLdeserialize(inputSerializedData, i, z);
    }
}
