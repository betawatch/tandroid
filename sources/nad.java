// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nad extends h9 implements k77 {
    public final Context c;
    public final m77 d;
    public jj2 e;
    public WeakReference f;
    public final /* synthetic */ oad h;

    public nad(oad oadVar, Context context, jj2 jj2Var) {
        this.h = oadVar;
        this.c = context;
        this.e = jj2Var;
        m77 m77Var = new m77(context);
        m77Var.l = true;
        this.d = m77Var;
        m77Var.e = this;
    }

    @Override // k77
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        jj2 jj2Var = this.e;
        if (jj2Var != null) {
            return ((k7d) jj2Var.b).m(this, menuItem);
        }
        return false;
    }

    @Override // k77
    public final void Q1(m77 m77Var) {
        if (this.e != null) {
            h();
            d9 d9Var = this.h.f.d;
            if (d9Var != null) {
                d9Var.l();
            }
        }
    }

    @Override // h9
    public final void b() {
        oad oadVar = this.h;
        if (oadVar.i != this) {
            return;
        }
        if (oadVar.p) {
            oadVar.j = this;
            oadVar.k = this.e;
        } else {
            this.e.C(this);
        }
        this.e = null;
        oadVar.a(false);
        ActionBarContextView actionBarContextView = oadVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        oadVar.c.setHideOnContentScrollEnabled(oadVar.t);
        oadVar.i = null;
    }

    @Override // h9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // h9
    public final m77 d() {
        return this.d;
    }

    @Override // h9
    public final cob e() {
        return new cob(this.c);
    }

    @Override // h9
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override // h9
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override // h9
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        m77 m77Var = this.d;
        m77Var.w();
        try {
            this.e.I(this, m77Var);
        } finally {
            m77Var.v();
        }
    }

    @Override // h9
    public final boolean i() {
        return this.h.f.J;
    }

    @Override // h9
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // h9
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override // h9
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // h9
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override // h9
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // h9
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
