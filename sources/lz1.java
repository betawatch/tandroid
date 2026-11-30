// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class lz1 extends s59 {
    public final mm E;
    public final iz1 F;
    public jz1 r;
    public kz1 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public lz1(Context context, int i) {
        super(context);
        this.E = new mm(this, 0L, 320L, v43.h);
        this.F = new iz1(this, (byte) 0);
        this.w = i;
    }

    public jz1 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(jz1 jz1Var, boolean z) {
        kz1 kz1Var;
        int ordinal;
        kz1 kz1Var2;
        kz1 kz1Var3;
        if (z && jz1Var == this.r) {
            return;
        }
        jz1 jz1Var2 = this.r;
        this.r = jz1Var;
        iz1 iz1Var = this.F;
        if (z && jz1Var2 != null) {
            kz1[] values = kz1.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    kz1Var2 = null;
                    break;
                }
                kz1Var2 = values[i];
                if (kz1Var2.a == jz1Var2 && kz1Var2.b == jz1Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (kz1Var2 != null) {
                jz1 jz1Var3 = this.r;
                kz1[] values2 = kz1.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        kz1Var3 = null;
                        break;
                    }
                    kz1Var3 = values2[i2];
                    if (kz1Var3.a == jz1Var2 && kz1Var3.b == jz1Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (kz1Var3 != this.s) {
                    this.s = kz1Var3;
                    p59 p59Var = (p59) iz1Var.get(kz1Var3);
                    p59Var.stop();
                    if (kz1Var3 == kz1.e) {
                        p59Var.K(30);
                        p59Var.O(false, 0.0f);
                    } else if (kz1Var3 == kz1.d) {
                        p59Var.K(60);
                        p59Var.O(false, 0.5f);
                    } else {
                        p59Var.O(false, 0.0f);
                    }
                    p59Var.F(0);
                    p59Var.u0 = new io1(this, (byte) 17);
                    setAnimation(p59Var);
                    hl.d3(new bl1(p59Var, (byte) 8));
                    ordinal = jz1Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(xd6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(xd6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        jz1 jz1Var4 = this.r;
        kz1[] values3 = kz1.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                kz1Var = null;
                break;
            }
            kz1Var = values3[i3];
            if (kz1Var.a == jz1Var4) {
                break;
            } else {
                i3++;
            }
        }
        p59 p59Var2 = (p59) iz1Var.get(kz1Var);
        p59Var2.stop();
        p59Var2.O(false, jz1Var != jz1.a ? 0.0f : 0.5f);
        setAnimation(p59Var2);
        ordinal = jz1Var.ordinal();
        if (ordinal != 0) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.E.d(this.x);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (d < 1.0f) {
            if (d > 0.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            float A = se4.A(1.0f, d, 0.6f, 0.4f);
            canvas2.scale(A, A, width, height);
            super.onDraw(canvas);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            Drawable drawable = this.y;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.msg_edit).mutate();
                this.y = drawable;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.y.getIntrinsicHeight() / 2;
            int i = (int) width;
            int i2 = (int) height;
            this.y.setBounds(i - intrinsicWidth, i2 - intrinsicHeight, i + intrinsicWidth, i2 + intrinsicHeight);
            this.y.setColorFilter(getColorFilter());
            this.y.setAlpha((int) (255.0f * d));
            canvas2.save();
            float f = (d * 0.6f) + 0.4f;
            canvas2.scale(f, f, width, height);
            this.y.draw(canvas2);
            canvas2.restore();
        }
    }

    public lz1(Context context) {
        this(context, 32);
    }
}
