// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class p02 extends db9 {
    public final gn E;
    public final m02 F;
    public n02 r;
    public o02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public p02(Context context, int i) {
        super(context);
        this.E = new gn(this, 0L, 320L, f73.h);
        this.F = new m02(this, (byte) 0);
        this.w = i;
    }

    public n02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(n02 n02Var, boolean z) {
        o02 o02Var;
        int ordinal;
        o02 o02Var2;
        o02 o02Var3;
        if (z && n02Var == this.r) {
            return;
        }
        n02 n02Var2 = this.r;
        this.r = n02Var;
        m02 m02Var = this.F;
        if (z && n02Var2 != null) {
            o02[] values = o02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    o02Var2 = null;
                    break;
                }
                o02Var2 = values[i];
                if (o02Var2.a == n02Var2 && o02Var2.b == n02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (o02Var2 != null) {
                n02 n02Var3 = this.r;
                o02[] values2 = o02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        o02Var3 = null;
                        break;
                    }
                    o02Var3 = values2[i2];
                    if (o02Var3.a == n02Var2 && o02Var3.b == n02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (o02Var3 != this.s) {
                    this.s = o02Var3;
                    ab9 ab9Var = (ab9) m02Var.get(o02Var3);
                    ab9Var.stop();
                    if (o02Var3 == o02.e) {
                        ab9Var.L(30);
                        ab9Var.P(false, 0.0f);
                    } else if (o02Var3 == o02.d) {
                        ab9Var.L(60);
                        ab9Var.P(false, 0.5f);
                    } else {
                        ab9Var.P(false, 0.0f);
                    }
                    ab9Var.G(0);
                    ab9Var.u0 = new hp1(this, (byte) 19);
                    setAnimation(ab9Var);
                    bm.f3(new d05(ab9Var, (byte) 8));
                    ordinal = n02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(fi6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(fi6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        n02 n02Var4 = this.r;
        o02[] values3 = o02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                o02Var = null;
                break;
            }
            o02Var = values3[i3];
            if (o02Var.a == n02Var4) {
                break;
            } else {
                i3++;
            }
        }
        ab9 ab9Var2 = (ab9) m02Var.get(o02Var);
        ab9Var2.stop();
        ab9Var2.P(false, n02Var != n02.a ? 0.0f : 0.5f);
        setAnimation(ab9Var2);
        ordinal = n02Var.ordinal();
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
            float z = go4.z(1.0f, d, 0.6f, 0.4f);
            canvas2.scale(z, z, width, height);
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

    public p02(Context context) {
        this(context, 32);
    }
}
