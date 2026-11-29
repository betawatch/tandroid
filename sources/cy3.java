// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class cy3 extends zx3 {
    public f69 i;
    public f69 j;
    public int k;
    public final mn l;
    public Timer m;
    public final zcb n;
    public final ArrayList o;
    public final /* synthetic */ dy3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy3(dy3 dy3Var) {
        super(dy3Var);
        ArrayList arrayList;
        this.p = dy3Var;
        this.i = new f69(dy3Var);
        this.j = new f69(dy3Var);
        this.l = new mn(dy3Var);
        this.n = new zcb(dy3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = hm.L(44.0f);
        this.c = hm.L(36.0f);
        fy3 fy3Var = dy3Var.f;
        int i = fy3.C1;
        ArrayList arrayList2 = iu6.d0(fy3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(l79.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new k13((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((l79) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // zx3
    public final void a(Canvas canvas, float f, float f2) {
        float L = f2 - hm.L(4.0f);
        float f3 = (int) f;
        float f4 = (int) L;
        float f5 = this.b;
        float f6 = (int) (f + f5);
        float f7 = (int) (L + f5);
        RectF rectF = this.f;
        rectF.set(f3, f4, f6, f7);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        zcb zcbVar = this.n;
        zcbVar.setBounds(i, i2, i3, i4);
        zcbVar.draw(canvas);
        float L2 = hm.L(30.0f);
        Rect rect = hm.Q;
        float f8 = L2 / 2.0f;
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
            f69 f69Var = this.j;
            f69Var.h = f9;
            f69Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            f69 f69Var2 = this.i;
            f69Var2.h = e;
            f69Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // zx3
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
            timer2.schedule(new by3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
