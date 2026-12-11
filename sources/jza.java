// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jza extends z45 implements za4 {
    public static final /* synthetic */ int w = 0;
    public final ab4 f;
    public final ox9 h;
    public final y45[] n;
    public final ewb r;
    public int s;

    public jza(Context context, ewb ewbVar, ox9 ox9Var) {
        super(context);
        this.f = new ab4(0, this, r63.h, 1600L);
        this.h = ox9Var;
        this.r = ewbVar;
        int i = jwb.Ll;
        int r1 = jwb.r1(0.09411765f, jwb.w0(i, ewbVar));
        jwb.r1(0.1254902f, jwb.w0(i, ewbVar));
        this.e.setColor(r1);
        this.n = new y45[]{y45.c(context, ewbVar, x45.I, 2131749390), y45.c(context, ewbVar, x45.x, 2131749407), y45.c(context, ewbVar, x45.L, 2131749388)};
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.n;
            if (i2 >= y45VarArr.length) {
                y45VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(y45VarArr[i2], b1f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            y45[] y45VarArr = this.n;
            y45VarArr[i2].f(false, true);
            y45VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float X1 = am.X1(f / 3.0f, am.M(8.0f), getMeasuredWidth() - am.M(8.0f));
        float X12 = am.X1((f + 1.0f) / 3.0f, am.M(8.0f), getMeasuredWidth() - am.M(8.0f));
        int measuredHeight = getMeasuredHeight() - am.M(8.0f);
        Rect rect = this.c;
        rect.set((int) X1, am.M(8.0f), (int) X12, measuredHeight);
        int M = am.M(this.b * 7.0f);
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

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        b();
        invalidate();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
