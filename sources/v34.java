// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class v34 extends s34 {
    public el9 i;
    public el9 j;
    public int k;
    public final go l;
    public Timer m;
    public final stb n;
    public final ArrayList o;
    public final /* synthetic */ w34 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v34(w34 w34Var) {
        super(w34Var);
        ArrayList arrayList;
        this.p = w34Var;
        this.i = new el9(w34Var);
        this.j = new el9(w34Var);
        this.l = new go(w34Var);
        this.n = new stb(w34Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = an.M(44.0f);
        this.c = an.M(36.0f);
        y34 y34Var = w34Var.f;
        int i = y34.B1;
        ArrayList arrayList2 = q57.e0(y34Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(jm9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new v43((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((jm9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // s34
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
        stb stbVar = this.n;
        stbVar.setBounds(i, i2, i3, i4);
        stbVar.draw(canvas);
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
            el9 el9Var = this.j;
            el9Var.h = f10;
            el9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            el9 el9Var2 = this.i;
            el9Var2.h = f9;
            el9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // s34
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
            timer2.schedule(new u34(this, (byte) 0), 2000L, 2000L);
        }
    }
}
