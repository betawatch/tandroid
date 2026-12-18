// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class r12 extends ei9 {
    public final hn H;
    public final o12 I;
    public p12 r;
    public q12 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public r12(Context context, int i) {
        super(context);
        this.H = new hn(this, 0L, 320L, i83.h);
        this.I = new o12(this, (byte) 0);
        this.w = i;
    }

    public p12 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(p12 p12Var, boolean z) {
        q12 q12Var;
        int ordinal;
        q12 q12Var2;
        q12 q12Var3;
        if (z && p12Var == this.r) {
            return;
        }
        p12 p12Var2 = this.r;
        this.r = p12Var;
        o12 o12Var = this.I;
        if (z && p12Var2 != null) {
            q12[] values = q12.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    q12Var2 = null;
                    break;
                }
                q12Var2 = values[i];
                if (q12Var2.a == p12Var2 && q12Var2.b == p12Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (q12Var2 != null) {
                p12 p12Var3 = this.r;
                q12[] values2 = q12.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        q12Var3 = null;
                        break;
                    }
                    q12Var3 = values2[i2];
                    if (q12Var3.a == p12Var2 && q12Var3.b == p12Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (q12Var3 != this.s) {
                    this.s = q12Var3;
                    bi9 bi9Var = (bi9) o12Var.get(q12Var3);
                    bi9Var.stop();
                    if (q12Var3 == q12.e) {
                        bi9Var.L(30);
                        bi9Var.P(false, 0.0f);
                    } else if (q12Var3 == q12.d) {
                        bi9Var.L(60);
                        bi9Var.P(false, 0.5f);
                    } else {
                        bi9Var.P(false, 0.0f);
                    }
                    bi9Var.G(0);
                    bi9Var.v0 = new fq1(this, (byte) 18);
                    setAnimation(bi9Var);
                    cm.f3(new j45(bi9Var, (byte) 8));
                    ordinal = p12Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(on6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(on6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        p12 p12Var4 = this.r;
        q12[] values3 = q12.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                q12Var = null;
                break;
            }
            q12Var = values3[i3];
            if (q12Var.a == p12Var4) {
                break;
            } else {
                i3++;
            }
        }
        bi9 bi9Var2 = (bi9) o12Var.get(q12Var);
        bi9Var2.stop();
        bi9Var2.P(false, p12Var != p12.a ? 0.0f : 0.5f);
        setAnimation(bi9Var2);
        ordinal = p12Var.ordinal();
        if (ordinal != 0) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.H.d(this.x);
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
            float z = nk4.z(1.0f, d, 0.6f, 0.4f);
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

    public r12(Context context) {
        this(context, 32);
    }
}
