// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oag extends i9 implements d37 {
    public final Context c;
    public final f37 d;
    public xy6 e;
    public WeakReference f;
    public final /* synthetic */ pag h;

    public oag(pag pagVar, Context context, xy6 xy6Var) {
        this.h = pagVar;
        this.c = context;
        this.e = xy6Var;
        f37 f37Var = new f37(context);
        f37Var.l = true;
        this.d = f37Var;
        f37Var.e = this;
    }

    @Override // i9
    public final void b() {
        pag pagVar = this.h;
        if (pagVar.i != this) {
            return;
        }
        if (pagVar.p) {
            pagVar.j = this;
            pagVar.k = this.e;
        } else {
            this.e.F(this);
        }
        this.e = null;
        pagVar.a(false);
        ActionBarContextView actionBarContextView = pagVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        pagVar.c.setHideOnContentScrollEnabled(pagVar.t);
        pagVar.i = null;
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
    public final f37 d() {
        return this.d;
    }

    @Override // i9
    public final mdb e() {
        return new mdb(this.c);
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
        f37 f37Var = this.d;
        f37Var.w();
        try {
            this.e.N(this, f37Var);
        } finally {
            f37Var.v();
        }
    }

    @Override // i9
    public final boolean i() {
        return this.h.f.M;
    }

    @Override // d37
    public final boolean j(f37 f37Var, MenuItem menuItem) {
        xy6 xy6Var = this.e;
        if (xy6Var != null) {
            return ((m7g) xy6Var.b).M(this, menuItem);
        }
        return false;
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

    @Override // d37
    public final void z(f37 f37Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }
}
