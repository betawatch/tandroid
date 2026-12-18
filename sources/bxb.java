// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bxb implements q8 {
    public final int a;
    public final gb2 b;
    public final f6c c;
    public final bi9 d;
    public TL_account.TL_birthday e;
    public y2c f;
    public y2c[] g;
    public y2c[] h;
    public boolean i;
    public y2c j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final v61 m;

    public bxb(int i, gb2 gb2Var, f6c f6cVar) {
        this.a = i;
        this.b = gb2Var;
        this.c = f6cVar;
        bi9 bi9Var = new bi9(R.raw.cake, cm.M(66.0f), cm.M(66.0f), true, null);
        this.d = bi9Var;
        bi9Var.D(false);
        this.m = new v61(gb2Var);
    }

    @Override // q8
    public final void b(Canvas canvas) {
        int M = cm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        int M2 = cm.M(9.0f) + M;
        bi9 bi9Var = this.d;
        bi9Var.setBounds(i, cm.M(9.0f), i + M, M2);
        bi9Var.draw(canvas);
        y2c y2cVar = this.f;
        float f = width;
        y2cVar.c((f - y2cVar.j()) / 2.0f, cm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + cm.M(15.0f) + M + cm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + cm.M(9.0f) + cm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + cm.M(9.0f) + cm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            y2c y2cVar2 = this.g[i5];
            y2cVar2.c(f3 - (y2cVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            y2c y2cVar3 = this.h[i5];
            y2cVar3.c(f3 - (y2cVar3.j() / 2.0f), cm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            int M3 = cm.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + cm.M(26.0f);
            float M4 = cm.M(30.0f);
            float f4 = M3;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, this.l);
            this.j.c(cm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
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
        return cm.M(4.0f);
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        v61 v61Var = this.m;
        if (action == 0) {
            v61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (v61Var.i) {
                    ek.l(this.b.getContext(), on6.M0(2131751631, null), on6.M0(2131751630, null), this.e, new nx9(this, (byte) 20), null, true, false, this.c).m1();
                }
                v61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                v61Var.c(false);
            }
        }
        return v61Var.i;
    }

    @Override // q8
    public final float getHeight() {
        return cm.M(140.0f) + ((int) this.f.h()) + (this.i ? cm.M(40.0f) : 0);
    }

    @Override // q8
    public final float getWidth() {
        return cm.M(174.0f);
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
        return cm.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), paint);
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }
}
