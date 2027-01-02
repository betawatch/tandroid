// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lpa extends s25 implements s84 {
    public static final /* synthetic */ int w = 0;
    public final t84 f;
    public final tg9 h;
    public final r25[] n;
    public final ave r;
    public int s;

    public lpa(Context context, ave aveVar, tg9 tg9Var) {
        super(context);
        this.f = new t84(0, this, q33.h, 1600L);
        this.h = tg9Var;
        this.r = aveVar;
        int i = eve.Fl;
        int q1 = eve.q1(0.09411765f, eve.u0(i, aveVar));
        eve.q1(0.1254902f, eve.u0(i, aveVar));
        this.e.setColor(q1);
        this.n = new r25[]{r25.c(context, aveVar, q25.L, 2131749314), r25.c(context, aveVar, q25.x, 2131749331), r25.c(context, aveVar, q25.O, 2131749312)};
        int i2 = 0;
        while (true) {
            r25[] r25VarArr = this.n;
            if (i2 >= r25VarArr.length) {
                r25VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(r25VarArr[i2], f2i.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new v0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            r25[] r25VarArr = this.n;
            r25VarArr[i2].f(false, true);
            r25VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float Y1 = pm.Y1(f / 3.0f, pm.M(8.0f), getMeasuredWidth() - pm.M(8.0f));
        float Y12 = pm.Y1((f + 1.0f) / 3.0f, pm.M(8.0f), getMeasuredWidth() - pm.M(8.0f));
        int measuredHeight = getMeasuredHeight() - pm.M(8.0f);
        Rect rect = this.c;
        rect.set((int) Y1, pm.M(8.0f), (int) Y12, measuredHeight);
        int M = pm.M(this.b * 7.0f);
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

    @Override // s84
    public final void f0(float f, int i) {
    }
}
