// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class s04 extends p04 {
    public ec9 i;
    public ec9 j;
    public int k;
    public final sn l;
    public Timer m;
    public final eib n;
    public final ArrayList o;
    public final /* synthetic */ t04 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s04(t04 t04Var) {
        super(t04Var);
        ArrayList arrayList;
        this.p = t04Var;
        this.i = new ec9(t04Var);
        this.j = new ec9(t04Var);
        this.l = new sn(t04Var);
        this.n = new eib(t04Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = nm.M(44.0f);
        this.c = nm.M(36.0f);
        v04 v04Var = t04Var.f;
        int i = v04.B1;
        ArrayList arrayList2 = sy6.e0(v04Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(id9.b((dqb) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new a23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((id9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // p04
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
        eib eibVar = this.n;
        eibVar.setBounds(i, i2, i3, i4);
        eibVar.draw(canvas);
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
            ec9 ec9Var = this.j;
            ec9Var.h = f10;
            ec9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            ec9 ec9Var2 = this.i;
            ec9Var2.h = f9;
            ec9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // p04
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
            timer2.schedule(new r04(this, (byte) 0), 2000L, 2000L);
        }
    }
}
