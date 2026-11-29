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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d1c {
    public final int a;
    public final View b;
    public final wqb c;
    public final boolean d;
    public qnb e;
    public final ImageReceiver g;
    public wm h;
    public tp4 i;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public final Paint o;
    private final Path p;
    public final RectF q;
    public final v51 r;
    public Runnable s;
    public long t;
    public final rc0 f = new rc0((wqb) null);
    private final Path j = new Path();

    public d1c(int i, View view, wqb wqbVar, boolean z) {
        Paint paint = new Paint(1);
        this.o = paint;
        Path path = new Path();
        this.p = path;
        this.q = new RectF();
        this.a = i;
        this.b = view;
        this.c = wqbVar;
        this.d = z;
        this.r = new v51(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-hm.L(1.75f), -hm.L(4.0f));
        path.lineTo(hm.L(1.75f), 0.0f);
        path.lineTo(-hm.L(1.75f), hm.L(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        wm wmVar = this.h;
        if (wmVar != null) {
            wmVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        wm wmVar = this.h;
        if (wmVar != null) {
            wmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        qnb qnbVar = this.e;
        if (qnbVar != null) {
            qnbVar.p = i - hm.L(144.66f);
            float j = this.e.j() + hm.L(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i2 = this.l;
            int i3 = (int) j;
            boolean z2 = this.d;
            if (i2 == i3 && this.k == i && this.n == z && this.m == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.j.rewind();
                RectF rectF = hm.P;
                rectF.set(f8, hm.L(4.5f), f8 + j, hm.L(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float L = f9 - hm.L(1.833f);
                    while (L > 0.0f) {
                        RectF rectF2 = hm.P;
                        rectF2.set(L - hm.L(3.66f), hm.L(15.5f), L, hm.L(17.5f));
                        this.j.addRoundRect(rectF2, hm.L(1.0f), hm.L(1.0f), Path.Direction.CW);
                        L -= hm.L(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int L2 = hm.L(f10);
                    while (true) {
                        f9 += L2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = hm.P;
                        rectF3.set(f9, hm.L(15.5f), hm.L(3.66f) + f9, hm.L(17.5f));
                        this.j.addRoundRect(rectF3, hm.L(1.0f), hm.L(1.0f), Path.Direction.CW);
                        L2 = hm.L(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.l = i3;
                this.k = i;
                this.m = z2;
                this.n = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            wqb wqbVar = this.c;
            Paint U0 = brb.U0("paintChatActionBackground", wqbVar);
            int alpha = U0.getAlpha();
            U0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, U0);
            U0.setAlpha(alpha);
            if (wqbVar != null ? wqbVar.g() : brb.b1()) {
                Paint U02 = brb.U0("paintChatActionBackgroundDarken", wqbVar);
                int alpha2 = U02.getAlpha();
                U02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, U02);
                U02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - hm.L(4.0f), f2 - hm.L(4.0f), hm.L(4.0f) + f14, hm.L(32.0f) + f2);
            if (z) {
                wm wmVar = this.h;
                if (wmVar != null) {
                    wmVar.setBounds((int) (hm.L(2.66f) + f13), (int) (hm.L(6.5f) + f2), (int) (hm.L(22.66f) + f13), (int) (hm.L(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    tp4 tp4Var = this.i;
                    if (tp4Var != null) {
                        tp4Var.a(brb.v0(brb.v8, wqbVar));
                    }
                    float L3 = hm.L(20.0f);
                    float L4 = hm.L(20.0f);
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(hm.L(2.66f) + f13, hm.L(6.5f) + f2, L3, L4);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                int v0 = brb.v0(brb.g1(wqbVar) ? brb.za : brb.Zc, wqbVar);
                this.e.c(f13 + hm.L(27.66f), hm.L(16.5f) + f2, f4, v0, canvas);
                canvas.save();
                canvas.translate(f14 - hm.L(11.25f), hm.L(16.5f) + f2);
                int p1 = brb.p1(0.75f * f4, v0);
                Paint paint = this.o;
                paint.setColor(p1);
                paint.setStrokeWidth(hm.L(1.66f));
                canvas.drawPath(this.p, paint);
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
        if (this.e != null) {
            if (this.q.contains(motionEvent.getX(), motionEvent.getY() - (z ? this.b.getPaddingTop() : 0))) {
                z2 = true;
                action = motionEvent.getAction();
                v51 v51Var = this.r;
                if (action != 0) {
                    v51Var.c(z2);
                } else if (motionEvent.getAction() == 2) {
                    if (v51Var.i && !z2) {
                        v51Var.c(false);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (v51Var.i && (runnable = this.s) != null) {
                        runnable.run();
                    }
                    v51Var.c(false);
                } else if (motionEvent.getAction() == 3) {
                    v51Var.c(false);
                }
                return v51Var.i;
            }
        }
        z2 = false;
        action = motionEvent.getAction();
        v51 v51Var2 = this.r;
        if (action != 0) {
        }
        return v51Var2.i;
    }

    public final boolean e(s67 s67Var) {
        wm wmVar = this.h;
        View view = this.b;
        qnb qnbVar = null;
        if (wmVar != null) {
            wmVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (s67Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = de2.p0(ye7.t1(i).N0(Long.valueOf(-s67.B0(s67Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(hm.L(10.0f));
                long u1 = s67.u1(s67Var.k);
                TLObject c2 = ye7.t1(i).c2(u1);
                this.t = u1;
                if (c2 == null) {
                    this.e = null;
                    return false;
                }
                rc0 rc0Var = this.f;
                rc0Var.k(c2);
                imageReceiver.U(c2, rc0Var, null);
                qnbVar = new qnb(fh3.l(c2), 14.0f, hm.o());
                this.e = qnbVar;
            } else {
                imageReceiver.q0(0);
                long Y1 = s67Var.Y1();
                this.t = Y1;
                TLRPC.TL_forumTopic f = ye7.t1(i).h4.f(-s67.B0(s67Var.k), Y1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Y1 == 1) {
                    tp4 d = up4.d(view.getContext(), 0.75f, brb.v0(brb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new wm(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(up4.f(f));
                }
                qnbVar = new qnb(f.title, 14.0f, hm.o());
                this.e = qnbVar;
            }
        }
        return qnbVar != null;
    }
}
