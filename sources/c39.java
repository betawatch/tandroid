// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c39 extends v06 {
    public final /* synthetic */ lpa e;
    public final /* synthetic */ f39 f;

    public c39(f39 f39Var, lpa lpaVar) {
        this.f = f39Var;
        this.e = lpaVar;
    }

    public static TL_stars.SavedStarGift v(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof j35) {
            return ((j35) view).getSavedGift();
        }
        return null;
    }

    @Override // v06
    public final void a(RecyclerView recyclerView, eh9 eh9Var) {
        super.a(recyclerView, eh9Var);
        eh9Var.a.setPressed(false);
    }

    @Override // v06
    public final int f(RecyclerView recyclerView, eh9 eh9Var) {
        return u(v(eh9Var)) ? v06.m(15, 0) : v06.m(0, 0);
    }

    @Override // v06
    public final boolean k() {
        return this.f.h;
    }

    @Override // v06
    public final boolean l() {
        return this.f.h;
    }

    @Override // v06
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        l39 l39Var;
        f39 f39Var = this.f;
        za zaVar = f39Var.f;
        if (f39Var.e == null || !f39Var.h || !u(v(eh9Var)) || !u(v(eh9Var2))) {
            return false;
        }
        int b = eh9Var.b();
        int b2 = eh9Var2.b();
        int indexOf = f39Var.e.l.indexOf(v(eh9Var));
        int indexOf2 = f39Var.e.l.indexOf(v(eh9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = f39Var.d;
        u6b u6bVar = f39Var.e;
        lpa lpaVar = this.e;
        if (z) {
            u6bVar.o(indexOf, indexOf2);
            lpaVar.e.o(f39Var.e.d);
        } else {
            if (u6bVar.q == null) {
                u6bVar.q = u6bVar.i();
            }
            u6bVar.o(indexOf, indexOf2);
        }
        zaVar.h3.j(b, b2);
        zaVar.h3.T();
        if (f39Var.d) {
            HashMap hashMap = j39.a0;
            lpaVar.f(true);
        }
        e eVar = lpaVar.a;
        if ((eVar instanceof ProfileActivity) && (l39Var = ((ProfileActivity) eVar).w0) != null) {
            l39Var.c();
        }
        return true;
    }

    @Override // v06
    public final void q(eh9 eh9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.O0(false);
            }
            if (eh9Var != null) {
                eh9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        f39 f39Var = this.f;
        if (!f39Var.h) {
            return false;
        }
        if (f39Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // v06
    public final void r(eh9 eh9Var) {
    }
}
