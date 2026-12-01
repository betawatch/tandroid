// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class gy3 extends dy3 {
    public g89 i;
    public g89 j;
    public int k;
    public final lm l;
    public Timer m;
    public final bfb n;
    public final ArrayList o;
    public final /* synthetic */ hy3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy3(hy3 hy3Var) {
        super(hy3Var);
        ArrayList arrayList;
        this.p = hy3Var;
        this.i = new g89(hy3Var);
        this.j = new g89(hy3Var);
        this.l = new lm(hy3Var);
        this.n = new bfb(hy3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = gl.M(44.0f);
        this.c = gl.M(36.0f);
        jy3 jy3Var = hy3Var.f;
        int i = jy3.y1;
        ArrayList arrayList2 = ov6.d0(jy3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(m99.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new i13((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((m99) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // dy3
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
        bfb bfbVar = this.n;
        bfbVar.setBounds(i, i2, i3, i4);
        bfbVar.draw(canvas);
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
            g89 g89Var = this.j;
            g89Var.h = f9;
            g89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            g89 g89Var2 = this.i;
            g89Var2.h = e;
            g89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // dy3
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
            timer2.schedule(new fy3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
