// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class u34 extends r34 {
    public fk9 i;
    public fk9 j;
    public int k;
    public final go l;
    public Timer m;
    public final tsb n;
    public final ArrayList o;
    public final /* synthetic */ v34 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u34(v34 v34Var) {
        super(v34Var);
        ArrayList arrayList;
        this.p = v34Var;
        this.i = new fk9(v34Var);
        this.j = new fk9(v34Var);
        this.l = new go(v34Var);
        this.n = new tsb(v34Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = an.M(44.0f);
        this.c = an.M(36.0f);
        x34 x34Var = v34Var.f;
        int i = x34.B1;
        ArrayList arrayList2 = c57.e0(x34Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(kl9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new u43((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((kl9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // r34
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - an.M(4.0f);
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
        tsb tsbVar = this.n;
        tsbVar.setBounds(i, i2, i3, i4);
        tsbVar.draw(canvas);
        float M2 = an.M(30.0f);
        Rect rect = an.Q;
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
            fk9 fk9Var = this.j;
            fk9Var.h = f10;
            fk9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            fk9 fk9Var2 = this.i;
            fk9Var2.h = f9;
            fk9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // r34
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
            timer2.schedule(new t34(this, (byte) 0), 2000L, 2000L);
        }
    }
}
