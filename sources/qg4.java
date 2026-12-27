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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qg4 extends FrameLayout {
    public final vg0 a;
    public final cd5 b;
    public final int c;
    public final /* synthetic */ tg4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg4(tg4 tg4Var, Context context) {
        super(context);
        this.d = tg4Var;
        cd5 cd5Var = new cd5();
        this.b = cd5Var;
        boolean z = tg4Var.f;
        bqd bqdVar = tg4Var.a;
        if (!z) {
            this.c = an.M(150.0f);
            vg0 vg0Var = new vg0(context);
            this.a = vg0Var;
            vg0Var.setRoundRadius((int) (an.M(65.0f) / 2.0f));
            addView(vg0Var, hyg.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = aee.h(aee.w0).f();
            je0 je0Var = new je0((bqd) null);
            je0Var.q(f);
            vg0Var.getImageReceiver().T(f, je0Var, null);
            TextView textView = new TextView(context);
            rw2.t(textView, 1, 20.0f);
            g09.y(textView, fqd.A6, bqdVar, null, 2131743254);
            addView(textView, hyg.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            cd5Var.m = true;
            cd5Var.a = true;
            cd5Var.d(fqd.v0(null, fqd.vk, false), fqd.v0(null, fqd.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = cd5Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(an.O(3.3f));
            return;
        }
        if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, hyg.e(-1, q28.T2, 55));
            pg4 pg4Var = new pg4(context, 1, 1, (byte) 0);
            pg4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = fqd.vk;
            canvas.drawColor(fr2.f(0.5f, fqd.u0(i, bqdVar), fqd.u0(fqd.b5, bqdVar)));
            pg4Var.setBackgroundBitmap(createBitmap);
            z15 z15Var = pg4Var.b;
            z15Var.z = i;
            z15Var.A = fqd.uk;
            z15Var.b();
            addView(pg4Var, hyg.e(q28.p2, q28.p2, 1));
            pg4Var.m(100L);
            TextView k = dd9.k(context, 1, 20.0f);
            k.setTypeface(an.o());
            g09.y(k, fqd.A6, bqdVar, null, 2131743701);
            k.setGravity(17);
            addView(k, hyg.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            g09.y(textView2, fqd.t6, bqdVar, null, 2131743697);
            textView2.setGravity(17);
            addView(textView2, hyg.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            cd5 cd5Var = this.b;
            cd5Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(an.P, f2, ((51.42857f + f) - 5.0f) - f2, false, cd5Var.c);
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
