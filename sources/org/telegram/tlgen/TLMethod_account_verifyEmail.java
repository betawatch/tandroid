package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_account_verifyEmail extends TLMethod<TL_account.EmailVerified> {
    public TLRPC.EmailVerifyPurpose purpose;
    public TLRPC.EmailVerification verification;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(53322959);
        this.purpose.serializeToStream(outputSerializedData);
        this.verification.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.EmailVerified deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.EmailVerified.TLdeserialize(inputSerializedData, i, z);
    }
}
