// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rr extends rl2 {
    public boolean H;
    public final qr r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public rr(qr qrVar) {
        super((Object) qrVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = qrVar;
    }

    @Override // rl2
    public final void W(AttributeSet attributeSet, int i) {
        super.W(attributeSet, R.attr.seekBarStyle);
        qr qrVar = this.r;
        Context context = qrVar.getContext();
        int[] iArr = li9.g;
        sg8 T = sg8.T(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) T.c;
        dme.k(qrVar, qrVar.getContext(), iArr, attributeSet, (TypedArray) T.c, R.attr.seekBarStyle);
        Drawable L = T.L(0);
        if (L != null) {
            qrVar.setThumb(L);
        }
        Drawable J = T.J(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = J;
        if (J != null) {
            J.setCallback(qrVar);
            J.setLayoutDirection(qrVar.getLayoutDirection());
            if (J.isStateful()) {
                J.setState(qrVar.getDrawableState());
            }
            h0();
        }
        qrVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = sx3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = T.H(2);
            this.y = true;
        }
        T.X();
        h0();
    }

    public final void h0() {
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
