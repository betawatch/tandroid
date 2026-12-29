// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nva extends r7 {
    public final mva F0;
    public boolean G0;
    public n7 H0;
    public boolean I0;
    public boolean J0;

    public nva(Context context, mva mvaVar, int i, int i2, boolean z, ule uleVar) {
        super(context, null, i, i2, z, uleVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = mvaVar;
        setDelegate(new kva(mvaVar));
    }

    @Override // r7
    public final void G() {
        n7 n7Var = this.H0;
        if (n7Var != null) {
            n7Var.k(getSearchField());
        }
    }

    @Override // r7
    public final void H(boolean z) {
        this.F0.a.W(z, true);
    }

    @Override // r7
    public final r7 L(n7 n7Var) {
        this.H0 = n7Var;
        return this;
    }

    @Override // r7
    public final r7 N() {
        O();
        return this;
    }

    @Override // r7
    public final r7 O() {
        this.G0 = true;
        this.F0.a.setSearchItem(this);
        return this;
    }

    @Override // r7
    public final void Q(CharSequence charSequence, boolean z) {
        this.F0.a.setSearchFieldText(charSequence);
    }

    @Override // r7
    public final boolean U(boolean z) {
        gva gvaVar = this.F0.a;
        if (!gvaVar.Q) {
            return gvaVar.W(z, true);
        }
        gvaVar.y(z);
        return false;
    }

    public final void Y() {
        if (this.I0) {
            return;
        }
        super.setVisibility(8);
    }

    public final void Z(boolean z, boolean z2) {
        boolean z3 = this.I0;
        mva mvaVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                mvaVar.f = true;
                mvaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !mvaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !mvaVar.a.O()) {
            mvaVar.f = true;
        }
        mvaVar.requestLayout();
    }

    public mva getParentMenu() {
        return this.F0;
    }

    @Override // r7
    public EditTextBoldCursor getSearchField() {
        return this.F0.a.getSearchField();
    }

    public n7 getSearchListener() {
        return this.H0;
    }

    @Override // r7
    public pva getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override // r7
    public y97 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override // r7
    public final boolean j() {
        mva mvaVar = this.F0;
        return !mvaVar.b || mvaVar.a.N();
    }

    @Override // r7
    public final void o() {
        this.F0.a.setSearchFieldText("");
    }

    @Override // r7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.F0.a.setSearchFieldCaption(charSequence);
    }

    @Override // r7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.F0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        mva mvaVar = this.F0;
        if (mvaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        gva gvaVar = mvaVar.a;
        if (mvaVar.isLaidOut() && gvaVar.O() && (!mvaVar.b || (gvaVar.N() && gvaVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Z(z2, z);
    }

    @Override // r7
    public final boolean v() {
        return this.G0;
    }

    @Override // r7
    public final boolean w() {
        return this.F0.a.Q;
    }

    @Override // r7
    public final boolean x() {
        return this.F0.a.Q;
    }
}
