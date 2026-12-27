// default package

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c31 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final ui9 f;

    public c31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, ui9 ui9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = ui9Var;
    }

    public final qi a(j21 j21Var, i21 i21Var) {
        mjd mjdVar = new mjd();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = j21Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i = j21Var.b;
        if (i != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i;
            tL_inputGroupCallStream.video_quality = j21Var.d;
        }
        mjdVar.location = tL_inputGroupCallStream;
        mjdVar.offset = 0L;
        mjdVar.limit = i != 0 ? TLObject.FLAG_19 : 131072;
        return new qi(this, ConnectionsManager.getInstance(this.a).sendRequest(mjdVar, new a31(this, i21Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(w11 w11Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new hv(w11Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
        } else {
            egd egdVar = new egd();
            egdVar.call = this.b;
            ConnectionsManager.getInstance(i).sendRequest(egdVar, new n(this, w11Var, (byte) 29), 2, 2, this.c);
        }
    }
}
