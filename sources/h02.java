// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class h02 extends t49 {
    public final mn E;
    public final e02 F;
    public f02 r;
    public g02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public h02(Context context, int i) {
        super(context);
        this.E = new mn(this, 0L, 320L, r53.h);
        this.F = new e02(this, (byte) 0);
        this.w = i;
    }

    public f02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(f02 f02Var, boolean z) {
        g02 g02Var;
        int ordinal;
        g02 g02Var2;
        g02 g02Var3;
        if (z && f02Var == this.r) {
            return;
        }
        f02 f02Var2 = this.r;
        this.r = f02Var;
        e02 e02Var = this.F;
        if (z && f02Var2 != null) {
            g02[] values = g02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    g02Var2 = null;
                    break;
                }
                g02Var2 = values[i];
                if (g02Var2.a == f02Var2 && g02Var2.b == f02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (g02Var2 != null) {
                f02 f02Var3 = this.r;
                g02[] values2 = g02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        g02Var3 = null;
                        break;
                    }
                    g02Var3 = values2[i2];
                    if (g02Var3.a == f02Var2 && g02Var3.b == f02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (g02Var3 != this.s) {
                    this.s = g02Var3;
                    q49 q49Var = (q49) e02Var.get(g02Var3);
                    q49Var.stop();
                    if (g02Var3 == g02.e) {
                        q49Var.K(30);
                        q49Var.O(false, 0.0f);
                    } else if (g02Var3 == g02.d) {
                        q49Var.K(60);
                        q49Var.O(false, 0.5f);
                    } else {
                        q49Var.O(false, 0.0f);
                    }
                    q49Var.F(0);
                    q49Var.u0 = new zo1(this, (byte) 19);
                    setAnimation(q49Var);
                    hm.c3(new zl1(q49Var, (byte) 8));
                    ordinal = f02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(nd6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(nd6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        f02 f02Var4 = this.r;
        g02[] values3 = g02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                g02Var = null;
                break;
            }
            g02Var = values3[i3];
            if (g02Var.a == f02Var4) {
                break;
            } else {
                i3++;
            }
        }
        q49 q49Var2 = (q49) e02Var.get(g02Var);
        q49Var2.stop();
        q49Var2.O(false, f02Var != f02.a ? 0.0f : 0.5f);
        setAnimation(q49Var2);
        ordinal = f02Var.ordinal();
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
            float A = te4.A(1.0f, d, 0.6f, 0.4f);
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

    public h02(Context context) {
        this(context, 32);
    }
}
