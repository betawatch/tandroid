// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tcf extends kbf implements xb5, yb5 {
    public static final d46 l = ycf.a;
    public final Context c;
    public final mp9 d;
    public final d46 e;
    public final Set f;
    public final sl4 i;
    public m2b j;
    public hcf k;

    public tcf(Context context, mp9 mp9Var, sl4 sl4Var) {
        super((byte) 1);
        this.c = context;
        this.d = mp9Var;
        this.i = sl4Var;
        this.f = (Set) sl4Var.b;
        this.e = l;
    }

    @Override // kbf
    public final void U(ndf ndfVar) {
        this.d.post(new y15((Object) this, (Object) ndfVar, false, (byte) 16));
    }

    @Override // xb5
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // yb5
    public final void onConnectionFailed(mx2 mx2Var) {
        this.k.b(mx2Var);
    }

    @Override // xb5
    public final void onConnectionSuspended(int i) {
        hcf hcfVar = this.k;
        fcf fcfVar = (fcf) hcfVar.f.s.get(hcfVar.b);
        if (fcfVar != null) {
            if (fcfVar.k) {
                fcfVar.k(new mx2(17, null, null));
            } else {
                fcfVar.onConnectionSuspended(i);
            }
        }
    }
}
