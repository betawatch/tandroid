// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lkd extends TLMethod {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (x2d) TLObject.TLdeserialize("account.authorizationForm", -1389486888 != i ? null : new x2d(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getAuthorizationForm";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1456907910);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.scope);
        outputSerializedData.writeString(this.public_key);
    }
}
