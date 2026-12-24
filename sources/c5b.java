// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c5b extends t7 {
    public final b5b F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public c5b(Context context, b5b b5bVar, int i, int i2, boolean z, h8c h8cVar) {
        super(context, null, i, i2, z, h8cVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = b5bVar;
        setDelegate(new z4b(b5bVar));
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
        this.F0.a.U(z, true);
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
        v4b v4bVar = this.F0.a;
        if (!v4bVar.Q) {
            return v4bVar.U(z, true);
        }
        v4bVar.y(z);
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
        b5b b5bVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                b5bVar.f = true;
                b5bVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !b5bVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !b5bVar.a.N()) {
            b5bVar.f = true;
        }
        b5bVar.requestLayout();
    }

    public b5b getParentMenu() {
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
    public e5b getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override // t7
    public zf7 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override // t7
    public final boolean j() {
        b5b b5bVar = this.F0;
        return !b5bVar.b || b5bVar.a.M();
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
        b5b b5bVar = this.F0;
        if (b5bVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        v4b v4bVar = b5bVar.a;
        if (b5bVar.isLaidOut() && v4bVar.N() && (!b5bVar.b || (v4bVar.M() && v4bVar.getActionModeFactor() > 0.0f))) {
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
