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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u39 implements ValueAnimator.AnimatorUpdateListener {
    public final x39 a;
    public final bd2 b;
    public final ImageReceiver c;
    public final long d;
    public am0 e;
    public am0 f;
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

    public u39(x39 x39Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        rc0 rc0Var = new rc0((wqb) null);
        int i = aec.t0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(x39Var.a);
        this.c = imageReceiver2;
        this.a = x39Var;
        bd2 bd2Var = x39Var.E;
        this.b = bd2Var;
        this.d = j;
        rc0Var.p = 1.0f;
        if (fh3.D(j)) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            rc0Var.q(Y1);
            if (nec.D(Y1)) {
                str2 = nd6.M0(2131745597, null);
                rc0Var.f(1);
                rc0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.Z(null, null, null, null, rc0Var, 0L, null, Y1, 0);
                imageReceiver.q0(hm.L(21.0f));
                imageReceiver.i0(0.0f, 0.0f, hm.L(42.0f), hm.L(42.0f));
                Paint c2 = bd2Var.c2("paintChatActionText");
                if (str2 != null || c2 == null) {
                }
                int L = hm.q.x - hm.L(48.0f);
                TextPaint textPaint = new TextPaint(c2);
                this.h = new StaticLayout(TextUtils.ellipsize(str2, textPaint, L, TextUtils.TruncateAt.END), textPaint, (int) Math.ceil(textPaint.measureText(r5, 0, r5.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                return;
            }
            imageReceiver = imageReceiver2;
            str = Y1 != null ? rw2.m(0, Y1.first_name, Y1.last_name) : "";
            imageReceiver.U(Y1, rc0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            str = N0 != null ? N0.title : "";
            rc0Var.p(N0);
            imageReceiver.U(N0, rc0Var, null);
        }
        str2 = str;
        imageReceiver.q0(hm.L(21.0f));
        imageReceiver.i0(0.0f, 0.0f, hm.L(42.0f), hm.L(42.0f));
        Paint c22 = bd2Var.c2("paintChatActionText");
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
        return f11 < 0.1f ? f9 : b10.B(f10, 2.0f, (max - max2) / f11, f9);
    }

    public final void a(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f - f3, f2 - f3);
        canvas.scale(f3 / hm.L(21.0f), f3 / hm.L(21.0f));
        float f5 = ((this.l * 0.25f) + 0.75f) * f4;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.setAlpha(f5);
        imageReceiver.h(canvas, null);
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
