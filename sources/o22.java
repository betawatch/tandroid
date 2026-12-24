// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class o22 extends yj9 {
    public final io H;
    public final l22 I;
    public m22 r;
    public n22 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public o22(Context context, int i) {
        super(context);
        this.H = new io(this, 0L, 320L, m93.h);
        this.I = new l22(this, (byte) 0);
        this.w = i;
    }

    public m22 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(m22 m22Var, boolean z) {
        n22 n22Var;
        int ordinal;
        n22 n22Var2;
        n22 n22Var3;
        if (z && m22Var == this.r) {
            return;
        }
        m22 m22Var2 = this.r;
        this.r = m22Var;
        l22 l22Var = this.I;
        if (z && m22Var2 != null) {
            n22[] values = n22.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    n22Var2 = null;
                    break;
                }
                n22Var2 = values[i];
                if (n22Var2.a == m22Var2 && n22Var2.b == m22Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (n22Var2 != null) {
                m22 m22Var3 = this.r;
                n22[] values2 = n22.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        n22Var3 = null;
                        break;
                    }
                    n22Var3 = values2[i2];
                    if (n22Var3.a == m22Var2 && n22Var3.b == m22Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (n22Var3 != this.s) {
                    this.s = n22Var3;
                    vj9 vj9Var = (vj9) l22Var.get(n22Var3);
                    vj9Var.stop();
                    if (n22Var3 == n22.e) {
                        vj9Var.L(30);
                        vj9Var.P(false, 0.0f);
                    } else if (n22Var3 == n22.d) {
                        vj9Var.L(60);
                        vj9Var.P(false, 0.5f);
                    } else {
                        vj9Var.P(false, 0.0f);
                    }
                    vj9Var.G(0);
                    vj9Var.v0 = new zq1(this, (byte) 20);
                    setAnimation(vj9Var);
                    cn.g3(new n55(vj9Var, (byte) 8));
                    ordinal = m22Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(xo6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(xo6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        m22 m22Var4 = this.r;
        n22[] values3 = n22.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                n22Var = null;
                break;
            }
            n22Var = values3[i3];
            if (n22Var.a == m22Var4) {
                break;
            } else {
                i3++;
            }
        }
        vj9 vj9Var2 = (vj9) l22Var.get(n22Var);
        vj9Var2.stop();
        vj9Var2.P(false, m22Var != m22.a ? 0.0f : 0.5f);
        setAnimation(vj9Var2);
        ordinal = m22Var.ordinal();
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
            float z = rl4.z(1.0f, e, 0.6f, 0.4f);
            canvas2.scale(z, z, width, height);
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

    public o22(Context context) {
        this(context, 32);
    }
}
