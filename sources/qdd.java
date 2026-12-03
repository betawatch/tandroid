// default package

import android.content.Context;
import android.os.Bundle;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qdd extends hcd implements t35, u35 {
    public static final lv5 l = vdd.a;
    public final Context c;
    public final ke9 d;
    public final lv5 e;
    public final Set f;
    public final yf4 i;
    public nqa j;
    public edd k;

    public qdd(Context context, ke9 ke9Var, yf4 yf4Var) {
        super((byte) 1);
        this.c = context;
        this.d = ke9Var;
        this.i = yf4Var;
        this.f = (Set) yf4Var.b;
        this.e = l;
    }

    @Override // hcd
    public final void U(ked kedVar) {
        this.d.post(new cxd((Object) this, (Object) kedVar, false, (byte) 13));
    }

    @Override // t35
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override // u35
    public final void onConnectionFailed(ru2 ru2Var) {
        this.k.b(ru2Var);
    }

    @Override // t35
    public final void onConnectionSuspended(int i) {
        edd eddVar = this.k;
        cdd cddVar = (cdd) eddVar.f.s.get(eddVar.b);
        if (cddVar != null) {
            if (cddVar.k) {
                cddVar.k(new ru2(17, null, null));
            } else {
                cddVar.onConnectionSuspended(i);
            }
        }
    }
}
