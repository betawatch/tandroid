// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class eo extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public eo(Drawable.ConstantState constantState) {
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
        fo foVar = new fo(null);
        Drawable newDrawable = this.a.newDrawable();
        foVar.b = newDrawable;
        newDrawable.setCallback(foVar.e);
        return foVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        fo foVar = new fo(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        foVar.b = newDrawable;
        newDrawable.setCallback(foVar.e);
        return foVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        fo foVar = new fo(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        foVar.b = newDrawable;
        newDrawable.setCallback(foVar.e);
        return foVar;
    }
}
