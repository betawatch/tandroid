package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_wallet_tonConnectCreateSession extends TLMethod<TL_wallet.tonConnectSession> {
    public String dapp_client_id;
    public String manifest_url;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-862777274);
        outputSerializedData.writeString(this.dapp_client_id);
        outputSerializedData.writeString(this.manifest_url);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.tonConnectSession deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
    }
}
