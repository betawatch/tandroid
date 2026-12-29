// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class n02 extends lc9 {
    public final sn H;
    public final k02 I;
    public l02 r;
    public m02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public n02(Context context, int i) {
        super(context);
        this.H = new sn(this, 0L, 320L, i63.h);
        this.I = new k02(this, (byte) 0);
        this.w = i;
    }

    public l02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(l02 l02Var, boolean z) {
        m02 m02Var;
        int ordinal;
        m02 m02Var2;
        m02 m02Var3;
        if (z && l02Var == this.r) {
            return;
        }
        l02 l02Var2 = this.r;
        this.r = l02Var;
        k02 k02Var = this.I;
        if (z && l02Var2 != null) {
            m02[] values = m02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    m02Var2 = null;
                    break;
                }
                m02Var2 = values[i];
                if (m02Var2.a == l02Var2 && m02Var2.b == l02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (m02Var2 != null) {
                l02 l02Var3 = this.r;
                m02[] values2 = m02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        m02Var3 = null;
                        break;
                    }
                    m02Var3 = values2[i2];
                    if (m02Var3.a == l02Var2 && m02Var3.b == l02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (m02Var3 != this.s) {
                    this.s = m02Var3;
                    ic9 ic9Var = (ic9) k02Var.get(m02Var3);
                    ic9Var.stop();
                    if (m02Var3 == m02.e) {
                        ic9Var.L(30);
                        ic9Var.P(false, 0.0f);
                    } else if (m02Var3 == m02.d) {
                        ic9Var.L(60);
                        ic9Var.P(false, 0.5f);
                    } else {
                        ic9Var.P(false, 0.0f);
                    }
                    ic9Var.G(0);
                    ic9Var.v0 = new jp1(this, (byte) 21);
                    setAnimation(ic9Var);
                    nm.h3(new i15(ic9Var, (byte) 8));
                    ordinal = l02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(fj6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(fj6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        l02 l02Var4 = this.r;
        m02[] values3 = m02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                m02Var = null;
                break;
            }
            m02Var = values3[i3];
            if (m02Var.a == l02Var4) {
                break;
            } else {
                i3++;
            }
        }
        ic9 ic9Var2 = (ic9) k02Var.get(m02Var);
        ic9Var2.stop();
        ic9Var2.P(false, l02Var != l02.a ? 0.0f : 0.5f);
        setAnimation(ic9Var2);
        ordinal = l02Var.ordinal();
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
            float z = sh4.z(1.0f, e, 0.6f, 0.4f);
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

    public n02(Context context) {
        this(context, 32);
    }
}
