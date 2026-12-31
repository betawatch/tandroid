// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cz3 extends zy3 {
    public l89 i;
    public l89 j;
    public int k;
    public final un l;
    public Timer m;
    public final vcb n;
    public final ArrayList o;
    public final /* synthetic */ dz3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz3(dz3 dz3Var) {
        super(dz3Var);
        ArrayList arrayList;
        this.p = dz3Var;
        this.i = new l89(dz3Var);
        this.j = new l89(dz3Var);
        this.l = new un(dz3Var);
        this.n = new vcb(dz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = pm.M(44.0f);
        this.c = pm.M(36.0f);
        fz3 fz3Var = dz3Var.f;
        int i = fz3.B1;
        ArrayList arrayList2 = cw6.e0(fz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(p99.b((blb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new m03((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((p99) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // zy3
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - pm.M(4.0f);
        float f3 = (int) f;
        float f4 = (int) M;
        float f5 = this.b;
        float f6 = (int) (f + f5);
        float f7 = (int) (M + f5);
        RectF rectF = this.f;
        rectF.set(f3, f4, f6, f7);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        vcb vcbVar = this.n;
        vcbVar.setBounds(i, i2, i3, i4);
        vcbVar.draw(canvas);
        float M2 = pm.M(30.0f);
        Rect rect = pm.Q;
        float f8 = M2 / 2.0f;
        rect.set((int) (rectF.centerX() - f8), (int) (rectF.centerY() - f8), (int) (rectF.centerX() + f8), (int) (rectF.centerY() + f8));
        float f9 = this.l.f(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (f9 == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f10 = 1.0f - f9;
            canvas.scale(f10, f10, rectF.centerX(), rectF.top);
            l89 l89Var = this.j;
            l89Var.h = f10;
            l89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            l89 l89Var2 = this.i;
            l89Var2.h = f9;
            l89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // zy3
    public final void b(boolean z) {
        this.i.b(z);
        this.j.b(z);
        Timer timer = this.m;
        if (timer != null) {
            timer.cancel();
            this.m = null;
        }
        if (z) {
            Timer timer2 = new Timer();
            this.m = timer2;
            timer2.schedule(new bz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
