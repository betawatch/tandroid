// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class er extends gj2 {
    public boolean H;
    public final dr r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public er(dr drVar) {
        super((Object) drVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = drVar;
    }

    @Override // gj2
    public final void S(AttributeSet attributeSet, int i) {
        super.S(attributeSet, R.attr.seekBarStyle);
        dr drVar = this.r;
        Context context = drVar.getContext();
        int[] iArr = dc9.g;
        cc7 L = cc7.L(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) L.c;
        cif.k(drVar, drVar.getContext(), iArr, attributeSet, (TypedArray) L.c, R.attr.seekBarStyle);
        Drawable A = L.A(0);
        if (A != null) {
            drVar.setThumb(A);
        }
        Drawable z = L.z(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = z;
        if (z != null) {
            z.setCallback(drVar);
            z.setLayoutDirection(drVar.getLayoutDirection());
            if (z.isStateful()) {
                z.setState(drVar.getDrawableState());
            }
            u0();
        }
        drVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = tu3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = L.x(2);
            this.y = true;
        }
        L.Q();
        u0();
    }

    public final void u0() {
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

    public final void v0(Canvas canvas) {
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
