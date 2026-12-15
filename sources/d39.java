// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d39 extends w06 {
    public final /* synthetic */ mpa e;
    public final /* synthetic */ g39 f;

    public d39(g39 g39Var, mpa mpaVar) {
        this.f = g39Var;
        this.e = mpaVar;
    }

    public static TL_stars.SavedStarGift v(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof k35) {
            return ((k35) view).getSavedGift();
        }
        return null;
    }

    @Override // w06
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        super.a(recyclerView, fh9Var);
        fh9Var.a.setPressed(false);
    }

    @Override // w06
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        return u(v(fh9Var)) ? w06.m(15, 0) : w06.m(0, 0);
    }

    @Override // w06
    public final boolean k() {
        return this.f.h;
    }

    @Override // w06
    public final boolean l() {
        return this.f.h;
    }

    @Override // w06
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        m39 m39Var;
        g39 g39Var = this.f;
        za zaVar = g39Var.f;
        if (g39Var.e == null || !g39Var.h || !u(v(fh9Var)) || !u(v(fh9Var2))) {
            return false;
        }
        int b = fh9Var.b();
        int b2 = fh9Var2.b();
        int indexOf = g39Var.e.l.indexOf(v(fh9Var));
        int indexOf2 = g39Var.e.l.indexOf(v(fh9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = g39Var.d;
        v6b v6bVar = g39Var.e;
        mpa mpaVar = this.e;
        if (z) {
            v6bVar.o(indexOf, indexOf2);
            mpaVar.e.o(g39Var.e.d);
        } else {
            if (v6bVar.q == null) {
                v6bVar.q = v6bVar.i();
            }
            v6bVar.o(indexOf, indexOf2);
        }
        zaVar.h3.j(b, b2);
        zaVar.h3.T();
        if (g39Var.d) {
            HashMap hashMap = k39.a0;
            mpaVar.f(true);
        }
        e eVar = mpaVar.a;
        if ((eVar instanceof ProfileActivity) && (m39Var = ((ProfileActivity) eVar).w0) != null) {
            m39Var.c();
        }
        return true;
    }

    @Override // w06
    public final void q(fh9 fh9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.O0(false);
            }
            if (fh9Var != null) {
                fh9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        g39 g39Var = this.f;
        if (!g39Var.h) {
            return false;
        }
        if (g39Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // w06
    public final void r(fh9 fh9Var) {
    }
}
