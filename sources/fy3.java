// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class fy3 extends cy3 {
    public h89 i;
    public h89 j;
    public int k;
    public final lm l;
    public Timer m;
    public final cfb n;
    public final ArrayList o;
    public final /* synthetic */ gy3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy3(gy3 gy3Var) {
        super(gy3Var);
        ArrayList arrayList;
        this.p = gy3Var;
        this.i = new h89(gy3Var);
        this.j = new h89(gy3Var);
        this.l = new lm(gy3Var);
        this.n = new cfb(gy3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = gl.M(44.0f);
        this.c = gl.M(36.0f);
        iy3 iy3Var = gy3Var.f;
        int i = iy3.y1;
        ArrayList arrayList2 = nv6.d0(iy3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(o99.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new i13((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((o99) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // cy3
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - gl.M(4.0f);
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
        cfb cfbVar = this.n;
        cfbVar.setBounds(i, i2, i3, i4);
        cfbVar.draw(canvas);
        float M2 = gl.M(30.0f);
        Rect rect = gl.Q;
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
            h89 h89Var = this.j;
            h89Var.h = f9;
            h89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            h89 h89Var2 = this.i;
            h89Var2.h = e;
            h89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // cy3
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
            timer2.schedule(new ey3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
