// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
