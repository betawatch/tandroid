package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_account_getPasskeys extends TLMethod<TL_account.Passkeys> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-367063982);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.Passkeys deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.Passkeys.TLdeserialize(inputSerializedData, i, z);
    }
}
