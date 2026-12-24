package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_account_sendVerifyEmailCode extends TLMethod<TL_account.sentEmailCode> {
    public String email;
    public TLRPC.EmailVerifyPurpose purpose;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730136133);
        this.purpose.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.email);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.sentEmailCode deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.sentEmailCode.TLdeserialize(inputSerializedData, i, z);
    }
}
