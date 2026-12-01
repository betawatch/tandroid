// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dwa extends l25 implements z94 {
    public static final /* synthetic */ int w = 0;
    public final aa4 f;
    public final km9 h;
    public final k25[] n;
    public final ysb r;
    public int s;

    public dwa(Context context, ysb ysbVar, km9 km9Var) {
        super(context);
        this.f = new aa4(0, this, q53.h, 1600L);
        this.h = km9Var;
        this.r = ysbVar;
        int i = ctb.Nl;
        int p1 = ctb.p1(0.09411765f, ctb.v0(i, ysbVar));
        ctb.p1(0.1254902f, ctb.v0(i, ysbVar));
        this.e.setColor(p1);
        this.n = new k25[]{k25.c(context, ysbVar, j25.I, 2131749406), k25.c(context, ysbVar, j25.x, 2131749423), k25.c(context, ysbVar, j25.L, 2131749404)};
        int i2 = 0;
        while (true) {
            k25[] k25VarArr = this.n;
            if (i2 >= k25VarArr.length) {
                k25VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(k25VarArr[i2], uxe.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 25));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            k25[] k25VarArr = this.n;
            k25VarArr[i2].f(false, true);
            k25VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float V1 = gl.V1(f / 3.0f, gl.M(8.0f), getMeasuredWidth() - gl.M(8.0f));
        float V12 = gl.V1((f + 1.0f) / 3.0f, gl.M(8.0f), getMeasuredWidth() - gl.M(8.0f));
        int measuredHeight = getMeasuredHeight() - gl.M(8.0f);
        Rect rect = this.c;
        rect.set((int) V1, gl.M(8.0f), (int) V12, measuredHeight);
        int M = gl.M(this.b * 7.0f);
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

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        b();
        invalidate();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
