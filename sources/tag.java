// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tag extends i9 implements n57 {
    public final Context c;
    public final p57 d;
    public e17 e;
    public WeakReference f;
    public final /* synthetic */ uag h;

    public tag(uag uagVar, Context context, e17 e17Var) {
        this.h = uagVar;
        this.c = context;
        this.e = e17Var;
        p57 p57Var = new p57(context);
        p57Var.l = true;
        this.d = p57Var;
        p57Var.e = this;
    }

    @Override // i9
    public final void b() {
        uag uagVar = this.h;
        if (uagVar.i != this) {
            return;
        }
        if (uagVar.p) {
            uagVar.j = this;
            uagVar.k = this.e;
        } else {
            this.e.n(this);
        }
        this.e = null;
        uagVar.a(false);
        ActionBarContextView actionBarContextView = uagVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        uagVar.c.setHideOnContentScrollEnabled(uagVar.t);
        uagVar.i = null;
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
    public final p57 d() {
        return this.d;
    }

    @Override // i9
    public final uib e() {
        return new uib(this.c);
    }

    @Override // n57
    public final boolean f(p57 p57Var, MenuItem menuItem) {
        e17 e17Var = this.e;
        if (e17Var != null) {
            return ((sca) e17Var.b).x(this, menuItem);
        }
        return false;
    }

    @Override // i9
    public final CharSequence g() {
        return this.h.f.getSubtitle();
    }

    @Override // i9
    public final CharSequence h() {
        return this.h.f.getTitle();
    }

    @Override // i9
    public final void i() {
        if (this.h.i != this) {
            return;
        }
        p57 p57Var = this.d;
        p57Var.w();
        try {
            this.e.r(this, p57Var);
        } finally {
            p57Var.v();
        }
    }

    @Override // i9
    public final boolean j() {
        return this.h.f.M;
    }

    @Override // i9
    public final void m(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // i9
    public final void n(int i) {
        o(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void o(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // n57
    public final void p(p57 p57Var) {
        if (this.e != null) {
            i();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }

    @Override // i9
    public final void q(int i) {
        r(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void r(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // i9
    public final void s(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
