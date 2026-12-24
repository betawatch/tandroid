// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t2b extends c65 implements nb4 {
    public static final /* synthetic */ int w = 0;
    public final ob4 f;
    public final gr9 h;
    public final b65[] n;
    public final k0c r;
    public int s;

    public t2b(Context context, k0c k0cVar, gr9 gr9Var) {
        super(context);
        this.f = new ob4(0, this, a73.h, 1600L);
        this.h = gr9Var;
        this.r = k0cVar;
        int i = p0c.Fl;
        int p1 = p0c.p1(0.09411765f, p0c.u0(i, k0cVar));
        p0c.p1(0.1254902f, p0c.u0(i, k0cVar));
        this.e.setColor(p1);
        this.n = new b65[]{b65.c(context, k0cVar, a65.I, 2131749344), b65.c(context, k0cVar, a65.x, 2131749361), b65.c(context, k0cVar, a65.L, 2131749342)};
        int i2 = 0;
        while (true) {
            b65[] b65VarArr = this.n;
            if (i2 >= b65VarArr.length) {
                b65VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(b65VarArr[i2], o6f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            b65[] b65VarArr = this.n;
            b65VarArr[i2].f(false, true);
            b65VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float Y1 = bm.Y1(f / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f));
        float Y12 = bm.Y1((f + 1.0f) / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f));
        int measuredHeight = getMeasuredHeight() - bm.M(8.0f);
        Rect rect = this.c;
        rect.set((int) Y1, bm.M(8.0f), (int) Y12, measuredHeight);
        int M = bm.M(this.b * 7.0f);
        Rect rect2 = this.d;
        rect2.set(rect);
        int i = -M;
        rect2.inset(i, i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        b();
        invalidate();
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
