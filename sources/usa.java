// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class usa extends s7 {
    public final tsa C0;
    public boolean D0;
    public o7 E0;
    public boolean F0;
    public boolean G0;

    public usa(Context context, tsa tsaVar, int i, int i2, boolean z, hvb hvbVar) {
        super(context, null, i, i2, z, hvbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = tsaVar;
        setDelegate(new rsa(tsaVar));
    }

    @Override // s7
    public final void F() {
        o7 o7Var = this.E0;
        if (o7Var != null) {
            o7Var.k(getSearchField());
        }
    }

    @Override // s7
    public final void G(boolean z) {
        this.C0.a.U(z, true);
    }

    @Override // s7
    public final s7 K(o7 o7Var) {
        this.E0 = o7Var;
        return this;
    }

    @Override // s7
    public final s7 M() {
        N();
        return this;
    }

    @Override // s7
    public final s7 N() {
        this.D0 = true;
        this.C0.a.setSearchItem(this);
        return this;
    }

    @Override // s7
    public final void P(CharSequence charSequence, boolean z) {
        this.C0.a.setSearchFieldText(charSequence);
    }

    @Override // s7
    public final boolean T(boolean z) {
        nsa nsaVar = this.C0.a;
        if (!nsaVar.N) {
            return nsaVar.U(z, true);
        }
        nsaVar.w(z);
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
        tsa tsaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                tsaVar.f = true;
                tsaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !tsaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !tsaVar.a.N()) {
            tsaVar.f = true;
        }
        tsaVar.requestLayout();
    }

    public tsa getParentMenu() {
        return this.C0;
    }

    @Override // s7
    public EditTextBoldCursor getSearchField() {
        return this.C0.a.getSearchField();
    }

    public o7 getSearchListener() {
        return this.E0;
    }

    @Override // s7
    public wsa getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // s7
    public x67 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // s7
    public final boolean j() {
        tsa tsaVar = this.C0;
        return !tsaVar.b || tsaVar.a.M();
    }

    @Override // s7
    public final void o() {
        this.C0.a.setSearchFieldText("");
    }

    @Override // s7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.C0.a.setSearchFieldCaption(charSequence);
    }

    @Override // s7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.C0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        tsa tsaVar = this.C0;
        if (tsaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        nsa nsaVar = tsaVar.a;
        if (tsaVar.isLaidOut() && nsaVar.N() && (!tsaVar.b || (nsaVar.M() && nsaVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Y(z2, z);
    }

    @Override // s7
    public final boolean v() {
        return this.D0;
    }

    @Override // s7
    public final boolean w() {
        return this.C0.a.N;
    }

    @Override // s7
    public final boolean x() {
        return this.C0.a.N;
    }
}
