// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class psd extends frd implements wa5, xa5 {
    public static final g36 l = usd.a;
    public final Context c;
    public final yo9 d;
    public final g36 e;
    public final Set f;
    public final wk4 i;
    public f2b j;
    public dsd k;

    public psd(Context context, yo9 yo9Var, wk4 wk4Var) {
        super((byte) 1);
        this.c = context;
        this.d = yo9Var;
        this.i = wk4Var;
        this.f = (Set) wk4Var.b;
        this.e = l;
    }

    @Override // frd
    public final void U(jtd jtdVar) {
        this.d.post(new a15((Object) this, (Object) jtdVar, false, (byte) 16));
    }

    @Override // wa5
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // xa5
    public final void onConnectionFailed(sw2 sw2Var) {
        this.k.b(sw2Var);
    }

    @Override // wa5
    public final void onConnectionSuspended(int i) {
        dsd dsdVar = this.k;
        bsd bsdVar = (bsd) dsdVar.f.s.get(dsdVar.b);
        if (bsdVar != null) {
            if (bsdVar.k) {
                bsdVar.k(new sw2(17, null, null));
            } else {
                bsdVar.onConnectionSuspended(i);
            }
        }
    }
}
