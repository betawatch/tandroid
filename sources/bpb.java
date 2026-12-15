// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bpb implements q8 {
    public final int a;
    public final da2 b;
    public final cyb c;
    public final gb9 d;
    public TL_account.TL_birthday e;
    public xub f;
    public xub[] g;
    public xub[] h;
    public boolean i;
    public xub j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final e61 m;

    public bpb(int i, da2 da2Var, cyb cybVar) {
        this.a = i;
        this.b = da2Var;
        this.c = cybVar;
        gb9 gb9Var = new gb9(R.raw.cake, bm.M(66.0f), bm.M(66.0f), true, null);
        this.d = gb9Var;
        gb9Var.D(false);
        this.m = new e61(da2Var);
    }

    @Override // q8
    public final void b(Canvas canvas) {
        int M = bm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        int M2 = bm.M(9.0f) + M;
        gb9 gb9Var = this.d;
        gb9Var.setBounds(i, bm.M(9.0f), i + M, M2);
        gb9Var.draw(canvas);
        xub xubVar = this.f;
        float f = width;
        xubVar.c((f - xubVar.j()) / 2.0f, bm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + bm.M(15.0f) + M + bm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + bm.M(9.0f) + bm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + bm.M(9.0f) + bm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            xub xubVar2 = this.g[i5];
            xubVar2.c(f3 - (xubVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            xub xubVar3 = this.h[i5];
            xubVar3.c(f3 - (xubVar3.j() / 2.0f), bm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            int M3 = bm.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + bm.M(26.0f);
            float M4 = bm.M(30.0f);
            float f4 = M3;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, this.l);
            this.j.c(bm.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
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
        return bm.M(4.0f);
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        e61 e61Var = this.m;
        if (action == 0) {
            e61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (e61Var.i) {
                    dk.l(this.b.getContext(), ki6.M0(2131751631, null), ki6.M0(2131751630, null), this.e, new kp9(this, (byte) 21), null, true, false, this.c).O2();
                }
                e61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                e61Var.c(false);
            }
        }
        return e61Var.i;
    }

    @Override // q8
    public final float getHeight() {
        return bm.M(140.0f) + ((int) this.f.h()) + (this.i ? bm.M(40.0f) : 0);
    }

    @Override // q8
    public final float getWidth() {
        return bm.M(174.0f);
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
        return bm.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }
}
