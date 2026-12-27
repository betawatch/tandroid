// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f2e {
    public final int a;
    public final View b;
    public final krd c;
    public final gra d;
    public final boolean e;
    public eod f;
    public final ImageReceiver h;
    public pn i;
    public ix4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final p71 s;
    public Runnable t;
    public long u;
    public final je0 g = new je0((krd) null);
    private final Path k = new Path();

    public f2e(int i, View view, krd krdVar, gra graVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = krdVar;
        this.d = graVar;
        this.e = z;
        this.s = new p71(view);
        this.h = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-an.M(1.75f), -an.M(4.0f));
        path.lineTo(an.M(1.75f), 0.0f);
        path.lineTo(-an.M(1.75f), an.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.h.H();
        pn pnVar = this.i;
        if (pnVar != null) {
            pnVar.b(this.b);
        }
    }

    public final void b() {
        this.h.J();
        pn pnVar = this.i;
        if (pnVar != null) {
            pnVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        eod eodVar = this.f;
        if (eodVar != null) {
            eodVar.p = i - an.M(144.66f);
            float j = this.f.j() + an.M(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i2 = this.m;
            int i3 = (int) j;
            boolean z2 = this.e;
            if (i2 == i3 && this.l == i && this.o == z && this.n == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.k.rewind();
                RectF rectF = an.P;
                rectF.set(f8, an.M(4.5f), f8 + j, an.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.k.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - an.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = an.P;
                        rectF2.set(M - an.M(3.66f), an.M(15.5f), M, an.M(17.5f));
                        this.k.addRoundRect(rectF2, an.M(1.0f), an.M(1.0f), Path.Direction.CW);
                        M -= an.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = an.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = an.P;
                        rectF3.set(f9, an.M(15.5f), an.M(3.66f) + f9, an.M(17.5f));
                        this.k.addRoundRect(rectF3, an.M(1.0f), an.M(1.0f), Path.Direction.CW);
                        M2 = an.M(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.m = i3;
                this.l = i;
                this.n = z2;
                this.o = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            canvas.drawPath(this.k, this.d.b(f4 * f3, 1));
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.r.set(f13 - an.M(4.0f), f2 - an.M(4.0f), an.M(4.0f) + f14, an.M(32.0f) + f2);
            if (z) {
                pn pnVar = this.i;
                krd krdVar = this.c;
                if (pnVar != null) {
                    pnVar.setBounds((int) (an.M(2.66f) + f13), (int) (an.M(6.5f) + f2), (int) (an.M(22.66f) + f13), (int) (an.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    ix4 ix4Var = this.j;
                    if (ix4Var != null) {
                        ix4Var.a(ord.u0(ord.p8, krdVar));
                    }
                    float M3 = an.M(20.0f);
                    float M4 = an.M(20.0f);
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.h0(an.M(2.66f) + f13, an.M(6.5f) + f2, M3, M4);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas);
                }
                int u0 = ord.u0(ord.h1(krdVar) ? ord.ta : ord.Tc, krdVar);
                this.f.c(f13 + an.M(27.66f), an.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - an.M(11.25f), an.M(16.5f) + f2);
                int q1 = ord.q1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(q1);
                paint.setStrokeWidth(an.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(MotionEvent motionEvent, boolean z) {
        boolean z2;
        int action;
        Runnable runnable;
        if (this.f != null) {
            if (this.r.contains(motionEvent.getX(), motionEvent.getY() - (z ? this.b.getPaddingTop() : 0))) {
                z2 = true;
                action = motionEvent.getAction();
                p71 p71Var = this.s;
                if (action != 0) {
                    p71Var.c(z2);
                } else if (motionEvent.getAction() == 2) {
                    if (p71Var.i && !z2) {
                        p71Var.c(false);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (p71Var.i && (runnable = this.t) != null) {
                        runnable.run();
                    }
                    p71Var.c(false);
                } else if (motionEvent.getAction() == 3) {
                    p71Var.c(false);
                }
                return p71Var.i;
            }
        }
        z2 = false;
        action = motionEvent.getAction();
        p71 p71Var2 = this.s;
        if (action != 0) {
        }
        return p71Var2.i;
    }

    public final boolean e(vh7 vh7Var) {
        pn pnVar = this.i;
        View view = this.b;
        eod eodVar = null;
        if (pnVar != null) {
            pnVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (vh7Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = yg2.p0(kq7.w1(i).O0(Long.valueOf(-vh7.E0(vh7Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.p0(an.M(10.0f));
                long y1 = vh7.y1(vh7Var.k);
                TLObject f2 = kq7.w1(i).f2(y1);
                this.u = y1;
                if (f2 == null) {
                    this.f = null;
                    return false;
                }
                je0 je0Var = this.g;
                je0Var.k(f2);
                imageReceiver.T(f2, je0Var, null);
                eodVar = new eod(dm3.l(f2), 14.0f, an.o());
                this.f = eodVar;
            } else {
                imageReceiver.p0(0);
                long f22 = vh7Var.f2();
                this.u = f22;
                TLRPC.TL_forumTopic g = kq7.w1(i).m4.g(-vh7.E0(vh7Var.k), f22);
                if (g == null) {
                    this.f = null;
                    return false;
                }
                if (f22 == 1) {
                    ix4 c = jx4.c(view.getContext(), 0.75f, ord.u0(ord.p8, this.c), false);
                    this.j = c;
                    imageReceiver.f0(c);
                } else if (g.icon_emoji_id != 0) {
                    this.i = new pn(0, i, g.icon_emoji_id);
                    imageReceiver.J();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.f0(jx4.e(g));
                }
                eodVar = new eod(g.title, 14.0f, an.o());
                this.f = eodVar;
            }
        }
        return eodVar != null;
    }
}
