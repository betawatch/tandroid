// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class no extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public no(Drawable.ConstantState constantState) {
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
        oo ooVar = new oo(null);
        Drawable newDrawable = this.a.newDrawable();
        ooVar.b = newDrawable;
        newDrawable.setCallback(ooVar.e);
        return ooVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        oo ooVar = new oo(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        ooVar.b = newDrawable;
        newDrawable.setCallback(ooVar.e);
        return ooVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        oo ooVar = new oo(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        ooVar.b = newDrawable;
        newDrawable.setCallback(ooVar.e);
        return ooVar;
    }
}
