// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f39 extends y06 {
    public final /* synthetic */ opa e;
    public final /* synthetic */ i39 f;

    public f39(i39 i39Var, opa opaVar) {
        this.f = i39Var;
        this.e = opaVar;
    }

    public static TL_stars.SavedStarGift v(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof m35) {
            return ((m35) view).getSavedGift();
        }
        return null;
    }

    @Override // y06
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        super.a(recyclerView, hh9Var);
        hh9Var.a.setPressed(false);
    }

    @Override // y06
    public final int f(RecyclerView recyclerView, hh9 hh9Var) {
        return u(v(hh9Var)) ? y06.m(15, 0) : y06.m(0, 0);
    }

    @Override // y06
    public final boolean k() {
        return this.f.h;
    }

    @Override // y06
    public final boolean l() {
        return this.f.h;
    }

    @Override // y06
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        o39 o39Var;
        i39 i39Var = this.f;
        za zaVar = i39Var.f;
        if (i39Var.e == null || !i39Var.h || !u(v(hh9Var)) || !u(v(hh9Var2))) {
            return false;
        }
        int b = hh9Var.b();
        int b2 = hh9Var2.b();
        int indexOf = i39Var.e.l.indexOf(v(hh9Var));
        int indexOf2 = i39Var.e.l.indexOf(v(hh9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = i39Var.d;
        x6b x6bVar = i39Var.e;
        opa opaVar = this.e;
        if (z) {
            x6bVar.o(indexOf, indexOf2);
            opaVar.e.o(i39Var.e.d);
        } else {
            if (x6bVar.q == null) {
                x6bVar.q = x6bVar.i();
            }
            x6bVar.o(indexOf, indexOf2);
        }
        zaVar.h3.j(b, b2);
        zaVar.h3.T();
        if (i39Var.d) {
            HashMap hashMap = m39.a0;
            opaVar.f(true);
        }
        e eVar = opaVar.a;
        if ((eVar instanceof ProfileActivity) && (o39Var = ((ProfileActivity) eVar).w0) != null) {
            o39Var.c();
        }
        return true;
    }

    @Override // y06
    public final void q(hh9 hh9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.O0(false);
            }
            if (hh9Var != null) {
                hh9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        i39 i39Var = this.f;
        if (!i39Var.h) {
            return false;
        }
        if (i39Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // y06
    public final void r(hh9 hh9Var) {
    }
}
