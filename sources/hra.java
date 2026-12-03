// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hra extends r7 {
    public final gra C0;
    public boolean D0;
    public n7 E0;
    public boolean F0;
    public boolean G0;

    public hra(Context context, gra graVar, int i, int i2, boolean z, rtb rtbVar) {
        super(context, null, i, i2, z, rtbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = graVar;
        setDelegate(new era(graVar));
    }

    @Override // r7
    public final void F() {
        n7 n7Var = this.E0;
        if (n7Var != null) {
            n7Var.k(getSearchField());
        }
    }

    @Override // r7
    public final void G(boolean z) {
        this.C0.a.V(z, true);
    }

    @Override // r7
    public final r7 K(n7 n7Var) {
        this.E0 = n7Var;
        return this;
    }

    @Override // r7
    public final r7 M() {
        N();
        return this;
    }

    @Override // r7
    public final r7 N() {
        this.D0 = true;
        this.C0.a.setSearchItem(this);
        return this;
    }

    @Override // r7
    public final void P(CharSequence charSequence, boolean z) {
        this.C0.a.setSearchFieldText(charSequence);
    }

    @Override // r7
    public final boolean T(boolean z) {
        ara araVar = this.C0.a;
        if (!araVar.N) {
            return araVar.V(z, true);
        }
        araVar.w(z);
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
        gra graVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                graVar.f = true;
                graVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !graVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !graVar.a.O()) {
            graVar.f = true;
        }
        graVar.requestLayout();
    }

    public gra getParentMenu() {
        return this.C0;
    }

    @Override // r7
    public EditTextBoldCursor getSearchField() {
        return this.C0.a.getSearchField();
    }

    public n7 getSearchListener() {
        return this.E0;
    }

    @Override // r7
    public jra getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // r7
    public l67 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // r7
    public final boolean j() {
        gra graVar = this.C0;
        return !graVar.b || graVar.a.N();
    }

    @Override // r7
    public final void o() {
        this.C0.a.setSearchFieldText("");
    }

    @Override // r7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.C0.a.setSearchFieldCaption(charSequence);
    }

    @Override // r7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.C0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        gra graVar = this.C0;
        if (graVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        ara araVar = graVar.a;
        if (graVar.isLaidOut() && araVar.O() && (!graVar.b || (araVar.N() && araVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Y(z2, z);
    }

    @Override // r7
    public final boolean v() {
        return this.D0;
    }

    @Override // r7
    public final boolean w() {
        return this.C0.a.N;
    }

    @Override // r7
    public final boolean x() {
        return this.C0.a.N;
    }
}
