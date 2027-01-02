// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    public ae(int i, a82 a82Var, ave aveVar) {
        this.k = new RectF();
        this.l = new Paint(1);
        this.a = i;
        this.c = a82Var;
        this.d = aveVar;
        n39 n39Var = new n39(R.raw.cake, pm.M(66.0f), pm.M(66.0f), true, null);
        this.e = n39Var;
        n39Var.D(false);
        this.m = new u51(a82Var);
    }

    @Override // q8
    public final void b(Canvas canvas) {
        RectF rectF = (RectF) this.k;
        int M = pm.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        n39 n39Var = (n39) this.e;
        n39Var.setBounds(i, pm.M(9.0f), i + M, pm.M(9.0f) + M);
        n39Var.draw(canvas);
        tre treVar = (tre) this.g;
        float f = width;
        treVar.c((f - treVar.j()) / 2.0f, pm.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (((tre) this.g).h() + pm.M(15.0f) + M + pm.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < ((tre[]) this.h).length; i3++) {
            i2 = (int) (Math.max(((tre[]) this.h)[i3].j(), ((tre[]) this.i)[i3].j()) + pm.M(9.0f) + pm.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < ((tre[]) this.h).length) {
            float max = Math.max(((tre[]) this.h)[i5].j(), ((tre[]) this.i)[i5].j()) + pm.M(9.0f) + pm.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            tre treVar2 = ((tre[]) this.h)[i5];
            treVar2.c(f3 - (treVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            tre treVar3 = ((tre[]) this.i)[i5];
            treVar3.c(f3 - (treVar3.j() / 2.0f), pm.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.b) {
            int M2 = pm.M(38.0f) + h;
            canvas.save();
            float j = ((tre) this.j).j() + pm.M(26.0f);
            float M3 = pm.M(30.0f);
            float f4 = M2;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M3);
            float a = ((u51) this.m).a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M3 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, (Paint) this.l);
            ((tre) this.j).c(rectF.left + pm.M(13.0f), rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        ((n39) this.e).N(null);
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
        u51 u51Var = (u51) this.m;
        boolean contains = ((RectF) this.k).contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (motionEvent.getAction() == 0) {
            u51Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (u51Var.i) {
                    sk.l(((a82) this.c).getContext(), md6.M0(2131751595, null), md6.M0(2131751594, null), (wfb) this.f, new tg9(this, (byte) 23), null, true, false, (ave) this.d).K();
                }
                u51Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                u51Var.c(false);
            }
        }
        return u51Var.i;
    }

    @Override // q8
    public final float getHeight() {
        return pm.M(140.0f) + ((int) ((tre) this.g).h()) + (this.b ? pm.M(40.0f) : 0);
    }

    @Override // q8
    public final float getWidth() {
        return pm.M(174.0f);
    }

    @Override // q8
    public final void h() {
        ((n39) this.e).N((a82) this.c);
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
