// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class s02 extends la9 {
    public final gn E;
    public final p02 F;
    public q02 r;
    public r02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public s02(Context context, int i) {
        super(context);
        this.E = new gn(this, 0L, 320L, t63.h);
        this.F = new p02(this, (byte) 0);
        this.w = i;
    }

    public q02 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(q02 q02Var, boolean z) {
        r02 r02Var;
        int ordinal;
        r02 r02Var2;
        r02 r02Var3;
        if (z && q02Var == this.r) {
            return;
        }
        q02 q02Var2 = this.r;
        this.r = q02Var;
        p02 p02Var = this.F;
        if (z && q02Var2 != null) {
            r02[] values = r02.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r02Var2 = null;
                    break;
                }
                r02Var2 = values[i];
                if (r02Var2.a == q02Var2 && r02Var2.b == q02Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (r02Var2 != null) {
                q02 q02Var3 = this.r;
                r02[] values2 = r02.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        r02Var3 = null;
                        break;
                    }
                    r02Var3 = values2[i2];
                    if (r02Var3.a == q02Var2 && r02Var3.b == q02Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (r02Var3 != this.s) {
                    this.s = r02Var3;
                    ia9 ia9Var = (ia9) p02Var.get(r02Var3);
                    ia9Var.stop();
                    if (r02Var3 == r02.e) {
                        ia9Var.L(30);
                        ia9Var.P(false, 0.0f);
                    } else if (r02Var3 == r02.d) {
                        ia9Var.L(60);
                        ia9Var.P(false, 0.5f);
                    } else {
                        ia9Var.P(false, 0.0f);
                    }
                    ia9Var.G(0);
                    ia9Var.u0 = new wj1(this, (byte) 21);
                    setAnimation(ia9Var);
                    bm.f3(new lm1(ia9Var, (byte) 8));
                    ordinal = q02Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(kh6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(kh6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        q02 q02Var4 = this.r;
        r02[] values3 = r02.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                r02Var = null;
                break;
            }
            r02Var = values3[i3];
            if (r02Var.a == q02Var4) {
                break;
            } else {
                i3++;
            }
        }
        ia9 ia9Var2 = (ia9) p02Var.get(r02Var);
        ia9Var2.stop();
        ia9Var2.P(false, q02Var != q02.a ? 0.0f : 0.5f);
        setAnimation(ia9Var2);
        ordinal = q02Var.ordinal();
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
            float A = bh4.A(1.0f, d, 0.6f, 0.4f);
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

    public s02(Context context) {
        this(context, 32);
    }
}
