// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dgg extends teg implements c55, d55 {
    public static final iv5 l = igg.a;
    public final Context c;
    public final od9 d;
    public final iv5 e;
    public final Set f;
    public final xf4 i;
    public pna j;
    public qfg k;

    public dgg(Context context, od9 od9Var, xf4 xf4Var) {
        super((byte) 1);
        this.c = context;
        this.d = od9Var;
        this.i = xf4Var;
        this.f = (Set) xf4Var.b;
        this.e = l;
    }

    @Override // teg
    public final void U(xgg xggVar) {
        this.d.post(new kv4((Object) this, (Object) xggVar, false, (byte) 16));
    }

    @Override // c55
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // d55
    public final void onConnectionFailed(gt2 gt2Var) {
        this.k.b(gt2Var);
    }

    @Override // c55
    public final void onConnectionSuspended(int i) {
        qfg qfgVar = this.k;
        ofg ofgVar = (ofg) qfgVar.f.s.get(qfgVar.b);
        if (ofgVar != null) {
            if (ofgVar.k) {
                ofgVar.k(new gt2(17, null, null));
            } else {
                ofgVar.onConnectionSuspended(i);
            }
        }
    }
}
