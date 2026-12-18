// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s24 extends p24 {
    public qj9 i;
    public qj9 j;
    public int k;
    public final hn l;
    public Timer m;
    public final xrb n;
    public final ArrayList o;
    public final /* synthetic */ t24 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s24(t24 t24Var) {
        super(t24Var);
        ArrayList arrayList;
        this.p = t24Var;
        this.i = new qj9(t24Var);
        this.j = new qj9(t24Var);
        this.l = new hn(t24Var);
        this.n = new xrb(t24Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = cm.M(44.0f);
        this.c = cm.M(36.0f);
        v24 v24Var = t24Var.f;
        int i = v24.B1;
        ArrayList arrayList2 = l47.d0(v24Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(vk9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new a43((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((vk9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // p24
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - cm.M(4.0f);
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
        xrb xrbVar = this.n;
        xrbVar.setBounds(i, i2, i3, i4);
        xrbVar.draw(canvas);
        float M2 = cm.M(30.0f);
        Rect rect = cm.Q;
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
            qj9 qj9Var = this.j;
            qj9Var.h = f9;
            qj9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            qj9 qj9Var2 = this.i;
            qj9Var2.h = e;
            qj9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // p24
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
            timer2.schedule(new r24(this, (byte) 0), 2000L, 2000L);
        }
    }
}
