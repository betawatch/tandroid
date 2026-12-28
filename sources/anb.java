// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class anb implements o8 {
    public final int a;
    public final x92 b;
    public final wie c;
    public final pa9 d;
    public gqb e;
    public qfe f;
    public qfe[] g;
    public qfe[] h;
    public boolean i;
    public qfe j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final l61 m;

    public anb(int i, x92 x92Var, wie wieVar) {
        this.a = i;
        this.b = x92Var;
        this.c = wieVar;
        pa9 pa9Var = new pa9(R.raw.cake, nm.M(66.0f), nm.M(66.0f), true, null);
        this.d = pa9Var;
        pa9Var.D(false);
        this.m = new l61(x92Var);
    }

    @Override // o8
    public final void b(Canvas canvas) {
        int M = nm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        int M2 = nm.M(9.0f) + M;
        pa9 pa9Var = this.d;
        pa9Var.setBounds(i, nm.M(9.0f), i + M, M2);
        pa9Var.draw(canvas);
        qfe qfeVar = this.f;
        float f = width;
        qfeVar.c((f - qfeVar.j()) / 2.0f, nm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + nm.M(15.0f) + M + nm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + nm.M(9.0f) + nm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + nm.M(9.0f) + nm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            qfe qfeVar2 = this.g[i5];
            qfeVar2.c(f3 - (qfeVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            qfe qfeVar3 = this.h[i5];
            qfeVar3.c(f3 - (qfeVar3.j() / 2.0f), nm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            int M3 = nm.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + nm.M(26.0f);
            float M4 = nm.M(30.0f);
            float f4 = M3;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, this.l);
            this.j.c(nm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override // o8
    public final void c() {
        this.d.N(null);
    }

    @Override // o8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // o8
    public final float f(int i) {
        return nm.M(4.0f);
    }

    @Override // o8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        l61 l61Var = this.m;
        if (action == 0) {
            l61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (l61Var.i) {
                    qk.l(this.b.getContext(), ki6.M0(2131751595, null), ki6.M0(2131751594, null), this.e, new mo9(this, (byte) 23), null, true, false, this.c).P();
                }
                l61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                l61Var.c(false);
            }
        }
        return l61Var.i;
    }

    @Override // o8
    public final float getHeight() {
        return nm.M(140.0f) + ((int) this.f.h()) + (this.i ? nm.M(40.0f) : 0);
    }

    @Override // o8
    public final float getWidth() {
        return nm.M(174.0f);
    }

    @Override // o8
    public final void h() {
        this.d.N(this.b);
    }

    @Override // o8
    public final boolean i() {
        return true;
    }

    @Override // o8
    public final int j() {
        return nm.M(8.0f);
    }

    @Override // o8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
    }

    @Override // o8
    public final void e(Canvas canvas) {
    }
}
