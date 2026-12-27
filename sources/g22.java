// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class g22 extends ti9 {
    public final go H;
    public final d22 I;
    public e22 r;
    public f22 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public g22(Context context, int i) {
        super(context);
        this.H = new go(this, 0L, 320L, c93.h);
        this.I = new d22(this, (byte) 0);
        this.w = i;
    }

    public e22 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(e22 e22Var, boolean z) {
        f22 f22Var;
        int ordinal;
        f22 f22Var2;
        f22 f22Var3;
        if (z && e22Var == this.r) {
            return;
        }
        e22 e22Var2 = this.r;
        this.r = e22Var;
        d22 d22Var = this.I;
        if (z && e22Var2 != null) {
            f22[] values = f22.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    f22Var2 = null;
                    break;
                }
                f22Var2 = values[i];
                if (f22Var2.a == e22Var2 && f22Var2.b == e22Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (f22Var2 != null) {
                e22 e22Var3 = this.r;
                f22[] values2 = f22.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        f22Var3 = null;
                        break;
                    }
                    f22Var3 = values2[i2];
                    if (f22Var3.a == e22Var2 && f22Var3.b == e22Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (f22Var3 != this.s) {
                    this.s = f22Var3;
                    qi9 qi9Var = (qi9) d22Var.get(f22Var3);
                    qi9Var.stop();
                    if (f22Var3 == f22.e) {
                        qi9Var.L(30);
                        qi9Var.P(false, 0.0f);
                    } else if (f22Var3 == f22.d) {
                        qi9Var.L(60);
                        qi9Var.P(false, 0.5f);
                    } else {
                        qi9Var.P(false, 0.0f);
                    }
                    qi9Var.G(0);
                    qi9Var.v0 = new sq1(this, (byte) 21);
                    setAnimation(qi9Var);
                    an.h3(new h55(qi9Var, (byte) 8));
                    ordinal = e22Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(oo6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(oo6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        e22 e22Var4 = this.r;
        f22[] values3 = f22.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                f22Var = null;
                break;
            }
            f22Var = values3[i3];
            if (f22Var.a == e22Var4) {
                break;
            } else {
                i3++;
            }
        }
        qi9 qi9Var2 = (qi9) d22Var.get(f22Var);
        qi9Var2.stop();
        qi9Var2.P(false, e22Var != e22.a ? 0.0f : 0.5f);
        setAnimation(qi9Var2);
        ordinal = e22Var.ordinal();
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
            float z = jl4.z(1.0f, e, 0.6f, 0.4f);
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

    public g22(Context context) {
        this(context, 32);
    }
}
