// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
