// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class py8 extends lx5 {
    public final /* synthetic */ bla e;
    public final /* synthetic */ sy8 f;

    public py8(sy8 sy8Var, bla blaVar) {
        this.f = sy8Var;
        this.e = blaVar;
    }

    public static TL_stars.SavedStarGift v(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof h05) {
            return ((h05) view).getSavedGift();
        }
        return null;
    }

    @Override // lx5
    public final void a(RecyclerView recyclerView, yc9 yc9Var) {
        super.a(recyclerView, yc9Var);
        yc9Var.a.setPressed(false);
    }

    @Override // lx5
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        return u(v(yc9Var)) ? lx5.m(15, 0) : lx5.m(0, 0);
    }

    @Override // lx5
    public final boolean k() {
        return this.f.h;
    }

    @Override // lx5
    public final boolean l() {
        return this.f.h;
    }

    @Override // lx5
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        yy8 yy8Var;
        sy8 sy8Var = this.f;
        va vaVar = sy8Var.f;
        if (sy8Var.e == null || !sy8Var.h || !u(v(yc9Var)) || !u(v(yc9Var2))) {
            return false;
        }
        int b = yc9Var.b();
        int b2 = yc9Var2.b();
        int indexOf = sy8Var.e.l.indexOf(v(yc9Var));
        int indexOf2 = sy8Var.e.l.indexOf(v(yc9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = sy8Var.d;
        z1b z1bVar = sy8Var.e;
        bla blaVar = this.e;
        if (z) {
            z1bVar.n(indexOf, indexOf2);
            blaVar.e.n(sy8Var.e.d);
        } else {
            if (z1bVar.q == null) {
                z1bVar.q = z1bVar.i();
            }
            z1bVar.n(indexOf, indexOf2);
        }
        vaVar.g3.j(b, b2);
        vaVar.g3.T();
        if (sy8Var.d) {
            HashMap hashMap = wy8.V;
            blaVar.f(true);
        }
        e S = LaunchActivity.S();
        if ((S instanceof ProfileActivity) && (yy8Var = ((ProfileActivity) S).w0) != null) {
            yy8Var.a();
        }
        return true;
    }

    @Override // lx5
    public final void q(yc9 yc9Var, int i) {
        sy8 sy8Var = this.f;
        if (i != 0) {
            va vaVar = sy8Var.f;
            if (vaVar != null) {
                vaVar.M0(false);
            }
            if (yc9Var != null) {
                yc9Var.a.setPressed(true);
                return;
            }
            return;
        }
        z1b z1bVar = sy8Var.e;
        if (z1bVar != null) {
            ArrayList arrayList = z1bVar.q;
            if (arrayList != null) {
                ArrayList i2 = z1bVar.i();
                if (arrayList.size() == i2.size()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (arrayList.get(i3) == i2.get(i3)) {
                        }
                    }
                }
                z1bVar.p();
                z1bVar.q = null;
                return;
            }
            z1bVar.q = null;
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        sy8 sy8Var = this.f;
        if (!sy8Var.h) {
            return false;
        }
        if (sy8Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // lx5
    public final void r(yc9 yc9Var) {
    }
}
