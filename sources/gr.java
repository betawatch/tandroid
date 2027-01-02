// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gr extends yg2 {
    public boolean H;
    public final fr r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public gr(fr frVar) {
        super((Object) frVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = frVar;
    }

    @Override // yg2
    public final void K(AttributeSet attributeSet, int i) {
        super.K(attributeSet, R.attr.seekBarStyle);
        fr frVar = this.r;
        Context context = frVar.getContext();
        int[] iArr = i39.g;
        lu6 J0 = lu6.J0(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) J0.c;
        eqf.k(frVar, frVar.getContext(), iArr, attributeSet, (TypedArray) J0.c, R.attr.seekBarStyle);
        Drawable E0 = J0.E0(0);
        if (E0 != null) {
            frVar.setThumb(E0);
        }
        Drawable D0 = J0.D0(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = D0;
        if (D0 != null) {
            D0.setCallback(frVar);
            D0.setLayoutDirection(frVar.getLayoutDirection());
            if (D0.isStateful()) {
                D0.setState(frVar.getDrawableState());
            }
            l0();
        }
        frVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = tr3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = J0.C0(2);
            this.y = true;
        }
        J0.O0();
        l0();
    }

    public final void l0() {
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

    public final void o0(Canvas canvas) {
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
