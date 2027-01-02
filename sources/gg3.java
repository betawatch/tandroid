// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gg3 {
    public int a;
    public int b;
    public tre c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static gg3 b(fg3 fg3Var, xc7 xc7Var) {
        gg3 gg3Var = new gg3();
        gg3Var.a = xc7Var.a;
        gg3Var.b = xc7Var.m;
        String str = xc7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        tre treVar = new tre(spannableStringBuilder, 10.0f, pm.o());
        treVar.q(fg3Var);
        gg3Var.c = treVar;
        gg3Var.c.p(n57.Q5(lw3.m(spannableStringBuilder, treVar.a.getFontMetricsInt(), false, null, 0), xc7Var.c, gg3Var.c.a.getFontMetricsInt(), false));
        gg3Var.c.n(26);
        int M = pm.M(9.32f);
        tre treVar2 = gg3Var.c;
        gg3Var.g = M + ((int) treVar2.c);
        treVar2.h();
        int[] iArr = eve.l8;
        int i = iArr[xc7Var.m % iArr.length];
        gg3Var.f = i;
        gg3Var.e = true;
        gg3Var.d = eve.v0(null, i, false);
        return gg3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = eve.v0(null, this.f, false);
        }
        eve.x0.setColor(eve.q1(eve.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, this.g, pm.M(14.66f));
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), eve.x0);
        this.c.c(pm.M(4.66f), pm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
