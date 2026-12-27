// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ia9 extends z66 {
    public final /* synthetic */ vxa e;
    public final /* synthetic */ la9 f;

    public ia9(la9 la9Var, vxa vxaVar) {
        this.f = la9Var;
        this.e = vxaVar;
    }

    public static TL_stars.SavedStarGift v(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof q85) {
            return ((q85) view).getSavedGift();
        }
        return null;
    }

    @Override // z66
    public final void a(RecyclerView recyclerView, qo9 qo9Var) {
        super.a(recyclerView, qo9Var);
        qo9Var.a.setPressed(false);
    }

    @Override // z66
    public final int f(RecyclerView recyclerView, qo9 qo9Var) {
        return u(v(qo9Var)) ? z66.m(15, 0) : z66.m(0, 0);
    }

    @Override // z66
    public final boolean k() {
        return this.f.h;
    }

    @Override // z66
    public final boolean l() {
        return this.f.h;
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        sa9 sa9Var;
        la9 la9Var = this.f;
        za zaVar = la9Var.f;
        if (la9Var.e == null || !la9Var.h || !u(v(qo9Var)) || !u(v(qo9Var2))) {
            return false;
        }
        int b = qo9Var.b();
        int b2 = qo9Var2.b();
        int indexOf = la9Var.e.l.indexOf(v(qo9Var));
        int indexOf2 = la9Var.e.l.indexOf(v(qo9Var2));
        if (indexOf < 0 || indexOf2 < 0) {
            return false;
        }
        boolean z = la9Var.d;
        kfb kfbVar = la9Var.e;
        vxa vxaVar = this.e;
        if (z) {
            kfbVar.o(indexOf, indexOf2);
            vxaVar.e.o(la9Var.e.d);
        } else {
            if (kfbVar.q == null) {
                kfbVar.q = kfbVar.i();
            }
            kfbVar.o(indexOf, indexOf2);
        }
        zaVar.j3.j(b, b2);
        zaVar.j3.T();
        if (la9Var.d) {
            HashMap hashMap = pa9.d0;
            vxaVar.f(true);
        }
        e eVar = vxaVar.a;
        if ((eVar instanceof ProfileActivity) && (sa9Var = ((ProfileActivity) eVar).z0) != null) {
            sa9Var.c();
        }
        return true;
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        if (i != 0) {
            za zaVar = this.f.f;
            if (zaVar != null) {
                zaVar.P0(false);
            }
            if (qo9Var != null) {
                qo9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        la9 la9Var = this.f;
        if (!la9Var.h) {
            return false;
        }
        if (la9Var.e == this.e.d) {
            return savedStarGift != null && savedStarGift.pinned_to_top;
        }
        return true;
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
    }
}
