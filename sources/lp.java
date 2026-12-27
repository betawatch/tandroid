// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lp extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public lp(Drawable.ConstantState constantState) {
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
        mp mpVar = new mp(null);
        Drawable newDrawable = this.a.newDrawable();
        mpVar.b = newDrawable;
        newDrawable.setCallback(mpVar.e);
        return mpVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        mp mpVar = new mp(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        mpVar.b = newDrawable;
        newDrawable.setCallback(mpVar.e);
        return mpVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        mp mpVar = new mp(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        mpVar.b = newDrawable;
        newDrawable.setCallback(mpVar.e);
        return mpVar;
    }
}
