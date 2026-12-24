// default package

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lzc extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public lzc(Drawable.ConstantState constantState) {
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
        mzc mzcVar = new mzc();
        mzcVar.b = (VectorDrawable) this.a.newDrawable();
        return mzcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        mzc mzcVar = new mzc();
        mzcVar.b = (VectorDrawable) this.a.newDrawable(resources);
        return mzcVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        mzc mzcVar = new mzc();
        mzcVar.b = (VectorDrawable) this.a.newDrawable(resources, theme);
        return mzcVar;
    }
}
