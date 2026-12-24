// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kxa extends t7 {
    public final jxa C0;
    public boolean D0;
    public p7 E0;
    public boolean F0;
    public boolean G0;

    public kxa(Context context, jxa jxaVar, int i, int i2, boolean z, k0c k0cVar) {
        super(context, null, i, i2, z, k0cVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = jxaVar;
        setDelegate(new hxa(jxaVar));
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
        this.C0.a.T(z, true);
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
        dxa dxaVar = this.C0.a;
        if (!dxaVar.N) {
            return dxaVar.T(z, true);
        }
        dxaVar.w(z);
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
        jxa jxaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                jxaVar.f = true;
                jxaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !jxaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !jxaVar.a.M()) {
            jxaVar.f = true;
        }
        jxaVar.requestLayout();
    }

    public jxa getParentMenu() {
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
    public mxa getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // t7
    public y97 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // t7
    public final boolean j() {
        jxa jxaVar = this.C0;
        return !jxaVar.b || jxaVar.a.L();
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
        jxa jxaVar = this.C0;
        if (jxaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        dxa dxaVar = jxaVar.a;
        if (jxaVar.isLaidOut() && dxaVar.M() && (!jxaVar.b || (dxaVar.L() && dxaVar.getActionModeFactor() > 0.0f))) {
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
