// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mx8 extends mw5 {
    public final /* synthetic */ wja e;
    public final /* synthetic */ px8 f;

    public mx8(px8 px8Var, wja wjaVar) {
        this.f = px8Var;
        this.e = wjaVar;
    }

    public static TL_stars.SavedStarGift v(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof kz4) {
            return ((kz4) view).getSavedGift();
        }
        return null;
    }

    @Override // mw5
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override // mw5
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        return u(v(ub9Var)) ? mw5.m(15, 0) : mw5.m(0, 0);
    }

    @Override // mw5
    public final boolean k() {
        return this.f.h;
    }

    @Override // mw5
    public final boolean l() {
        return this.f.h;
    }

    @Override // mw5
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        vx8 vx8Var;
        px8 px8Var = this.f;
        wa waVar = px8Var.f;
        if (px8Var.e == null || !px8Var.h || !u(v(ub9Var)) || !u(v(ub9Var2))) {
            return false;
        }
        int b = ub9Var.b();
        int b2 = ub9Var2.b();
        int indexOf = px8Var.e.l.indexOf(v(ub9Var));
        int indexOf2 = px8Var.e.l.indexOf(v(ub9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = px8Var.d;
        v0b v0bVar = px8Var.e;
        wja wjaVar = this.e;
        if (z) {
            v0bVar.n(indexOf, indexOf2);
            wjaVar.e.n(px8Var.e.d);
        } else {
            if (v0bVar.q == null) {
                v0bVar.q = v0bVar.i();
            }
            v0bVar.n(indexOf, indexOf2);
        }
        waVar.g3.j(b, b2);
        waVar.g3.T();
        if (px8Var.d) {
            HashMap hashMap = tx8.V;
            wjaVar.f(true);
        }
        e S = LaunchActivity.S();
        if ((S instanceof ProfileActivity) && (vx8Var = ((ProfileActivity) S).w0) != null) {
            vx8Var.a();
        }
        return true;
    }

    @Override // mw5
    public final void q(ub9 ub9Var, int i) {
        px8 px8Var = this.f;
        if (i != 0) {
            wa waVar = px8Var.f;
            if (waVar != null) {
                waVar.L0(false);
            }
            if (ub9Var != null) {
                ub9Var.a.setPressed(true);
                return;
            }
            return;
        }
        v0b v0bVar = px8Var.e;
        if (v0bVar != null) {
            ArrayList arrayList = v0bVar.q;
            if (arrayList != null) {
                ArrayList i2 = v0bVar.i();
                if (arrayList.size() == i2.size()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (arrayList.get(i3) == i2.get(i3)) {
                        }
                    }
                }
                v0bVar.p();
                v0bVar.q = null;
                return;
            }
            v0bVar.q = null;
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        px8 px8Var = this.f;
        if (!px8Var.h) {
            return false;
        }
        if (px8Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // mw5
    public final void r(ub9 ub9Var) {
    }
}
