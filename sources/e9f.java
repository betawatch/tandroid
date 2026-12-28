// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e9f extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public e9f(Drawable.ConstantState constantState) {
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
        f9f f9fVar = new f9f();
        f9fVar.b = (VectorDrawable) this.a.newDrawable();
        return f9fVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        f9f f9fVar = new f9f();
        f9fVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return f9fVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        f9f f9fVar = new f9f();
        f9fVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return f9fVar;
    }
}
