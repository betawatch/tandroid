// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rg4 extends FrameLayout {
    public final vg0 a;
    public final dd5 b;
    public final int c;
    public final /* synthetic */ ug4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg4(ug4 ug4Var, Context context) {
        super(context);
        this.d = ug4Var;
        dd5 dd5Var = new dd5();
        this.b = dd5Var;
        boolean z = ug4Var.f;
        krd krdVar = ug4Var.a;
        if (!z) {
            this.c = an.M(150.0f);
            vg0 vg0Var = new vg0(context);
            this.a = vg0Var;
            vg0Var.setRoundRadius((int) (an.M(65.0f) / 2.0f));
            addView(vg0Var, tzg.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = mfe.h(mfe.w0).f();
            je0 je0Var = new je0((krd) null);
            je0Var.q(f);
            vg0Var.getImageReceiver().T(f, je0Var, null);
            TextView textView = new TextView(context);
            sw2.t(textView, 1, 20.0f);
            g19.y(textView, ord.A6, krdVar, null, 2131743254);
            addView(textView, tzg.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            dd5Var.m = true;
            dd5Var.a = true;
            dd5Var.d(ord.v0(null, ord.vk, false), ord.v0(null, ord.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = dd5Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(an.O(3.3f));
            return;
        }
        if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, tzg.e(-1, e38.T2, 55));
            qg4 qg4Var = new qg4(context, 1, 1, (byte) 0);
            qg4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = ord.vk;
            canvas.drawColor(gr2.f(0.5f, ord.u0(i, krdVar), ord.u0(ord.b5, krdVar)));
            qg4Var.setBackgroundBitmap(createBitmap);
            a25 a25Var = qg4Var.b;
            a25Var.z = i;
            a25Var.A = ord.uk;
            a25Var.b();
            addView(qg4Var, tzg.e(e38.p2, e38.p2, 1));
            qg4Var.m(100L);
            TextView k = de9.k(context, 1, 20.0f);
            k.setTypeface(an.o());
            g19.y(k, ord.A6, krdVar, null, 2131743701);
            k.setGravity(17);
            addView(k, tzg.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            g19.y(textView2, ord.t6, krdVar, null, 2131743697);
            textView2.setGravity(17);
            addView(textView2, tzg.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = an.Q;
            this.a.getHitRect(rect);
            RectF rectF = an.P;
            rectF.set(rect);
            rectF.inset(-an.M(5.0f), -an.M(5.0f));
            dd5 dd5Var = this.b;
            dd5Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(an.P, f2, ((51.42857f + f) - 5.0f) - f2, false, dd5Var.c);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
