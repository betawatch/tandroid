// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sgc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public sgc(Drawable.ConstantState constantState) {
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
        tgc tgcVar = new tgc();
        tgcVar.b = (VectorDrawable) this.a.newDrawable();
        return tgcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        tgc tgcVar = new tgc();
        tgcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return tgcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        tgc tgcVar = new tgc();
        tgcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return tgcVar;
    }
}
