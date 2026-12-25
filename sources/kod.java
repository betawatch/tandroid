// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kod extends i9 implements ze7 {
    public final Context c;
    public final bf7 d;
    public la7 e;
    public WeakReference f;
    public final /* synthetic */ lod h;

    public kod(lod lodVar, Context context, la7 la7Var) {
        this.h = lodVar;
        this.c = context;
        this.e = la7Var;
        bf7 bf7Var = new bf7(context);
        bf7Var.l = true;
        this.d = bf7Var;
        bf7Var.e = this;
    }

    @Override // ze7
    public final void P1(bf7 bf7Var) {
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
        lod lodVar = this.h;
        if (lodVar.i != this) {
            return;
        }
        if (lodVar.p) {
            lodVar.j = this;
            lodVar.k = this.e;
        } else {
            this.e.u(this);
        }
        this.e = null;
        lodVar.a(false);
        ActionBarContextView actionBarContextView = lodVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        lodVar.c.setHideOnContentScrollEnabled(lodVar.t);
        lodVar.i = null;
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
    public final bf7 d() {
        return this.d;
    }

    @Override // i9
    public final vyb e() {
        return new vyb(this.c);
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
        bf7 bf7Var = this.d;
        bf7Var.w();
        try {
            this.e.E(this, bf7Var);
        } finally {
            bf7Var.v();
        }
    }

    @Override // i9
    public final boolean i() {
        return this.h.f.M;
    }

    @Override // i9
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // ze7
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        la7 la7Var = this.e;
        if (la7Var != null) {
            return ((qqa) la7Var.b).Q(this, menuItem);
        }
        return false;
    }

    @Override // i9
    public final void n(int i) {
        o(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void o(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // i9
    public final void p(int i) {
        q(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void q(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // i9
    public final void r(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
