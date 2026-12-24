// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cvd extends ttd implements ec5, fc5 {
    public static final n46 l = hvd.a;
    public final Context c;
    public final rq9 d;
    public final n46 e;
    public final Set f;
    public final am4 i;
    public t3b j;
    public qud k;

    public cvd(Context context, rq9 rq9Var, am4 am4Var) {
        super((byte) 1);
        this.c = context;
        this.d = rq9Var;
        this.i = am4Var;
        this.f = (Set) am4Var.b;
        this.e = l;
    }

    @Override // ttd
    public final void U(wvd wvdVar) {
        this.d.post(new f25((Object) this, (Object) wvdVar, false, (byte) 16));
    }

    @Override // ec5
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // fc5
    public final void onConnectionFailed(vx2 vx2Var) {
        this.k.b(vx2Var);
    }

    @Override // ec5
    public final void onConnectionSuspended(int i) {
        qud qudVar = this.k;
        oud oudVar = (oud) qudVar.f.s.get(qudVar.b);
        if (oudVar != null) {
            if (oudVar.k) {
                oudVar.k(new vx2(17, null, null));
            } else {
                oudVar.onConnectionSuspended(i);
            }
        }
    }
}
