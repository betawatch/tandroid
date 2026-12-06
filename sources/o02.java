// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class o02 extends g99 {
    public final zm E;
    public final l02 F;
    public m02 r;
    public n02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public o02(Context context, int i) {
        super(context);
        this.E = new zm(this, 0L, 320L, n63.h);
        this.F = new l02(this, (byte) 0);
        this.w = i;
    }

    public m02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(m02 m02Var, boolean z) {
        n02 n02Var;
        int ordinal;
        n02 n02Var2;
        n02 n02Var3;
        if (z && m02Var == this.r) {
            return;
        }
        m02 m02Var2 = this.r;
        this.r = m02Var;
        l02 l02Var = this.F;
        if (z && m02Var2 != null) {
            n02[] values = n02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    n02Var2 = null;
                    break;
                }
                n02Var2 = values[i];
                if (n02Var2.a == m02Var2 && n02Var2.b == m02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (n02Var2 != null) {
                m02 m02Var3 = this.r;
                n02[] values2 = n02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        n02Var3 = null;
                        break;
                    }
                    n02Var3 = values2[i2];
                    if (n02Var3.a == m02Var2 && n02Var3.b == m02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (n02Var3 != this.s) {
                    this.s = n02Var3;
                    d99 d99Var = (d99) l02Var.get(n02Var3);
                    d99Var.stop();
                    if (n02Var3 == n02.e) {
                        d99Var.L(30);
                        d99Var.P(false, 0.0f);
                    } else if (n02Var3 == n02.d) {
                        d99Var.L(60);
                        d99Var.P(false, 0.5f);
                    } else {
                        d99Var.P(false, 0.0f);
                    }
                    d99Var.G(0);
                    d99Var.u0 = new hp1(this, (byte) 19);
                    setAnimation(d99Var);
                    ul.e3(new gm1(d99Var, (byte) 8));
                    ordinal = m02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(fg6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(fg6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        m02 m02Var4 = this.r;
        n02[] values3 = n02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                n02Var = null;
                break;
            }
            n02Var = values3[i3];
            if (n02Var.a == m02Var4) {
                break;
            } else {
                i3++;
            }
        }
        d99 d99Var2 = (d99) l02Var.get(n02Var);
        d99Var2.stop();
        d99Var2.P(false, m02Var != m02.a ? 0.0f : 0.5f);
        setAnimation(d99Var2);
        ordinal = m02Var.ordinal();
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
            float A = xg4.A(1.0f, d, 0.6f, 0.4f);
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

    public o02(Context context) {
        this(context, 32);
    }
}
