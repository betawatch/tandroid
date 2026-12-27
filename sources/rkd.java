// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rkd extends TLMethod {
    public String dapp_client_id;
    private int flags;
    public Long session_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        arc arcVar;
        if (-2050952924 != i) {
            arcVar = null;
        } else {
            arcVar = new arc();
            arcVar.requests = new ArrayList<>();
        }
        return (arc) TLObject.TLdeserialize("wallet.tonConnectPending", arcVar, inputSerializedData, i, z);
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
