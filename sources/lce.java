// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lce extends TLMethod {
    public String dapp_client_id;
    private int flags;
    public Long session_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        jjd jjdVar;
        if (-2050952924 != i) {
            jjdVar = null;
        } else {
            jjdVar = new jjd();
            jjdVar.requests = new ArrayList<>();
        }
        return (jjd) TLObject.TLdeserialize("wallet.tonConnectPending", jjdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectGetPending";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(296673381);
        int flag = TLObject.setFlag(this.flags, 1, this.dapp_client_id != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.session_id != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.dapp_client_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.session_id.longValue());
        }
    }
}
