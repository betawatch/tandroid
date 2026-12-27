// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hab extends jb5 implements ag4 {
    public static final /* synthetic */ int w = 0;
    public final bg4 f;
    public final rx9 h;
    public final ib5[] n;
    public final krd r;
    public int s;

    public hab(Context context, krd krdVar, rx9 rx9Var) {
        super(context);
        this.f = new bg4(0, this, d93.h, 1600L);
        this.h = rx9Var;
        this.r = krdVar;
        int i = ord.Fl;
        int q1 = ord.q1(0.09411765f, ord.u0(i, krdVar));
        ord.q1(0.1254902f, ord.u0(i, krdVar));
        this.e.setColor(q1);
        this.n = new ib5[]{ib5.c(context, krdVar, hb5.L, 2131749314), ib5.c(context, krdVar, hb5.x, 2131749331), ib5.c(context, krdVar, hb5.O, 2131749312)};
        int i2 = 0;
        while (true) {
            ib5[] ib5VarArr = this.n;
            if (i2 >= ib5VarArr.length) {
                ib5VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(ib5VarArr[i2], tzg.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            ib5[] ib5VarArr = this.n;
            ib5VarArr[i2].f(false, true);
            ib5VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float Y1 = an.Y1(f / 3.0f, an.M(8.0f), getMeasuredWidth() - an.M(8.0f));
        float Y12 = an.Y1((f + 1.0f) / 3.0f, an.M(8.0f), getMeasuredWidth() - an.M(8.0f));
        int measuredHeight = getMeasuredHeight() - an.M(8.0f);
        Rect rect = this.c;
        rect.set((int) Y1, an.M(8.0f), (int) Y12, measuredHeight);
        int M = an.M(this.b * 7.0f);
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

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
