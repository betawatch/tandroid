// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cjb extends k57 implements SubMenu {
    public final o57 A;
    public final k57 z;

    public cjb(Context context, k57 k57Var, o57 o57Var) {
        super(context);
        this.z = k57Var;
        this.A = o57Var;
    }

    @Override // k57
    public final boolean d(o57 o57Var) {
        return this.z.d(o57Var);
    }

    @Override // k57
    public final boolean e(k57 k57Var, MenuItem menuItem) {
        return super.e(k57Var, menuItem) || this.z.e(k57Var, menuItem);
    }

    @Override // k57
    public final boolean f(o57 o57Var) {
        return this.z.f(o57Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // k57
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return mm9.j(i, "android:menu:actionviewstates:");
    }

    @Override // k57
    public final k57 k() {
        return this.z.k();
    }

    @Override // k57
    public final boolean m() {
        return this.z.m();
    }

    @Override // k57
    public final boolean n() {
        return this.z.n();
    }

    @Override // k57
    public final boolean o() {
        return this.z.o();
    }

    @Override // k57, android.view.Menu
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

    @Override // k57, android.view.Menu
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
