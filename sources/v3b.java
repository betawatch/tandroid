// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v3b extends t7 {
    public final u3b F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public v3b(Context context, u3b u3bVar, int i, int i2, boolean z, bqd bqdVar) {
        super(context, null, i, i2, z, bqdVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = u3bVar;
        setDelegate(new s3b(u3bVar));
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
        this.F0.a.V(z, true);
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
        o3b o3bVar = this.F0.a;
        if (!o3bVar.Q) {
            return o3bVar.V(z, true);
        }
        o3bVar.y(z);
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
        u3b u3bVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                u3bVar.f = true;
                u3bVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !u3bVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !u3bVar.a.N()) {
            u3bVar.f = true;
        }
        u3bVar.requestLayout();
    }

    public u3b getParentMenu() {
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
    public x3b getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override // t7
    public cf7 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override // t7
    public final boolean j() {
        u3b u3bVar = this.F0;
        return !u3bVar.b || u3bVar.a.M();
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
        u3b u3bVar = this.F0;
        if (u3bVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        o3b o3bVar = u3bVar.a;
        if (u3bVar.isLaidOut() && o3bVar.N() && (!u3bVar.b || (o3bVar.M() && o3bVar.getActionModeFactor() > 0.0f))) {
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
