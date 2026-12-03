// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class k02 extends o79 {
    public final um E;
    public final h02 F;
    public i02 r;
    public j02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public k02(Context context, int i) {
        super(context);
        this.E = new um(this, 0L, 320L, k63.h);
        this.F = new h02(this, (byte) 0);
        this.w = i;
    }

    public i02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(i02 i02Var, boolean z) {
        j02 j02Var;
        int ordinal;
        j02 j02Var2;
        j02 j02Var3;
        if (z && i02Var == this.r) {
            return;
        }
        i02 i02Var2 = this.r;
        this.r = i02Var;
        h02 h02Var = this.F;
        if (z && i02Var2 != null) {
            j02[] values = j02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    j02Var2 = null;
                    break;
                }
                j02Var2 = values[i];
                if (j02Var2.a == i02Var2 && j02Var2.b == i02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (j02Var2 != null) {
                i02 i02Var3 = this.r;
                j02[] values2 = j02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        j02Var3 = null;
                        break;
                    }
                    j02Var3 = values2[i2];
                    if (j02Var3.a == i02Var2 && j02Var3.b == i02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (j02Var3 != this.s) {
                    this.s = j02Var3;
                    l79 l79Var = (l79) h02Var.get(j02Var3);
                    l79Var.stop();
                    if (j02Var3 == j02.e) {
                        l79Var.L(30);
                        l79Var.P(false, 0.0f);
                    } else if (j02Var3 == j02.d) {
                        l79Var.L(60);
                        l79Var.P(false, 0.5f);
                    } else {
                        l79Var.P(false, 0.0f);
                    }
                    l79Var.G(0);
                    l79Var.u0 = new cp1(this, (byte) 19);
                    setAnimation(l79Var);
                    pl.e3(new bm1(l79Var, (byte) 8));
                    ordinal = i02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(qf6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(qf6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        i02 i02Var4 = this.r;
        j02[] values3 = j02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                j02Var = null;
                break;
            }
            j02Var = values3[i3];
            if (j02Var.a == i02Var4) {
                break;
            } else {
                i3++;
            }
        }
        l79 l79Var2 = (l79) h02Var.get(j02Var);
        l79Var2.stop();
        l79Var2.P(false, i02Var != i02.a ? 0.0f : 0.5f);
        setAnimation(l79Var2);
        ordinal = i02Var.ordinal();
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
            float z = en4.z(1.0f, d, 0.6f, 0.4f);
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

    public k02(Context context) {
        this(context, 32);
    }
}
