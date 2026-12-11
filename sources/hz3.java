// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hz3 extends ez3 {
    public nb9 i;
    public nb9 j;
    public int k;
    public final fn l;
    public Timer m;
    public final hib n;
    public final ArrayList o;
    public final /* synthetic */ iz3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz3(iz3 iz3Var) {
        super(iz3Var);
        ArrayList arrayList;
        this.p = iz3Var;
        this.i = new nb9(iz3Var);
        this.j = new nb9(iz3Var);
        this.l = new fn(iz3Var);
        this.n = new hib(iz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = am.M(44.0f);
        this.c = am.M(36.0f);
        kz3 kz3Var = iz3Var.f;
        int i = kz3.y1;
        ArrayList arrayList2 = rx6.d0(kz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(sc9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new j23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((sc9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // ez3
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - am.M(4.0f);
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
        hib hibVar = this.n;
        hibVar.setBounds(i, i2, i3, i4);
        hibVar.draw(canvas);
        float M2 = am.M(30.0f);
        Rect rect = am.Q;
        float f8 = M2 / 2.0f;
        rect.set((int) (rectF.centerX() - f8), (int) (rectF.centerY() - f8), (int) (rectF.centerX() + f8), (int) (rectF.centerY() + f8));
        float e = this.l.e(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (e == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f9 = 1.0f - e;
            canvas.scale(f9, f9, rectF.centerX(), rectF.top);
            nb9 nb9Var = this.j;
            nb9Var.h = f9;
            nb9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            nb9 nb9Var2 = this.i;
            nb9Var2.h = e;
            nb9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // ez3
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
            timer2.schedule(new gz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
