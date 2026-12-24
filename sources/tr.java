// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tr extends bm2 {
    public boolean H;
    public final sr r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public tr(sr srVar) {
        super((Object) srVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = srVar;
    }

    @Override // bm2
    public final void V(AttributeSet attributeSet, int i) {
        super.V(attributeSet, R.attr.seekBarStyle);
        sr srVar = this.r;
        Context context = srVar.getContext();
        int[] iArr = qj9.g;
        xh8 R = xh8.R(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) R.c;
        m4d.k(srVar, srVar.getContext(), iArr, attributeSet, (TypedArray) R.c, R.attr.seekBarStyle);
        Drawable H = R.H(0);
        if (H != null) {
            srVar.setThumb(H);
        }
        Drawable G = R.G(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = G;
        if (G != null) {
            G.setCallback(srVar);
            G.setLayoutDirection(srVar.getLayoutDirection());
            if (G.isStateful()) {
                G.setState(srVar.getDrawableState());
            }
            i0();
        }
        srVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = zx3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = R.D(2);
            this.y = true;
        }
        R.X();
        i0();
    }

    public final void i0() {
        Drawable drawable = this.s;
        if (drawable != null) {
            if (this.y || this.H) {
                Drawable mutate = drawable.mutate();
                this.s = mutate;
                if (this.y) {
                    mutate.setTintList(this.w);
                }
                if (this.H) {
                    this.s.setTintMode(this.x);
                }
                if (this.s.isStateful()) {
                    this.s.setState(this.r.getDrawableState());
                }
            }
        }
    }

    public final void j0(Canvas canvas) {
        if (this.s != null) {
            int max = this.r.getMax();
            if (max > 1) {
                int intrinsicWidth = this.s.getIntrinsicWidth();
                int intrinsicHeight = this.s.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.s.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
