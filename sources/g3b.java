// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g3b extends t7 {
    public final f3b F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public g3b(Context context, f3b f3bVar, int i, int i2, boolean z, f6c f6cVar) {
        super(context, null, i, i2, z, f6cVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = f3bVar;
        setDelegate(new d3b(f3bVar));
    }

    @Override // t7
    public final void F() {
        p7 p7Var = this.H0;
        if (p7Var != null) {
            p7Var.k(getSearchField());
        }
    }

    @Override // t7
    public final void G(boolean z) {
        this.F0.a.T(z, true);
    }

    @Override // t7
    public final t7 K(p7 p7Var) {
        this.H0 = p7Var;
        return this;
    }

    @Override // t7
    public final t7 M() {
        N();
        return this;
    }

    @Override // t7
    public final t7 N() {
        this.G0 = true;
        this.F0.a.setSearchItem(this);
        return this;
    }

    @Override // t7
    public final void P(CharSequence charSequence, boolean z) {
        this.F0.a.setSearchFieldText(charSequence);
    }

    @Override // t7
    public final boolean T(boolean z) {
        z2b z2bVar = this.F0.a;
        if (!z2bVar.Q) {
            return z2bVar.T(z, true);
        }
        z2bVar.w(z);
        return false;
    }

    public final void X() {
        if (this.I0) {
            return;
        }
        super.setVisibility(8);
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.I0;
        f3b f3bVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                f3bVar.f = true;
                f3bVar.requestLayout();
                return;
            } else {
                if (!z || getVisibility() == 0) {
                    return;
                }
                super.setVisibility(0);
                return;
            }
        }
        this.I0 = z;
        if (z) {
            setEnabled(this.J0);
            super.setVisibility(0);
        } else {
            this.J0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !f3bVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !f3bVar.a.M()) {
            f3bVar.f = true;
        }
        f3bVar.requestLayout();
    }

    public f3b getParentMenu() {
        return this.F0;
    }

    @Override // t7
    public EditTextBoldCursor getSearchField() {
        return this.F0.a.getSearchField();
    }

    public p7 getSearchListener() {
        return this.H0;
    }

    @Override // t7
    public i3b getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override // t7
    public me7 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override // t7
    public final boolean j() {
        f3b f3bVar = this.F0;
        return !f3bVar.b || f3bVar.a.K();
    }

    @Override // t7
    public final void o() {
        this.F0.a.setSearchFieldText("");
    }

    @Override // t7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.F0.a.setSearchFieldCaption(charSequence);
    }

    @Override // t7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.F0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        f3b f3bVar = this.F0;
        if (f3bVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        z2b z2bVar = f3bVar.a;
        if (f3bVar.isLaidOut() && z2bVar.M() && (!f3bVar.b || (z2bVar.K() && z2bVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Y(z2, z);
    }

    @Override // t7
    public final boolean v() {
        return this.G0;
    }

    @Override // t7
    public final boolean w() {
        return this.F0.a.Q;
    }

    @Override // t7
    public final boolean x() {
        return this.F0.a.Q;
    }
}
