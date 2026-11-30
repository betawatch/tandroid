// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class phc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public phc(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        qhc qhcVar = new qhc();
        qhcVar.b = (VectorDrawable) this.a.newDrawable();
        return qhcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        qhc qhcVar = new qhc();
        qhcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return qhcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        qhc qhcVar = new qhc();
        qhcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return qhcVar;
    }
}
