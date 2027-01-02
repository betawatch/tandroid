// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class px3 extends mx3 {
    public x49 i;
    public x49 j;
    public int k;
    public final un l;
    public Timer m;
    public final l7b n;
    public final ArrayList o;
    public final /* synthetic */ qx3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px3(qx3 qx3Var) {
        super(qx3Var);
        ArrayList arrayList;
        this.p = qx3Var;
        this.i = new x49(qx3Var);
        this.j = new x49(qx3Var);
        this.l = new un(qx3Var);
        this.n = new l7b(qx3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = pm.M(44.0f);
        this.c = pm.M(36.0f);
        sx3 sx3Var = qx3Var.f;
        int i = sx3.B1;
        ArrayList arrayList2 = ut6.e0(sx3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(a69.b((tfb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new mz2((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((a69) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // mx3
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
        l7b l7bVar = this.n;
        l7bVar.setBounds(i, i2, i3, i4);
        l7bVar.draw(canvas);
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
            x49 x49Var = this.j;
            x49Var.h = f10;
            x49Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            x49 x49Var2 = this.i;
            x49Var2.h = f9;
            x49Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // mx3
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
            timer2.schedule(new ox3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
