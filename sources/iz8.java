// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iz8 extends gy5 {
    public final /* synthetic */ sla e;
    public final /* synthetic */ lz8 f;

    public iz8(lz8 lz8Var, sla slaVar) {
        this.f = lz8Var;
        this.e = slaVar;
    }

    public static TL_stars.SavedStarGift v(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof c15) {
            return ((c15) view).getSavedGift();
        }
        return null;
    }

    @Override // gy5
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override // gy5
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        return u(v(pd9Var)) ? gy5.m(15, 0) : gy5.m(0, 0);
    }

    @Override // gy5
    public final boolean k() {
        return this.f.h;
    }

    @Override // gy5
    public final boolean l() {
        return this.f.h;
    }

    @Override // gy5
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        rz8 rz8Var;
        lz8 lz8Var = this.f;
        wa waVar = lz8Var.f;
        if (lz8Var.e == null || !lz8Var.h || !u(v(pd9Var)) || !u(v(pd9Var2))) {
            return false;
        }
        int b = pd9Var.b();
        int b2 = pd9Var2.b();
        int indexOf = lz8Var.e.l.indexOf(v(pd9Var));
        int indexOf2 = lz8Var.e.l.indexOf(v(pd9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = lz8Var.d;
        t2b t2bVar = lz8Var.e;
        sla slaVar = this.e;
        if (z) {
            t2bVar.o(indexOf, indexOf2);
            slaVar.e.o(lz8Var.e.d);
        } else {
            if (t2bVar.q == null) {
                t2bVar.q = t2bVar.i();
            }
            t2bVar.o(indexOf, indexOf2);
        }
        waVar.g3.j(b, b2);
        waVar.g3.T();
        if (lz8Var.d) {
            HashMap hashMap = pz8.W;
            slaVar.f(true);
        }
        e eVar = slaVar.a;
        if ((eVar instanceof ProfileActivity) && (rz8Var = ((ProfileActivity) eVar).w0) != null) {
            rz8Var.a();
        }
        return true;
    }

    @Override // gy5
    public final void q(pd9 pd9Var, int i) {
        if (i != 0) {
            wa waVar = this.f.f;
            if (waVar != null) {
                waVar.M0(false);
            }
            if (pd9Var != null) {
                pd9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        lz8 lz8Var = this.f;
        if (!lz8Var.h) {
            return false;
        }
        if (lz8Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // gy5
    public final void r(pd9 pd9Var) {
    }
}
