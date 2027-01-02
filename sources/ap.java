// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ap extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public ap(Drawable.ConstantState constantState) {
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
        bp bpVar = new bp(null);
        Drawable newDrawable = this.a.newDrawable();
        bpVar.b = newDrawable;
        newDrawable.setCallback(bpVar.e);
        return bpVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        bp bpVar = new bp(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        bpVar.b = newDrawable;
        newDrawable.setCallback(bpVar.e);
        return bpVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        bp bpVar = new bp(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        bpVar.b = newDrawable;
        newDrawable.setCallback(bpVar.e);
        return bpVar;
    }
}
