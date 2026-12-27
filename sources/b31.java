// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b31 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final uj9 f;

    public b31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, uj9 uj9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = uj9Var;
    }

    public final qi a(i21 i21Var, h21 h21Var) {
        cid cidVar = new cid();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = i21Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i = i21Var.b;
        if (i != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i;
            tL_inputGroupCallStream.video_quality = i21Var.d;
        }
        cidVar.location = tL_inputGroupCallStream;
        cidVar.offset = 0L;
        cidVar.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new qi(this, ConnectionsManager.getInstance(this.a).sendRequest(cidVar, new z21(this, h21Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(v11 v11Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new hv(v11Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            ued uedVar = new ued();
            uedVar.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(uedVar, new n(this, v11Var, (byte) 29), 2, 2, this.c);
        }
    }
}
