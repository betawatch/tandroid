// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class h22 extends tj9 {
    public final go H;
    public final e22 I;
    public f22 r;
    public g22 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public h22(Context context, int i) {
        super(context);
        this.H = new go(this, 0L, 320L, d93.h);
        this.I = new e22(this, (byte) 0);
        this.w = i;
    }

    public f22 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(f22 f22Var, boolean z) {
        g22 g22Var;
        int ordinal;
        g22 g22Var2;
        g22 g22Var3;
        if (z && f22Var == this.r) {
            return;
        }
        f22 f22Var2 = this.r;
        this.r = f22Var;
        e22 e22Var = this.I;
        if (z && f22Var2 != null) {
            g22[] values = g22.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    g22Var2 = null;
                    break;
                }
                g22Var2 = values[i];
                if (g22Var2.a == f22Var2 && g22Var2.b == f22Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (g22Var2 != null) {
                f22 f22Var3 = this.r;
                g22[] values2 = g22.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        g22Var3 = null;
                        break;
                    }
                    g22Var3 = values2[i2];
                    if (g22Var3.a == f22Var2 && g22Var3.b == f22Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (g22Var3 != this.s) {
                    this.s = g22Var3;
                    qj9 qj9Var = (qj9) e22Var.get(g22Var3);
                    qj9Var.stop();
                    if (g22Var3 == g22.e) {
                        qj9Var.L(30);
                        qj9Var.P(false, 0.0f);
                    } else if (g22Var3 == g22.d) {
                        qj9Var.L(60);
                        qj9Var.P(false, 0.5f);
                    } else {
                        qj9Var.P(false, 0.0f);
                    }
                    qj9Var.G(0);
                    qj9Var.v0 = new tq1(this, (byte) 21);
                    setAnimation(qj9Var);
                    an.h3(new i55(qj9Var, (byte) 8));
                    ordinal = f22Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(qo6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(qo6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        f22 f22Var4 = this.r;
        g22[] values3 = g22.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                g22Var = null;
                break;
            }
            g22Var = values3[i3];
            if (g22Var.a == f22Var4) {
                break;
            } else {
                i3++;
            }
        }
        qj9 qj9Var2 = (qj9) e22Var.get(g22Var);
        qj9Var2.stop();
        qj9Var2.P(false, f22Var != f22.a ? 0.0f : 0.5f);
        setAnimation(qj9Var2);
        ordinal = f22Var.ordinal();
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
            float z = kl4.z(1.0f, e, 0.6f, 0.4f);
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

    public h22(Context context) {
        this(context, 32);
    }
}
