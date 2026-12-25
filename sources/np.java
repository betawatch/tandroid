// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class np extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public np(Drawable.ConstantState constantState) {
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
        op opVar = new op(null);
        Drawable newDrawable = this.a.newDrawable();
        opVar.b = newDrawable;
        newDrawable.setCallback(opVar.e);
        return opVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        op opVar = new op(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        opVar.b = newDrawable;
        newDrawable.setCallback(opVar.e);
        return opVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        op opVar = new op(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        opVar.b = newDrawable;
        newDrawable.setCallback(opVar.e);
        return opVar;
    }
}
