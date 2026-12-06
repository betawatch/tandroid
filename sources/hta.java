// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hta extends t7 {
    public final gta C0;
    public boolean D0;
    public p7 E0;
    public boolean F0;
    public boolean G0;

    public hta(Context context, gta gtaVar, int i, int i2, boolean z, nvb nvbVar) {
        super(context, null, i, i2, z, nvbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = gtaVar;
        setDelegate(new eta(gtaVar));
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
        this.C0.a.V(z, true);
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
        ata ataVar = this.C0.a;
        if (!ataVar.N) {
            return ataVar.V(z, true);
        }
        ataVar.x(z);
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
        gta gtaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                gtaVar.f = true;
                gtaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !gtaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !gtaVar.a.N()) {
            gtaVar.f = true;
        }
        gtaVar.requestLayout();
    }

    public gta getParentMenu() {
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
    public jta getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override // t7
    public d77 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override // t7
    public final boolean j() {
        gta gtaVar = this.C0;
        return !gtaVar.b || gtaVar.a.M();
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
        gta gtaVar = this.C0;
        if (gtaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        ata ataVar = gtaVar.a;
        if (gtaVar.isLaidOut() && ataVar.N() && (!gtaVar.b || (ataVar.M() && ataVar.getActionModeFactor() > 0.0f))) {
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
