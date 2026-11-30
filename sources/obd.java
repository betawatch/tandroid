// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class obd extends fad implements b25, c25 {
    public static final ut5 l = tbd.a;
    public final Context c;
    public final qc9 d;
    public final ut5 e;
    public final Set f;
    public final ie4 i;
    public qoa j;
    public cbd k;

    public obd(Context context, qc9 qc9Var, ie4 ie4Var) {
        super((byte) 1);
        this.c = context;
        this.d = qc9Var;
        this.i = ie4Var;
        this.f = (Set) ie4Var.b;
        this.e = l;
    }

    @Override // fad
    public final void U(icd icdVar) {
        this.d.post(new avd((Object) this, (Object) icdVar, false, (byte) 13));
    }

    @Override // b25
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // c25
    public final void onConnectionFailed(gt2 gt2Var) {
        this.k.b(gt2Var);
    }

    @Override // b25
    public final void onConnectionSuspended(int i) {
        cbd cbdVar = this.k;
        abd abdVar = (abd) cbdVar.f.s.get(cbdVar.b);
        if (abdVar != null) {
            if (abdVar.k) {
                abdVar.k(new gt2(17, null, null));
            } else {
                abdVar.onConnectionSuspended(i);
            }
        }
    }
}
