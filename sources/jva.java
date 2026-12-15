// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jva extends t7 {
    public final iva C0;
    public boolean D0;
    public p7 E0;
    public boolean F0;
    public boolean G0;

    public jva(Context context, iva ivaVar, int i, int i2, boolean z, ayb aybVar) {
        super(context, null, i, i2, z, aybVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = ivaVar;
        setDelegate(new gva(ivaVar));
    }

    @Override // t7
    public final void F() {
        p7 p7Var = this.E0;
        if (p7Var != null) {
            p7Var.k(getSearchField());
        }
    }

    @Override // t7
    public final void G(boolean z) {
        this.C0.a.U(z, true);
    }

    @Override // t7
    public final t7 K(p7 p7Var) {
        this.E0 = p7Var;
        return this;
    }

    @Override // t7
    public final t7 M() {
        N();
        return this;
    }

    @Override // t7
    public final t7 N() {
        this.D0 = true;
        this.C0.a.setSearchItem(this);
        return this;
    }

    @Override // t7
    public final void P(CharSequence charSequence, boolean z) {
        this.C0.a.setSearchFieldText(charSequence);
    }

    @Override // t7
    public final boolean T(boolean z) {
        cva cvaVar = this.C0.a;
        if (!cvaVar.N) {
            return cvaVar.U(z, true);
        }
        cvaVar.x(z);
        return false;
    }

    public final void X() {
        if (this.F0) {
            return;
        }
        super.setVisibility(8);
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.F0;
        iva ivaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                ivaVar.f = true;
                ivaVar.requestLayout();
                return;
            } else {
                if (!z || getVisibility() == 0) {
                    return;
                }
                super.setVisibility(0);
                return;
            }
        }
        this.F0 = z;
        if (z) {
            setEnabled(this.G0);
            super.setVisibility(0);
        } else {
            this.G0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !ivaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !ivaVar.a.N()) {
            ivaVar.f = true;
        }
        ivaVar.requestLayout();
    }

    public iva getParentMenu() {
        return this.C0;
    }

    @Override // t7
    public EditTextBoldCursor getSearchField() {
        return this.C0.a.getSearchField();
    }

    public p7 getSearchListener() {
        return this.E0;
    }

    @Override // t7
    public lva getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // t7
    public u87 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // t7
    public final boolean j() {
        iva ivaVar = this.C0;
        return !ivaVar.b || ivaVar.a.M();
    }

    @Override // t7
    public final void o() {
        this.C0.a.setSearchFieldText("");
    }

    @Override // t7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.C0.a.setSearchFieldCaption(charSequence);
    }

    @Override // t7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.C0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        iva ivaVar = this.C0;
        if (ivaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        cva cvaVar = ivaVar.a;
        if (ivaVar.isLaidOut() && cvaVar.N() && (!ivaVar.b || (cvaVar.M() && cvaVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Y(z2, z);
    }

    @Override // t7
    public final boolean v() {
        return this.D0;
    }

    @Override // t7
    public final boolean w() {
        return this.C0.a.N;
    }

    @Override // t7
    public final boolean x() {
        return this.C0.a.N;
    }
}
