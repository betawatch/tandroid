// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gz8 extends ey5 {
    public final /* synthetic */ qla e;
    public final /* synthetic */ jz8 f;

    public gz8(jz8 jz8Var, qla qlaVar) {
        this.f = jz8Var;
        this.e = qlaVar;
    }

    public static TL_stars.SavedStarGift v(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof a15) {
            return ((a15) view).getSavedGift();
        }
        return null;
    }

    @Override // ey5
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        super.a(recyclerView, od9Var);
        od9Var.a.setPressed(false);
    }

    @Override // ey5
    public final int f(RecyclerView recyclerView, od9 od9Var) {
        return u(v(od9Var)) ? ey5.m(15, 0) : ey5.m(0, 0);
    }

    @Override // ey5
    public final boolean k() {
        return this.f.h;
    }

    @Override // ey5
    public final boolean l() {
        return this.f.h;
    }

    @Override // ey5
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        pz8 pz8Var;
        jz8 jz8Var = this.f;
        wa waVar = jz8Var.f;
        if (jz8Var.e == null || !jz8Var.h || !u(v(od9Var)) || !u(v(od9Var2))) {
            return false;
        }
        int b = od9Var.b();
        int b2 = od9Var2.b();
        int indexOf = jz8Var.e.l.indexOf(v(od9Var));
        int indexOf2 = jz8Var.e.l.indexOf(v(od9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = jz8Var.d;
        s2b s2bVar = jz8Var.e;
        qla qlaVar = this.e;
        if (z) {
            s2bVar.n(indexOf, indexOf2);
            qlaVar.e.n(jz8Var.e.d);
        } else {
            if (s2bVar.q == null) {
                s2bVar.q = s2bVar.i();
            }
            s2bVar.n(indexOf, indexOf2);
        }
        waVar.g3.j(b, b2);
        waVar.g3.T();
        if (jz8Var.d) {
            HashMap hashMap = nz8.V;
            qlaVar.f(true);
        }
        e S = LaunchActivity.S();
        if ((S instanceof ProfileActivity) && (pz8Var = ((ProfileActivity) S).w0) != null) {
            pz8Var.a();
        }
        return true;
    }

    @Override // ey5
    public final void q(od9 od9Var, int i) {
        jz8 jz8Var = this.f;
        if (i != 0) {
            wa waVar = jz8Var.f;
            if (waVar != null) {
                waVar.M0(false);
            }
            if (od9Var != null) {
                od9Var.a.setPressed(true);
                return;
            }
            return;
        }
        s2b s2bVar = jz8Var.e;
        if (s2bVar != null) {
            ArrayList arrayList = s2bVar.q;
            if (arrayList != null) {
                ArrayList i2 = s2bVar.i();
                if (arrayList.size() == i2.size()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (arrayList.get(i3) == i2.get(i3)) {
                        }
                    }
                }
                s2bVar.p();
                s2bVar.q = null;
                return;
            }
            s2bVar.q = null;
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        jz8 jz8Var = this.f;
        if (!jz8Var.h) {
            return false;
        }
        if (jz8Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // ey5
    public final void r(od9 od9Var) {
    }
}
