// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ubb extends f37 implements SubMenu {
    public final j37 A;
    public final f37 z;

    public ubb(Context context, f37 f37Var, j37 j37Var) {
        super(context);
        this.z = f37Var;
        this.A = j37Var;
    }

    @Override // f37
    public final boolean d(j37 j37Var) {
        return this.z.d(j37Var);
    }

    @Override // f37
    public final boolean e(f37 f37Var, MenuItem menuItem) {
        return super.e(f37Var, menuItem) || this.z.e(f37Var, menuItem);
    }

    @Override // f37
    public final boolean f(j37 j37Var) {
        return this.z.f(j37Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // f37
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return dja.j(i, "android:menu:actionviewstates:");
    }

    @Override // f37
    public final f37 k() {
        return this.z.k();
    }

    @Override // f37
    public final boolean m() {
        return this.z.m();
    }

    @Override // f37
    public final boolean n() {
        return this.z.n();
    }

    @Override // f37
    public final boolean o() {
        return this.z.o();
    }

    @Override // f37, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // f37, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
