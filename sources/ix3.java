// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ix3 extends fx3 {
    public d79 i;
    public d79 j;
    public int k;
    public final mm l;
    public Timer m;
    public final xdb n;
    public final ArrayList o;
    public final /* synthetic */ jx3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix3(jx3 jx3Var) {
        super(jx3Var);
        ArrayList arrayList;
        this.p = jx3Var;
        this.i = new d79(jx3Var);
        this.j = new d79(jx3Var);
        this.l = new mm(jx3Var);
        this.n = new xdb(jx3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = hl.M(44.0f);
        this.c = hl.M(36.0f);
        lx3 lx3Var = jx3Var.f;
        int i = lx3.C1;
        ArrayList arrayList2 = qu6.d0(lx3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(k89.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new p03((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((k89) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // fx3
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - hl.M(4.0f);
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
        xdb xdbVar = this.n;
        xdbVar.setBounds(i, i2, i3, i4);
        xdbVar.draw(canvas);
        float M2 = hl.M(30.0f);
        Rect rect = hl.Q;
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
            d79 d79Var = this.j;
            d79Var.h = f9;
            d79Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            d79 d79Var2 = this.i;
            d79Var2.h = e;
            d79Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // fx3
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
            timer2.schedule(new hx3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
