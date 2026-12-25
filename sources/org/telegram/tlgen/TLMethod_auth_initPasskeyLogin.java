package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_auth_initPasskeyLogin extends TLMethod<TL_account.passkeyLoginOptions> {
    public String api_hash;
    public int api_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1368051895);
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.passkeyLoginOptions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.passkeyLoginOptions.TLdeserialize(inputSerializedData, i, z);
    }
}
