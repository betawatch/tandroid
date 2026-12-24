// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mld extends dkd implements q65, r65 {
    public static final oy5 l = rld.a;
    public final Context c;
    public final yj9 d;
    public final oy5 e;
    public final Set f;
    public final eh4 i;
    public cwa j;
    public ald k;

    public mld(Context context, yj9 yj9Var, eh4 eh4Var) {
        super((byte) 1);
        this.c = context;
        this.d = yj9Var;
        this.i = eh4Var;
        this.f = (Set) eh4Var.b;
        this.e = l;
    }

    @Override // dkd
    public final void U(gmd gmdVar) {
        this.d.post(new y4e((Object) this, (Object) gmdVar, false, (byte) 13));
    }

    @Override // q65
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // r65
    public final void onConnectionFailed(kv2 kv2Var) {
        this.k.b(kv2Var);
    }

    @Override // q65
    public final void onConnectionSuspended(int i) {
        ald aldVar = this.k;
        ykd ykdVar = (ykd) aldVar.f.s.get(aldVar.b);
        if (ykdVar != null) {
            if (ykdVar.k) {
                ykdVar.k(new kv2(17, null, null));
            } else {
                ykdVar.onConnectionSuspended(i);
            }
        }
    }
}
