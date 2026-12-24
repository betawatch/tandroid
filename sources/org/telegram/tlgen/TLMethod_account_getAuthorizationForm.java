package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_account_getAuthorizationForm extends TLMethod<TL_account.authorizationForm> {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1456907910);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.scope);
        outputSerializedData.writeString(this.public_key);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.authorizationForm deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.authorizationForm.TLdeserialize(inputSerializedData, i, z);
    }
}
