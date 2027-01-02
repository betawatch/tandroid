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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c51 extends FrameLayout {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final Object c;
    public final Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(j94 j94Var, Context context) {
        super(context);
        this.e = j94Var;
        k45 k45Var = new k45();
        this.d = k45Var;
        boolean z = j94Var.f;
        ave aveVar = j94Var.a;
        if (!z) {
            this.b = pm.M(150.0f);
            vf0 vf0Var = new vf0(context);
            this.c = vf0Var;
            vf0Var.setRoundRadius((int) (pm.M(65.0f) / 2.0f));
            addView(vf0Var, f2i.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            w8d f = yhf.h(yhf.w0).f();
            md0 md0Var = new md0((ave) null);
            md0Var.p(f);
            vf0Var.getImageReceiver().S(f, md0Var, null);
            TextView textView = new TextView(context);
            sr2.s(textView, 1, 20.0f);
            qm8.y(textView, eve.A6, aveVar, null, 2131743156);
            addView(textView, f2i.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            k45Var.m = true;
            k45Var.a = true;
            k45Var.d(eve.v0(null, eve.vk, false), eve.v0(null, eve.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = k45Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(pm.O(3.3f));
            return;
        }
        if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, f2i.e(-1, jq7.T2, 55));
            g94 g94Var = new g94(context, 1, 1, (byte) 0);
            g94Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = eve.vk;
            canvas.drawColor(im2.f(0.5f, eve.u0(i, aveVar), eve.u0(eve.b5, aveVar)));
            g94Var.setBackgroundBitmap(createBitmap);
            rt4 rt4Var = g94Var.b;
            rt4Var.z = i;
            rt4Var.A = eve.uk;
            rt4Var.b();
            addView(g94Var, f2i.e(jq7.p2, jq7.p2, 1));
            g94Var.m(100L);
            TextView k = s98.k(context, 1, 20.0f);
            k.setTypeface(pm.o());
            qm8.y(k, eve.A6, aveVar, null, 2131743603);
            k.setGravity(17);
            addView(k, f2i.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            qm8.y(textView2, eve.t6, aveVar, null, 2131743599);
            textView2.setGravity(17);
            addView(textView2, f2i.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                k45 k45Var = (k45) this.d;
                if (!((j94) this.e).f) {
                    vf0 vf0Var = (vf0) this.c;
                    Rect rect = pm.Q;
                    vf0Var.getHitRect(rect);
                    RectF rectF = pm.P;
                    rectF.set(rect);
                    rectF.inset(-pm.M(5.0f), -pm.M(5.0f));
                    k45Var.c(rectF);
                    for (int i = 0; i < 7; i++) {
                        float f = (i * 51.42857f) - 90.0f;
                        float f2 = f + 5.0f;
                        canvas.drawArc(pm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, k45Var.c);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 0:
                float width = getWidth() / 2.0f;
                un unVar = (un) this.d;
                g51 g51Var = (g51) this.e;
                float f = unVar.f(false, g51Var.n.getWidth());
                Rect rect = (Rect) this.c;
                float f2 = f / 2.0f;
                rect.set((int) (width - (g51Var.n.getScaleX() * f2)), (int) (((1.0f - g51Var.n.getScaleY()) * g51Var.n.getHeight()) + g51Var.n.getY()), (int) ((g51Var.n.getScaleX() * f2) + width), (int) (g51Var.n.getY() + g51Var.n.getHeight()));
                g51Var.r.setBounds(rect);
                g51Var.r.draw(canvas);
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                g51 g51Var = (g51) this.e;
                g51Var.n.measure(i, i2);
                invalidate();
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.b, pm.M(36.0f) + g51Var.n.getMeasuredHeight()), TLObject.FLAG_30));
                if (this.b < 0) {
                    this.b = getMeasuredHeight();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                if (i3 > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
                }
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(g51 g51Var, Context context) {
        super(context);
        this.e = g51Var;
        this.b = -1;
        this.c = new Rect();
        this.d = new un(220L, this, q33.h);
    }
}
