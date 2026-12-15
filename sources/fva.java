// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fva extends t7 {
    public final eva C0;
    public boolean D0;
    public p7 E0;
    public boolean F0;
    public boolean G0;

    public fva(Context context, eva evaVar, int i, int i2, boolean z, rxb rxbVar) {
        super(context, null, i, i2, z, rxbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = evaVar;
        setDelegate(new cva(evaVar));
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
        yua yuaVar = this.C0.a;
        if (!yuaVar.N) {
            return yuaVar.U(z, true);
        }
        yuaVar.x(z);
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
        eva evaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                evaVar.f = true;
                evaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !evaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !evaVar.a.N()) {
            evaVar.f = true;
        }
        evaVar.requestLayout();
    }

    public eva getParentMenu() {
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
    public hva getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // t7
    public q87 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // t7
    public final boolean j() {
        eva evaVar = this.C0;
        return !evaVar.b || evaVar.a.M();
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
        eva evaVar = this.C0;
        if (evaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        yua yuaVar = evaVar.a;
        if (evaVar.isLaidOut() && yuaVar.N() && (!evaVar.b || (yuaVar.M() && yuaVar.getActionModeFactor() > 0.0f))) {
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
