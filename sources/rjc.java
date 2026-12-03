// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rjc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public rjc(Drawable.ConstantState constantState) {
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
        sjc sjcVar = new sjc();
        sjcVar.b = (VectorDrawable) this.a.newDrawable();
        return sjcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        sjc sjcVar = new sjc();
        sjcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return sjcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        sjc sjcVar = new sjc();
        sjcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return sjcVar;
    }
}
