// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sqa extends r7 {
    public final rqa C0;
    public boolean D0;
    public n7 E0;
    public boolean F0;
    public boolean G0;

    public sqa(Context context, rqa rqaVar, int i, int i2, boolean z, atb atbVar) {
        super(context, null, i, i2, z, atbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = rqaVar;
        setDelegate(new pqa(rqaVar));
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
        lqa lqaVar = this.C0.a;
        if (!lqaVar.N) {
            return lqaVar.V(z, true);
        }
        lqaVar.x(z);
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
        rqa rqaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                rqaVar.f = true;
                rqaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !rqaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !rqaVar.a.O()) {
            rqaVar.f = true;
        }
        rqaVar.requestLayout();
    }

    public rqa getParentMenu() {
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
    public uqa getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // r7
    public s57 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // r7
    public final boolean j() {
        rqa rqaVar = this.C0;
        return !rqaVar.b || rqaVar.a.N();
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
        rqa rqaVar = this.C0;
        if (rqaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        lqa lqaVar = rqaVar.a;
        if (rqaVar.isLaidOut() && lqaVar.O() && (!rqaVar.b || (lqaVar.N() && lqaVar.getActionModeFactor() > 0.0f))) {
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
