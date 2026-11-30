// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kpa extends r7 {
    public final jpa A0;
    public boolean B0;
    public n7 C0;
    public boolean D0;
    public boolean E0;

    public kpa(Context context, jpa jpaVar, int i, int i2, boolean z, trb trbVar) {
        super(context, null, i, i2, z, trbVar);
        this.D0 = true;
        this.E0 = true;
        this.A0 = jpaVar;
        setDelegate(new gpa(jpaVar));
    }

    @Override // r7
    public final void F() {
        n7 n7Var = this.C0;
        if (n7Var != null) {
            n7Var.k(getSearchField());
        }
    }

    @Override // r7
    public final void G(boolean z) {
        this.A0.a.F(z, true);
    }

    @Override // r7
    public final r7 K(n7 n7Var) {
        this.C0 = n7Var;
        return this;
    }

    @Override // r7
    public final r7 M() {
        N();
        return this;
    }

    @Override // r7
    public final r7 N() {
        this.B0 = true;
        this.A0.a.setSearchItem(this);
        return this;
    }

    @Override // r7
    public final void P(CharSequence charSequence, boolean z) {
        this.A0.a.setSearchFieldText(charSequence);
    }

    @Override // r7
    public final boolean T(boolean z) {
        cpa cpaVar = this.A0.a;
        if (!cpaVar.L) {
            return cpaVar.F(z, true);
        }
        cpaVar.o(z);
        return false;
    }

    public final void X() {
        if (this.D0) {
            return;
        }
        super.setVisibility(8);
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.D0;
        jpa jpaVar = this.A0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                jpaVar.f = true;
                jpaVar.requestLayout();
                return;
            } else {
                if (!z || getVisibility() == 0) {
                    return;
                }
                super.setVisibility(0);
                return;
            }
        }
        this.D0 = z;
        if (z) {
            setEnabled(this.E0);
            super.setVisibility(0);
        } else {
            this.E0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !jpaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !jpaVar.a.z()) {
            jpaVar.f = true;
        }
        jpaVar.requestLayout();
    }

    public jpa getParentMenu() {
        return this.A0;
    }

    @Override // r7
    public EditTextBoldCursor getSearchField() {
        return this.A0.a.getSearchField();
    }

    public n7 getSearchListener() {
        return this.C0;
    }

    @Override // r7
    public mpa getSubMenuOverlay() {
        return this.A0.a.getMenuOverlay();
    }

    @Override // r7
    public u47 getSubMenuOverlayHost() {
        return this.A0.a;
    }

    @Override // r7
    public final boolean j() {
        jpa jpaVar = this.A0;
        return !jpaVar.b || jpaVar.a.y();
    }

    @Override // r7
    public final void o() {
        this.A0.a.setSearchFieldText("");
    }

    @Override // r7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.A0.a.setSearchFieldCaption(charSequence);
    }

    @Override // r7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.A0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        jpa jpaVar = this.A0;
        if (jpaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        cpa cpaVar = jpaVar.a;
        if (jpaVar.isLaidOut() && cpaVar.z() && (!jpaVar.b || (cpaVar.y() && cpaVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Y(z2, z);
    }

    @Override // r7
    public final boolean v() {
        return this.B0;
    }

    @Override // r7
    public final boolean w() {
        return this.A0.a.L;
    }

    @Override // r7
    public final boolean x() {
        return this.A0.a.L;
    }
}
