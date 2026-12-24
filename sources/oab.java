// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oab extends pb5 implements hg4 {
    public static final /* synthetic */ int w = 0;
    public final ig4 f;
    public final fz9 h;
    public final ob5[] n;
    public final h8c r;
    public int s;

    public oab(Context context, h8c h8cVar, fz9 fz9Var) {
        super(context);
        this.f = new ig4(0, this, m93.h, 1600L);
        this.h = fz9Var;
        this.r = h8cVar;
        int i = l8c.Fl;
        int q1 = l8c.q1(0.09411765f, l8c.u0(i, h8cVar));
        l8c.q1(0.1254902f, l8c.u0(i, h8cVar));
        this.e.setColor(q1);
        this.n = new ob5[]{ob5.c(context, h8cVar, nb5.L, 2131749311), ob5.c(context, h8cVar, nb5.x, 2131749328), ob5.c(context, h8cVar, nb5.O, 2131749309)};
        int i2 = 0;
        while (true) {
            ob5[] ob5VarArr = this.n;
            if (i2 >= ob5VarArr.length) {
                ob5VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(ob5VarArr[i2], mgf.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            ob5[] ob5VarArr = this.n;
            ob5VarArr[i2].f(false, true);
            ob5VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float Y1 = cn.Y1(f / 3.0f, cn.M(8.0f), getMeasuredWidth() - cn.M(8.0f));
        float Y12 = cn.Y1((f + 1.0f) / 3.0f, cn.M(8.0f), getMeasuredWidth() - cn.M(8.0f));
        int measuredHeight = getMeasuredHeight() - cn.M(8.0f);
        Rect rect = this.c;
        rect.set((int) Y1, cn.M(8.0f), (int) Y12, measuredHeight);
        int M = cn.M(this.b * 7.0f);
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

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        b();
        invalidate();
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
