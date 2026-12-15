// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cid extends tgd implements i65, j65 {
    public static final dy5 l = hid.a;
    public final Context c;
    public final di9 d;
    public final dy5 e;
    public final Set f;
    public final hh4 i;
    public lua j;
    public qhd k;

    public cid(Context context, di9 di9Var, hh4 hh4Var) {
        super((byte) 1);
        this.c = context;
        this.d = di9Var;
        this.i = hh4Var;
        this.f = (Set) hh4Var.b;
        this.e = l;
    }

    @Override // tgd
    public final void U(wid widVar) {
        this.d.post(new p1e((Object) this, (Object) widVar, false, (byte) 13));
    }

    @Override // i65
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // j65
    public final void onConnectionFailed(mv2 mv2Var) {
        this.k.b(mv2Var);
    }

    @Override // i65
    public final void onConnectionSuspended(int i) {
        qhd qhdVar = this.k;
        ohd ohdVar = (ohd) qhdVar.f.s.get(qhdVar.b);
        if (ohdVar != null) {
            if (ohdVar.k) {
                ohdVar.k(new mv2(17, null, null));
            } else {
                ohdVar.onConnectionSuspended(i);
            }
        }
    }
}
