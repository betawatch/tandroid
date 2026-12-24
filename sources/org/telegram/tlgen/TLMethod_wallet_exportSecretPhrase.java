package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_wallet_exportSecretPhrase extends TLMethod<TL_wallet.secretPhraseParts> {
    private int flags;
    public TLRPC.InputCheckPasswordSRP password;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1871197780);
        int flag = TLObject.setFlag(this.flags, 1, this.password != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.password.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.secretPhraseParts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.secretPhraseParts.TLdeserialize(inputSerializedData, i, z);
    }
}
