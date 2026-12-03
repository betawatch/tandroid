// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class j02 extends n79 {
    public final tm E;
    public final g02 F;
    public h02 r;
    public i02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public j02(Context context, int i) {
        super(context);
        this.E = new tm(this, 0L, 320L, j63.h);
        this.F = new g02(this, (byte) 0);
        this.w = i;
    }

    public h02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(h02 h02Var, boolean z) {
        i02 i02Var;
        int ordinal;
        i02 i02Var2;
        i02 i02Var3;
        if (z && h02Var == this.r) {
            return;
        }
        h02 h02Var2 = this.r;
        this.r = h02Var;
        g02 g02Var = this.F;
        if (z && h02Var2 != null) {
            i02[] values = i02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i02Var2 = null;
                    break;
                }
                i02Var2 = values[i];
                if (i02Var2.a == h02Var2 && i02Var2.b == h02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i02Var2 != null) {
                h02 h02Var3 = this.r;
                i02[] values2 = i02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        i02Var3 = null;
                        break;
                    }
                    i02Var3 = values2[i2];
                    if (i02Var3.a == h02Var2 && i02Var3.b == h02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i02Var3 != this.s) {
                    this.s = i02Var3;
                    k79 k79Var = (k79) g02Var.get(i02Var3);
                    k79Var.stop();
                    if (i02Var3 == i02.e) {
                        k79Var.L(30);
                        k79Var.P(false, 0.0f);
                    } else if (i02Var3 == i02.d) {
                        k79Var.L(60);
                        k79Var.P(false, 0.5f);
                    } else {
                        k79Var.P(false, 0.0f);
                    }
                    k79Var.G(0);
                    k79Var.u0 = new ap1(this, (byte) 19);
                    setAnimation(k79Var);
                    ol.d3(new am1(k79Var, (byte) 8));
                    ordinal = h02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(of6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(of6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        h02 h02Var4 = this.r;
        i02[] values3 = i02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                i02Var = null;
                break;
            }
            i02Var = values3[i3];
            if (i02Var.a == h02Var4) {
                break;
            } else {
                i3++;
            }
        }
        k79 k79Var2 = (k79) g02Var.get(i02Var);
        k79Var2.stop();
        k79Var2.P(false, h02Var != h02.a ? 0.0f : 0.5f);
        setAnimation(k79Var2);
        ordinal = h02Var.ordinal();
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
            float A = ig4.A(1.0f, d, 0.6f, 0.4f);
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

    public j02(Context context) {
        this(context, 32);
    }
}
