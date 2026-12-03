// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hz8 extends fy5 {
    public final /* synthetic */ rla e;
    public final /* synthetic */ kz8 f;

    public hz8(kz8 kz8Var, rla rlaVar) {
        this.f = kz8Var;
        this.e = rlaVar;
    }

    public static TL_stars.SavedStarGift v(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof b15) {
            return ((b15) view).getSavedGift();
        }
        return null;
    }

    @Override // fy5
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override // fy5
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        return u(v(pd9Var)) ? fy5.m(15, 0) : fy5.m(0, 0);
    }

    @Override // fy5
    public final boolean k() {
        return this.f.h;
    }

    @Override // fy5
    public final boolean l() {
        return this.f.h;
    }

    @Override // fy5
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        qz8 qz8Var;
        kz8 kz8Var = this.f;
        wa waVar = kz8Var.f;
        if (kz8Var.e == null || !kz8Var.h || !u(v(pd9Var)) || !u(v(pd9Var2))) {
            return false;
        }
        int b = pd9Var.b();
        int b2 = pd9Var2.b();
        int indexOf = kz8Var.e.l.indexOf(v(pd9Var));
        int indexOf2 = kz8Var.e.l.indexOf(v(pd9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = kz8Var.d;
        t2b t2bVar = kz8Var.e;
        rla rlaVar = this.e;
        if (z) {
            t2bVar.n(indexOf, indexOf2);
            rlaVar.e.n(kz8Var.e.d);
        } else {
            if (t2bVar.q == null) {
                t2bVar.q = t2bVar.i();
            }
            t2bVar.n(indexOf, indexOf2);
        }
        waVar.g3.j(b, b2);
        waVar.g3.T();
        if (kz8Var.d) {
            HashMap hashMap = oz8.V;
            rlaVar.f(true);
        }
        e S = LaunchActivity.S();
        if ((S instanceof ProfileActivity) && (qz8Var = ((ProfileActivity) S).w0) != null) {
            qz8Var.a();
        }
        return true;
    }

    @Override // fy5
    public final void q(pd9 pd9Var, int i) {
        kz8 kz8Var = this.f;
        if (i != 0) {
            wa waVar = kz8Var.f;
            if (waVar != null) {
                waVar.M0(false);
            }
            if (pd9Var != null) {
                pd9Var.a.setPressed(true);
                return;
            }
            return;
        }
        t2b t2bVar = kz8Var.e;
        if (t2bVar != null) {
            ArrayList arrayList = t2bVar.q;
            if (arrayList != null) {
                ArrayList i2 = t2bVar.i();
                if (arrayList.size() == i2.size()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (arrayList.get(i3) == i2.get(i3)) {
                        }
                    }
                }
                t2bVar.p();
                t2bVar.q = null;
                return;
            }
            t2bVar.q = null;
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        kz8 kz8Var = this.f;
        if (!kz8Var.h) {
            return false;
        }
        if (kz8Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // fy5
    public final void r(pd9 pd9Var) {
    }
}
