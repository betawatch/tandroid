// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class i02 extends fd9 {
    public final gn E;
    public final f02 F;
    public g02 r;
    public h02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public i02(Context context, int i) {
        super(context);
        this.E = new gn(this, 0L, 320L, a73.h);
        this.F = new f02(this, (byte) 0);
        this.w = i;
    }

    public g02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(g02 g02Var, boolean z) {
        h02 h02Var;
        int ordinal;
        h02 h02Var2;
        h02 h02Var3;
        if (z && g02Var == this.r) {
            return;
        }
        g02 g02Var2 = this.r;
        this.r = g02Var;
        f02 f02Var = this.F;
        if (z && g02Var2 != null) {
            h02[] values = h02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    h02Var2 = null;
                    break;
                }
                h02Var2 = values[i];
                if (h02Var2.a == g02Var2 && h02Var2.b == g02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (h02Var2 != null) {
                g02 g02Var3 = this.r;
                h02[] values2 = h02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        h02Var3 = null;
                        break;
                    }
                    h02Var3 = values2[i2];
                    if (h02Var3.a == g02Var2 && h02Var3.b == g02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (h02Var3 != this.s) {
                    this.s = h02Var3;
                    cd9 cd9Var = (cd9) f02Var.get(h02Var3);
                    cd9Var.stop();
                    if (h02Var3 == h02.e) {
                        cd9Var.L(30);
                        cd9Var.P(false, 0.0f);
                    } else if (h02Var3 == h02.d) {
                        cd9Var.L(60);
                        cd9Var.P(false, 0.5f);
                    } else {
                        cd9Var.P(false, 0.0f);
                    }
                    cd9Var.G(0);
                    cd9Var.s0 = new ep1(this, (byte) 19);
                    setAnimation(cd9Var);
                    bm.g3(new m05(cd9Var, (byte) 8));
                    ordinal = g02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(wi6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(wi6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        g02 g02Var4 = this.r;
        h02[] values3 = h02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                h02Var = null;
                break;
            }
            h02Var = values3[i3];
            if (h02Var.a == g02Var4) {
                break;
            } else {
                i3++;
            }
        }
        cd9 cd9Var2 = (cd9) f02Var.get(h02Var);
        cd9Var2.stop();
        cd9Var2.P(false, g02Var != g02.a ? 0.0f : 0.5f);
        setAnimation(cd9Var2);
        ordinal = g02Var.ordinal();
        if (ordinal != 0) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.E.e(this.x);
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
            float z = ho4.z(1.0f, e, 0.6f, 0.4f);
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

    public i02(Context context) {
        this(context, 32);
    }
}
