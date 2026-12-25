// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ma9 extends g76 {
    public final /* synthetic */ dya e;
    public final /* synthetic */ pa9 f;

    public ma9(pa9 pa9Var, dya dyaVar) {
        this.f = pa9Var;
        this.e = dyaVar;
    }

    public static TL_stars.SavedStarGift v(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof u85) {
            return ((u85) view).getSavedGift();
        }
        return null;
    }

    @Override // g76
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        super.a(recyclerView, vo9Var);
        vo9Var.a.setPressed(false);
    }

    @Override // g76
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        return u(v(vo9Var)) ? g76.m(15, 0) : g76.m(0, 0);
    }

    @Override // g76
    public final boolean k() {
        return this.f.h;
    }

    @Override // g76
    public final boolean l() {
        return this.f.h;
    }

    @Override // g76
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        wa9 wa9Var;
        pa9 pa9Var = this.f;
        za zaVar = pa9Var.f;
        if (pa9Var.e == null || !pa9Var.h || !u(v(vo9Var)) || !u(v(vo9Var2))) {
            return false;
        }
        int b = vo9Var.b();
        int b2 = vo9Var2.b();
        int indexOf = pa9Var.e.l.indexOf(v(vo9Var));
        int indexOf2 = pa9Var.e.l.indexOf(v(vo9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = pa9Var.d;
        qfb qfbVar = pa9Var.e;
        dya dyaVar = this.e;
        if (z) {
            qfbVar.o(indexOf, indexOf2);
            dyaVar.e.o(pa9Var.e.d);
        } else {
            if (qfbVar.q == null) {
                qfbVar.q = qfbVar.i();
            }
            qfbVar.o(indexOf, indexOf2);
        }
        zaVar.j3.j(b, b2);
        zaVar.j3.T();
        if (pa9Var.d) {
            HashMap hashMap = ta9.d0;
            dyaVar.f(true);
        }
        e eVar = dyaVar.a;
        if ((eVar instanceof ProfileActivity) && (wa9Var = ((ProfileActivity) eVar).z0) != null) {
            wa9Var.c();
        }
        return true;
    }

    @Override // g76
    public final void q(vo9 vo9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (vo9Var != null) {
                vo9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        pa9 pa9Var = this.f;
        if (!pa9Var.h) {
            return false;
        }
        if (pa9Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // g76
    public final void r(vo9 vo9Var) {
    }
}
