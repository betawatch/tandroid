// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class apa extends i9 implements d37 {
    public Context c;
    public ActionBarContextView d;
    public xy6 e;
    public WeakReference f;
    public boolean h;
    public f37 n;

    @Override // i9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.F(this);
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
        return this.n;
    }

    @Override // i9
    public final mdb e() {
        return new mdb(this.d.getContext());
    }

    @Override // i9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // i9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // i9
    public final void h() {
        this.e.N(this, this.n);
    }

    @Override // i9
    public final boolean i() {
        return this.d.M;
    }

    @Override // d37
    public final boolean j(f37 f37Var, MenuItem menuItem) {
        return ((m7g) this.e.b).M(this, menuItem);
    }

    @Override // i9
    public final void m(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // i9
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override // i9
    public final void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // i9
    public final void p(int i) {
        q(this.c.getString(i));
    }

    @Override // i9
    public final void q(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // i9
    public final void r(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }

    @Override // d37
    public final void z(f37 f37Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }
}
