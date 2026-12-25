package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_account_getTmpPassword extends TLMethod<TL_account.tmpPassword> {
    public TLRPC.InputCheckPasswordSRP password;
    public int period;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1151208273);
        this.password.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.period);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.tmpPassword deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.tmpPassword.TLdeserialize(inputSerializedData, i, z);
    }
}
