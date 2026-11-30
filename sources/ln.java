// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ln extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ln(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        mn mnVar = new mn(null);
        Drawable newDrawable = this.a.newDrawable();
        mnVar.b = newDrawable;
        newDrawable.setCallback(mnVar.e);
        return mnVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        mn mnVar = new mn(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        mnVar.b = newDrawable;
        newDrawable.setCallback(mnVar.e);
        return mnVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        mn mnVar = new mn(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        mnVar.b = newDrawable;
        newDrawable.setCallback(mnVar.e);
        return mnVar;
    }
}
