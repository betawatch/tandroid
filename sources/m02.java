// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class m02 extends sa9 {
    public final sn H;
    public final j02 I;
    public k02 r;
    public l02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public m02(Context context, int i) {
        super(context);
        this.H = new sn(this, 0L, 320L, h63.h);
        this.I = new j02(this, (byte) 0);
        this.w = i;
    }

    public k02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(k02 k02Var, boolean z) {
        l02 l02Var;
        int ordinal;
        l02 l02Var2;
        l02 l02Var3;
        if (z && k02Var == this.r) {
            return;
        }
        k02 k02Var2 = this.r;
        this.r = k02Var;
        j02 j02Var = this.I;
        if (z && k02Var2 != null) {
            l02[] values = l02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    l02Var2 = null;
                    break;
                }
                l02Var2 = values[i];
                if (l02Var2.a == k02Var2 && l02Var2.b == k02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (l02Var2 != null) {
                k02 k02Var3 = this.r;
                l02[] values2 = l02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        l02Var3 = null;
                        break;
                    }
                    l02Var3 = values2[i2];
                    if (l02Var3.a == k02Var2 && l02Var3.b == k02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (l02Var3 != this.s) {
                    this.s = l02Var3;
                    pa9 pa9Var = (pa9) j02Var.get(l02Var3);
                    pa9Var.stop();
                    if (l02Var3 == l02.e) {
                        pa9Var.L(30);
                        pa9Var.P(false, 0.0f);
                    } else if (l02Var3 == l02.d) {
                        pa9Var.L(60);
                        pa9Var.P(false, 0.5f);
                    } else {
                        pa9Var.P(false, 0.0f);
                    }
                    pa9Var.G(0);
                    pa9Var.v0 = new ep1(this, (byte) 21);
                    setAnimation(pa9Var);
                    nm.h3(new h15(pa9Var, (byte) 8));
                    ordinal = k02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(ki6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(ki6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        k02 k02Var4 = this.r;
        l02[] values3 = l02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                l02Var = null;
                break;
            }
            l02Var = values3[i3];
            if (l02Var.a == k02Var4) {
                break;
            } else {
                i3++;
            }
        }
        pa9 pa9Var2 = (pa9) j02Var.get(l02Var);
        pa9Var2.stop();
        pa9Var2.P(false, k02Var != k02.a ? 0.0f : 0.5f);
        setAnimation(pa9Var2);
        ordinal = k02Var.ordinal();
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
            float z = rh4.z(1.0f, e, 0.6f, 0.4f);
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

    public m02(Context context) {
        this(context, 32);
    }
}
