package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class TLMethod_wallet_fetchEncryptedSecretPhrasePart extends TLMethod<TL_wallet.encryptedSecretPhrasePart> {
    public byte[] public_key;
    public String token;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-180804145);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeByteArray(this.public_key);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.encryptedSecretPhrasePart deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.encryptedSecretPhrasePart.TLdeserialize(inputSerializedData, i, z);
    }
}
