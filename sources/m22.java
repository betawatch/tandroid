// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class m22 extends yi9 {
    public final io H;
    public final j22 I;
    public k22 r;
    public l22 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public m22(Context context, int i) {
        super(context);
        this.H = new io(this, 0L, 320L, k93.h);
        this.I = new j22(this, (byte) 0);
        this.w = i;
    }

    public k22 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(k22 k22Var, boolean z) {
        l22 l22Var;
        int ordinal;
        l22 l22Var2;
        l22 l22Var3;
        if (z && k22Var == this.r) {
            return;
        }
        k22 k22Var2 = this.r;
        this.r = k22Var;
        j22 j22Var = this.I;
        if (z && k22Var2 != null) {
            l22[] values = l22.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    l22Var2 = null;
                    break;
                }
                l22Var2 = values[i];
                if (l22Var2.a == k22Var2 && l22Var2.b == k22Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (l22Var2 != null) {
                k22 k22Var3 = this.r;
                l22[] values2 = l22.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        l22Var3 = null;
                        break;
                    }
                    l22Var3 = values2[i2];
                    if (l22Var3.a == k22Var2 && l22Var3.b == k22Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (l22Var3 != this.s) {
                    this.s = l22Var3;
                    vi9 vi9Var = (vi9) j22Var.get(l22Var3);
                    vi9Var.stop();
                    if (l22Var3 == l22.e) {
                        vi9Var.L(30);
                        vi9Var.P(false, 0.0f);
                    } else if (l22Var3 == l22.d) {
                        vi9Var.L(60);
                        vi9Var.P(false, 0.5f);
                    } else {
                        vi9Var.P(false, 0.0f);
                    }
                    vi9Var.G(0);
                    vi9Var.v0 = new xq1(this, (byte) 21);
                    setAnimation(vi9Var);
                    cn.g3(new l55(vi9Var, (byte) 8));
                    ordinal = k22Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(uo6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(uo6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        k22 k22Var4 = this.r;
        l22[] values3 = l22.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                l22Var = null;
                break;
            }
            l22Var = values3[i3];
            if (l22Var.a == k22Var4) {
                break;
            } else {
                i3++;
            }
        }
        vi9 vi9Var2 = (vi9) j22Var.get(l22Var);
        vi9Var2.stop();
        vi9Var2.P(false, k22Var != k22.a ? 0.0f : 0.5f);
        setAnimation(vi9Var2);
        ordinal = k22Var.ordinal();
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
            float z = pl4.z(1.0f, e, 0.6f, 0.4f);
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

    public m22(Context context) {
        this(context, 32);
    }
}
