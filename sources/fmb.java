// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fmb extends j87 implements SubMenu {
    public final n87 A;
    public final j87 z;

    public fmb(Context context, j87 j87Var, n87 n87Var) {
        super(context);
        this.z = j87Var;
        this.A = n87Var;
    }

    @Override // j87
    public final boolean d(n87 n87Var) {
        return this.z.d(n87Var);
    }

    @Override // j87
    public final boolean e(j87 j87Var, MenuItem menuItem) {
        return super.e(j87Var, menuItem) || this.z.e(j87Var, menuItem);
    }

    @Override // j87
    public final boolean f(n87 n87Var) {
        return this.z.f(n87Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // j87
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return emb.j(i, "android:menu:actionviewstates:");
    }

    @Override // j87
    public final j87 k() {
        return this.z.k();
    }

    @Override // j87
    public final boolean m() {
        return this.z.m();
    }

    @Override // j87
    public final boolean n() {
        return this.z.n();
    }

    @Override // j87
    public final boolean o() {
        return this.z.o();
    }

    @Override // j87, android.view.Menu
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

    @Override // j87, android.view.Menu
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
