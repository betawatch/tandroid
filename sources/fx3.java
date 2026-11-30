// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class fx3 extends cx3 {
    public x59 i;
    public x59 j;
    public int k;
    public final lm l;
    public Timer m;
    public final rcb n;
    public final ArrayList o;
    public final /* synthetic */ gx3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx3(gx3 gx3Var) {
        super(gx3Var);
        ArrayList arrayList;
        this.p = gx3Var;
        this.i = new x59(gx3Var);
        this.j = new x59(gx3Var);
        this.l = new lm(gx3Var);
        this.n = new rcb(gx3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = gl.M(44.0f);
        this.c = gl.M(36.0f);
        ix3 ix3Var = gx3Var.f;
        int i = ix3.C1;
        ArrayList arrayList2 = ot6.d0(ix3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(e79.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new o03((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((e79) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // cx3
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
        rcb rcbVar = this.n;
        rcbVar.setBounds(i, i2, i3, i4);
        rcbVar.draw(canvas);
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
            x59 x59Var = this.j;
            x59Var.h = f9;
            x59Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            x59 x59Var2 = this.i;
            x59Var2.h = e;
            x59Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // cx3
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
            timer2.schedule(new ex3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
