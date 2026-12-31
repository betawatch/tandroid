// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ae implements q8 {
    public int a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Drawable e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public ae(int i, r82 r82Var, wue wueVar) {
        this.k = new RectF();
        this.l = new Paint(1);
        this.a = i;
        this.c = r82Var;
        this.d = wueVar;
        a79 a79Var = new a79(R.raw.cake, pm.M(66.0f), pm.M(66.0f), true, null);
        this.e = a79Var;
        a79Var.D(false);
        this.m = new a61(r82Var);
    }

    @Override // q8
    public final void b(Canvas canvas) {
        RectF rectF = (RectF) this.k;
        int M = pm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        a79 a79Var = (a79) this.e;
        a79Var.setBounds(i, pm.M(9.0f), i + M, pm.M(9.0f) + M);
        a79Var.draw(canvas);
        ore oreVar = (ore) this.g;
        float f = width;
        oreVar.c((f - oreVar.j()) / 2.0f, pm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (((ore) this.g).h() + pm.M(15.0f) + M + pm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < ((ore[]) this.h).length; i3++) {
            i2 = (int) (Math.max(((ore[]) this.h)[i3].j(), ((ore[]) this.i)[i3].j()) + pm.M(9.0f) + pm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < ((ore[]) this.h).length) {
            float max = Math.max(((ore[]) this.h)[i5].j(), ((ore[]) this.i)[i5].j()) + pm.M(9.0f) + pm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            ore oreVar2 = ((ore[]) this.h)[i5];
            oreVar2.c(f3 - (oreVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            ore oreVar3 = ((ore[]) this.i)[i5];
            oreVar3.c(f3 - (oreVar3.j() / 2.0f), pm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.b) {
            int M2 = pm.M(38.0f) + h;
            canvas.save();
            float j = ((ore) this.j).j() + pm.M(26.0f);
            float M3 = pm.M(30.0f);
            float f4 = M2;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M3);
            float a = ((a61) this.m).a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M3 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, (Paint) this.l);
            ((ore) this.j).c(rectF.left + pm.M(13.0f), rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        ((a79) this.e).N(null);
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // q8
    public final float f(int i) {
        return pm.M(4.0f);
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        a61 a61Var = (a61) this.m;
        boolean contains = ((RectF) this.k).contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (motionEvent.getAction() == 0) {
            a61Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (a61Var.i) {
                    sk.l(((r82) this.c).getContext(), rf6.M0(2131751595, null), rf6.M0(2131751594, null), (elb) this.f, new pk9(this, (byte) 23), null, true, false, (wue) this.d).u();
                }
                a61Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                a61Var.c(false);
            }
        }
        return a61Var.i;
    }

    @Override // q8
    public final float getHeight() {
        return pm.M(140.0f) + ((int) ((ore) this.g).h()) + (this.b ? pm.M(40.0f) : 0);
    }

    @Override // q8
    public final float getWidth() {
        return pm.M(174.0f);
    }

    @Override // q8
    public final void h() {
        ((a79) this.e).N((r82) this.c);
    }

    @Override // q8
    public final boolean i() {
        return true;
    }

    @Override // q8
    public final int j() {
        return pm.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }

    public ae(ContextThemeWrapper contextThemeWrapper) {
        this.a = -1;
        this.c = contextThemeWrapper;
        this.d = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
