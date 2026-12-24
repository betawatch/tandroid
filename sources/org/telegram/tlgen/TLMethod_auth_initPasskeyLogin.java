package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
