// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mo extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public mo(Drawable.ConstantState constantState) {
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
        no noVar = new no(null);
        Drawable newDrawable = this.a.newDrawable();
        noVar.b = newDrawable;
        newDrawable.setCallback(noVar.e);
        return noVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        no noVar = new no(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        noVar.b = newDrawable;
        newDrawable.setCallback(noVar.e);
        return noVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        no noVar = new no(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        noVar.b = newDrawable;
        newDrawable.setCallback(noVar.e);
        return noVar;
    }
}
