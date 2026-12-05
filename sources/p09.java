// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p09 extends qy5 {
    public final /* synthetic */ ana e;
    public final /* synthetic */ s09 f;

    public p09(s09 s09Var, ana anaVar) {
        this.f = s09Var;
        this.e = anaVar;
    }

    public static TL_stars.SavedStarGift v(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof k15) {
            return ((k15) view).getSavedGift();
        }
        return null;
    }

    @Override // qy5
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        super.a(recyclerView, ue9Var);
        ue9Var.a.setPressed(false);
    }

    @Override // qy5
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        return u(v(ue9Var)) ? qy5.m(15, 0) : qy5.m(0, 0);
    }

    @Override // qy5
    public final boolean k() {
        return this.f.h;
    }

    @Override // qy5
    public final boolean l() {
        return this.f.h;
    }

    @Override // qy5
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        y09 y09Var;
        s09 s09Var = this.f;
        wa waVar = s09Var.f;
        if (s09Var.e == null || !s09Var.h || !u(v(ue9Var)) || !u(v(ue9Var2))) {
            return false;
        }
        int b = ue9Var.b();
        int b2 = ue9Var2.b();
        int indexOf = s09Var.e.l.indexOf(v(ue9Var));
        int indexOf2 = s09Var.e.l.indexOf(v(ue9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = s09Var.d;
        f4b f4bVar = s09Var.e;
        ana anaVar = this.e;
        if (z) {
            f4bVar.o(indexOf, indexOf2);
            anaVar.e.o(s09Var.e.d);
        } else {
            if (f4bVar.q == null) {
                f4bVar.q = f4bVar.i();
            }
            f4bVar.o(indexOf, indexOf2);
        }
        waVar.g3.j(b, b2);
        waVar.g3.T();
        if (s09Var.d) {
            HashMap hashMap = w09.W;
            anaVar.f(true);
        }
        e eVar = anaVar.a;
        if ((eVar instanceof ProfileActivity) && (y09Var = ((ProfileActivity) eVar).w0) != null) {
            y09Var.a();
        }
        return true;
    }

    @Override // qy5
    public final void q(ue9 ue9Var, int i) {
        if (i != 0) {
            wa waVar = this.f.f;
            if (waVar != null) {
                waVar.M0(false);
            }
            if (ue9Var != null) {
                ue9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        s09 s09Var = this.f;
        if (!s09Var.h) {
            return false;
        }
        if (s09Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // qy5
    public final void r(ue9 ue9Var) {
    }
}
