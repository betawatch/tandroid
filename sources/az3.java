// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class az3 extends xy3 {
    public z89 i;
    public z89 j;
    public int k;
    public final um l;
    public Timer m;
    public final vfb n;
    public final ArrayList o;
    public final /* synthetic */ bz3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az3(bz3 bz3Var) {
        super(bz3Var);
        ArrayList arrayList;
        this.p = bz3Var;
        this.i = new z89(bz3Var);
        this.j = new z89(bz3Var);
        this.l = new um(bz3Var);
        this.n = new vfb(bz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = pl.M(44.0f);
        this.c = pl.M(36.0f);
        dz3 dz3Var = bz3Var.f;
        int i = dz3.y1;
        ArrayList arrayList2 = iw6.d0(dz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(ga9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new c23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((ga9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // xy3
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - pl.M(4.0f);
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
        vfb vfbVar = this.n;
        vfbVar.setBounds(i, i2, i3, i4);
        vfbVar.draw(canvas);
        float M2 = pl.M(30.0f);
        Rect rect = pl.Q;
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
            z89 z89Var = this.j;
            z89Var.h = f9;
            z89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            z89 z89Var2 = this.i;
            z89Var2.h = e;
            z89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // xy3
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
            timer2.schedule(new zy3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
