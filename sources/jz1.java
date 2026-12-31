// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class jz1 extends d79 {
    public final un H;
    public final gz1 I;
    public hz1 r;
    public iz1 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public jz1(Context context, int i) {
        super(context);
        this.H = new un(this, 0L, 320L, t43.h);
        this.I = new gz1(this, (byte) 0);
        this.w = i;
    }

    public hz1 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(hz1 hz1Var, boolean z) {
        iz1 iz1Var;
        int ordinal;
        iz1 iz1Var2;
        iz1 iz1Var3;
        if (z && hz1Var == this.r) {
            return;
        }
        hz1 hz1Var2 = this.r;
        this.r = hz1Var;
        gz1 gz1Var = this.I;
        if (z && hz1Var2 != null) {
            iz1[] values = iz1.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    iz1Var2 = null;
                    break;
                }
                iz1Var2 = values[i];
                if (iz1Var2.a == hz1Var2 && iz1Var2.b == hz1Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (iz1Var2 != null) {
                hz1 hz1Var3 = this.r;
                iz1[] values2 = iz1.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        iz1Var3 = null;
                        break;
                    }
                    iz1Var3 = values2[i2];
                    if (iz1Var3.a == hz1Var2 && iz1Var3.b == hz1Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (iz1Var3 != this.s) {
                    this.s = iz1Var3;
                    a79 a79Var = (a79) gz1Var.get(iz1Var3);
                    a79Var.stop();
                    if (iz1Var3 == iz1.e) {
                        a79Var.L(30);
                        a79Var.P(false, 0.0f);
                    } else if (iz1Var3 == iz1.d) {
                        a79Var.L(60);
                        a79Var.P(false, 0.5f);
                    } else {
                        a79Var.P(false, 0.0f);
                    }
                    a79Var.G(0);
                    a79Var.v0 = new ro1(this, (byte) 21);
                    setAnimation(a79Var);
                    pm.h3(new sy4(a79Var, (byte) 8));
                    ordinal = hz1Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(rf6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(rf6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        hz1 hz1Var4 = this.r;
        iz1[] values3 = iz1.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                iz1Var = null;
                break;
            }
            iz1Var = values3[i3];
            if (iz1Var.a == hz1Var4) {
                break;
            } else {
                i3++;
            }
        }
        a79 a79Var2 = (a79) gz1Var.get(iz1Var);
        a79Var2.stop();
        a79Var2.P(false, hz1Var != hz1.a ? 0.0f : 0.5f);
        setAnimation(a79Var2);
        ordinal = hz1Var.ordinal();
        if (ordinal != 0) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.H.e(this.x);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (e < 1.0f) {
            if (e > 0.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            float A = of4.A(1.0f, e, 0.6f, 0.4f);
            canvas2.scale(A, A, width, height);
            super.onDraw(canvas);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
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
            this.y.setAlpha((int) (255.0f * e));
            canvas2.save();
            float f = (e * 0.6f) + 0.4f;
            canvas2.scale(f, f, width, height);
            this.y.draw(canvas2);
            canvas2.restore();
        }
    }

    public jz1(Context context) {
        this(context, 32);
    }
}
