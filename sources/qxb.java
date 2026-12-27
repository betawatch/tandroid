// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qxb implements q8 {
    public final int a;
    public final yb2 b;
    public final bqd c;
    public final qi9 d;
    public TL_account.TL_birthday e;
    public vmd f;
    public vmd[] g;
    public vmd[] h;
    public boolean i;
    public vmd j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final o71 m;

    public qxb(int i, yb2 yb2Var, bqd bqdVar) {
        this.a = i;
        this.b = yb2Var;
        this.c = bqdVar;
        qi9 qi9Var = new qi9(R.raw.cake, an.M(66.0f), an.M(66.0f), true, null);
        this.d = qi9Var;
        qi9Var.D(false);
        this.m = new o71(yb2Var);
    }

    @Override // q8
    public final void b(Canvas canvas) {
        int M = an.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        int M2 = an.M(9.0f) + M;
        qi9 qi9Var = this.d;
        qi9Var.setBounds(i, an.M(9.0f), i + M, M2);
        qi9Var.draw(canvas);
        vmd vmdVar = this.f;
        float f = width;
        vmdVar.c((f - vmdVar.j()) / 2.0f, an.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + an.M(15.0f) + M + an.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + an.M(9.0f) + an.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + an.M(9.0f) + an.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            vmd vmdVar2 = this.g[i5];
            vmdVar2.c(f3 - (vmdVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            vmd vmdVar3 = this.h[i5];
            vmdVar3.c(f3 - (vmdVar3.j() / 2.0f), an.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            int M3 = an.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + an.M(26.0f);
            float M4 = an.M(30.0f);
            float f4 = M3;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, this.l);
            this.j.c(an.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        this.d.N(null);
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // q8
    public final float f(int i) {
        return an.M(4.0f);
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        o71 o71Var = this.m;
        if (action == 0) {
            o71Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (o71Var.i) {
                    dl.l(this.b.getContext(), oo6.M0(2131751595, null), oo6.M0(2131751594, null), this.e, new sw9(this, (byte) 23), null, true, false, this.c).b1();
                }
                o71Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                o71Var.c(false);
            }
        }
        return o71Var.i;
    }

    @Override // q8
    public final float getHeight() {
        return an.M(140.0f) + ((int) this.f.h()) + (this.i ? an.M(40.0f) : 0);
    }

    @Override // q8
    public final float getWidth() {
        return an.M(174.0f);
    }

    @Override // q8
    public final void h() {
        this.d.N(this.b);
    }

    @Override // q8
    public final boolean i() {
        return true;
    }

    @Override // q8
    public final int j() {
        return an.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }
}
