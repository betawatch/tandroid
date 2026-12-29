// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class t04 extends q04 {
    public wd9 i;
    public wd9 j;
    public int k;
    public final sn l;
    public Timer m;
    public final zjb n;
    public final ArrayList o;
    public final /* synthetic */ u04 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t04(u04 u04Var) {
        super(u04Var);
        ArrayList arrayList;
        this.p = u04Var;
        this.i = new wd9(u04Var);
        this.j = new wd9(u04Var);
        this.l = new sn(u04Var);
        this.n = new zjb(u04Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = nm.M(44.0f);
        this.c = nm.M(36.0f);
        w04 w04Var = u04Var.f;
        int i = w04.B1;
        ArrayList arrayList2 = zz6.e0(w04Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(af9.b((lsb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new b23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((af9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // q04
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - nm.M(4.0f);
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
        zjb zjbVar = this.n;
        zjbVar.setBounds(i, i2, i3, i4);
        zjbVar.draw(canvas);
        float M2 = nm.M(30.0f);
        Rect rect = nm.Q;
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
            wd9 wd9Var = this.j;
            wd9Var.h = f10;
            wd9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            wd9 wd9Var2 = this.i;
            wd9Var2.h = f9;
            wd9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // q04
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
            timer2.schedule(new s04(this, (byte) 0), 2000L, 2000L);
        }
    }
}
