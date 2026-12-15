// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class scd extends i9 implements j87 {
    public final Context c;
    public final l87 d;
    public vj2 e;
    public WeakReference f;
    public final /* synthetic */ tcd h;

    public scd(tcd tcdVar, Context context, vj2 vj2Var) {
        this.h = tcdVar;
        this.c = context;
        this.e = vj2Var;
        l87 l87Var = new l87(context);
        l87Var.l = true;
        this.d = l87Var;
        l87Var.e = this;
    }

    @Override // j87
    public final boolean C(l87 l87Var, MenuItem menuItem) {
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            return ((q9d) vj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override // j87
    public final void R1(l87 l87Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }

    @Override // i9
    public final void b() {
        tcd tcdVar = this.h;
        if (tcdVar.i != this) {
            return;
        }
        if (tcdVar.p) {
            tcdVar.j = this;
            tcdVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        tcdVar.a(false);
        ActionBarContextView actionBarContextView = tcdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        tcdVar.c.setHideOnContentScrollEnabled(tcdVar.t);
        tcdVar.i = null;
    }

    @Override // i9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i9
    public final l87 d() {
        return this.d;
    }

    @Override // i9
    public final ypb e() {
        return new ypb(this.c);
    }

    @Override // i9
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override // i9
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override // i9
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        l87 l87Var = this.d;
        l87Var.w();
        try {
            this.e.I(this, l87Var);
        } finally {
            l87Var.v();
        }
    }

    @Override // i9
    public final boolean i() {
        return this.h.f.J;
    }

    @Override // i9
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // i9
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // i9
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // i9
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
