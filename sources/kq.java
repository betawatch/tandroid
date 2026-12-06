// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kq extends fj2 {
    public boolean E;
    public final jq r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public kq(jq jqVar) {
        super((Object) jqVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.E = false;
        this.r = jqVar;
    }

    @Override // fj2
    public final void B(AttributeSet attributeSet, int i) {
        super.B(attributeSet, R.attr.seekBarStyle);
        jq jqVar = this.r;
        Context context = jqVar.getContext();
        int[] iArr = y89.g;
        ou9 v = ou9.v(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) v.c;
        gpc.k(jqVar, jqVar.getContext(), iArr, attributeSet, (TypedArray) v.c, R.attr.seekBarStyle);
        Drawable p = v.p(0);
        if (p != null) {
            jqVar.setThumb(p);
        }
        Drawable o = v.o(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = o;
        if (o != null) {
            o.setCallback(jqVar);
            o.setLayoutDirection(jqVar.getLayoutDirection());
            if (o.isStateful()) {
                o.setState(jqVar.getDrawableState());
            }
            S();
        }
        jqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = jt3.b(typedArray.getInt(3, -1), this.x);
            this.E = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = v.n(2);
            this.y = true;
        }
        v.y();
        S();
    }

    public final void S() {
        Drawable drawable = this.s;
        if (drawable != null) {
            if (this.y || this.E) {
                Drawable mutate = drawable.mutate();
                this.s = mutate;
                if (this.y) {
                    mutate.setTintList(this.w);
                }
                if (this.E) {
                    this.s.setTintMode(this.x);
                }
                if (this.s.isStateful()) {
                    this.s.setState(this.r.getDrawableState());
                }
            }
        }
    }

    public final void T(Canvas canvas) {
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
