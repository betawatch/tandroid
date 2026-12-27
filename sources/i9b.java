// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i9b extends ib5 implements zf4 {
    public static final /* synthetic */ int w = 0;
    public final ag4 f;
    public final sw9 h;
    public final hb5[] n;
    public final bqd r;
    public int s;

    public i9b(Context context, bqd bqdVar, sw9 sw9Var) {
        super(context);
        this.f = new ag4(0, this, c93.h, 1600L);
        this.h = sw9Var;
        this.r = bqdVar;
        int i = fqd.Fl;
        int q1 = fqd.q1(0.09411765f, fqd.u0(i, bqdVar));
        fqd.q1(0.1254902f, fqd.u0(i, bqdVar));
        this.e.setColor(q1);
        this.n = new hb5[]{hb5.c(context, bqdVar, gb5.L, 2131749314), hb5.c(context, bqdVar, gb5.x, 2131749331), hb5.c(context, bqdVar, gb5.O, 2131749312)};
        int i2 = 0;
        while (true) {
            hb5[] hb5VarArr = this.n;
            if (i2 >= hb5VarArr.length) {
                hb5VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(hb5VarArr[i2], hyg.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            hb5[] hb5VarArr = this.n;
            hb5VarArr[i2].f(false, true);
            hb5VarArr[i].f(true, true);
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

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
