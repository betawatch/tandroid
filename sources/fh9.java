// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fh9 implements ValueAnimator.AnimatorUpdateListener {
    public final ih9 a;
    public final bf2 b;
    public final ImageReceiver c;
    public final long d;
    public ym0 e;
    public ym0 f;
    public Paint g;
    public final StaticLayout h;
    public float i;
    public float j;
    public ValueAnimator k;
    public float l;
    public boolean m;
    public ValueAnimator n;
    public float o;
    public boolean p;

    public fh9(ih9 ih9Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        ld0 ld0Var = new ld0((f6c) null);
        int i = ztc.w0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(ih9Var.a);
        this.c = imageReceiver2;
        this.a = ih9Var;
        bf2 bf2Var = ih9Var.H;
        this.b = bf2Var;
        this.d = j;
        ld0Var.p = 1.0f;
        if (gl3.D(j)) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            ld0Var.q(X1);
            if (muc.D(X1)) {
                str2 = on6.M0(2131745505, null);
                ld0Var.f(1);
                ld0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.Y(null, null, null, null, ld0Var, 0L, null, X1, 0);
                imageReceiver.p0(cm.M(21.0f));
                imageReceiver.h0(0.0f, 0.0f, cm.M(42.0f), cm.M(42.0f));
                Paint d2 = bf2Var.d2("paintChatActionText");
                if (str2 != null || d2 == null) {
                }
                int M = cm.q.x - cm.M(48.0f);
                TextPaint textPaint = new TextPaint(d2);
                this.h = new StaticLayout(TextUtils.ellipsize(str2, textPaint, M, TextUtils.TruncateAt.END), textPaint, (int) Math.ceil(textPaint.measureText(r5, 0, r5.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                return;
            }
            imageReceiver = imageReceiver2;
            str = X1 != null ? gz2.m(0, X1.first_name, X1.last_name) : "";
            imageReceiver.T(X1, ld0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            str = M0 != null ? M0.title : "";
            ld0Var.p(M0);
            imageReceiver.T(M0, ld0Var, null);
        }
        str2 = str;
        imageReceiver.p0(cm.M(21.0f));
        imageReceiver.h0(0.0f, 0.0f, cm.M(42.0f), cm.M(42.0f));
        Paint d22 = bf2Var.d2("paintChatActionText");
        if (str2 != null) {
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        float f5 = f2 / 2.0f;
        float f6 = f - f5;
        float f7 = f + f5;
        float f8 = f4 - f3;
        if (f2 <= f8) {
            return f6 < f3 ? f3 + f5 : f7 > f4 ? f4 - f5 : f;
        }
        float f9 = (f3 + f4) / 2.0f;
        float f10 = f2 - f8;
        float max = Math.max(0.0f, f3 - f6);
        float max2 = Math.max(0.0f, f7 - f4);
        float f11 = max + max2;
        return f11 < 0.1f ? f9 : y40.B(f10, 2.0f, (max - max2) / f11, f9);
    }

    public final void a(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f - f3, f2 - f3);
        canvas.scale(f3 / cm.M(21.0f), f3 / cm.M(21.0f));
        float f5 = ((this.l * 0.25f) + 0.75f) * f4;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.setAlpha(f5);
        imageReceiver.g(canvas);
        canvas.restore();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (valueAnimator == this.n) {
            this.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (valueAnimator == this.k) {
            this.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
        this.a.invalidateSelf();
    }
}
