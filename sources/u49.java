// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u49 extends j16 {
    public final /* synthetic */ mra e;
    public final /* synthetic */ x49 f;

    public u49(x49 x49Var, mra mraVar) {
        this.f = x49Var;
        this.e = mraVar;
    }

    public static TL_stars.SavedStarGift v(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof u35) {
            return ((u35) view).getSavedGift();
        }
        return null;
    }

    @Override // j16
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override // j16
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        return u(v(cj9Var)) ? j16.m(15, 0) : j16.m(0, 0);
    }

    @Override // j16
    public final boolean k() {
        return this.f.h;
    }

    @Override // j16
    public final boolean l() {
        return this.f.h;
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        e59 e59Var;
        x49 x49Var = this.f;
        za zaVar = x49Var.f;
        if (x49Var.e == null || !x49Var.h || !u(v(cj9Var)) || !u(v(cj9Var2))) {
            return false;
        }
        int b = cj9Var.b();
        int b2 = cj9Var2.b();
        int indexOf = x49Var.e.l.indexOf(v(cj9Var));
        int indexOf2 = x49Var.e.l.indexOf(v(cj9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = x49Var.d;
        r8b r8bVar = x49Var.e;
        mra mraVar = this.e;
        if (z) {
            r8bVar.o(indexOf, indexOf2);
            mraVar.e.o(x49Var.e.d);
        } else {
            if (r8bVar.q == null) {
                r8bVar.q = r8bVar.i();
            }
            r8bVar.o(indexOf, indexOf2);
        }
        zaVar.g3.j(b, b2);
        zaVar.g3.T();
        if (x49Var.d) {
            HashMap hashMap = b59.a0;
            mraVar.f(true);
        }
        e eVar = mraVar.a;
        if ((eVar instanceof ProfileActivity) && (e59Var = ((ProfileActivity) eVar).w0) != null) {
            e59Var.c();
        }
        return true;
    }

    @Override // j16
    public final void q(cj9 cj9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (cj9Var != null) {
                cj9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        x49 x49Var = this.f;
        if (!x49Var.h) {
            return false;
        }
        if (x49Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // j16
    public final void r(cj9 cj9Var) {
    }
}
