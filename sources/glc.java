// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class glc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public glc(Drawable.ConstantState constantState) {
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
        hlc hlcVar = new hlc();
        hlcVar.b = (VectorDrawable) this.a.newDrawable();
        return hlcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        hlc hlcVar = new hlc();
        hlcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return hlcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        hlc hlcVar = new hlc();
        hlcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return hlcVar;
    }
}
