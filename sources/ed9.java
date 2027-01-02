// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ed9 extends FrameLayout implements fq7 {
    public final int a;
    public final LinearLayout b;
    public final xo c;
    public final xo d;
    public final jm2[] e;
    public final jm2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public ed9(int i, ave aveVar, Context context) {
        super(context);
        this.e = new jm2[1];
        this.f = new jm2[1];
        this.n = -1L;
        this.a = i;
        int M = pm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(pm.M(13.0f), 0, pm.M(14.0f), 0);
        addView(linearLayout, f2i.c(-1.0f, -2));
        xo a = a(context, aveVar);
        this.c = a;
        linearLayout.addView(a, f2i.r(-2, 18, 5));
        xo a2 = a(context, aveVar);
        this.d = a2;
        linearLayout.addView(a2, f2i.r(-2, 18, 5));
        b(false);
    }

    public static xo a(Context context, ave aveVar) {
        xo xoVar = new xo(context, false, true, false);
        xoVar.n = true;
        xoVar.setOnWidthUpdatedListener(new oo(xoVar, (byte) 1));
        xoVar.setTypeface(pm.o());
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(5);
        fwe.U(xoVar, eve.A6, aveVar);
        return xoVar;
    }

    public final void b(boolean z) {
        nva nvaVar;
        wk wkVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        nva v = nva.v(i, false);
        nva v2 = nva.v(i, true);
        long j = v.m().amount;
        wk p = v2.p();
        if (u45.c(i)) {
            nvaVar = v2;
            wkVar = wk.j(Math.max(0L, c.F(i).C()) + p.b, xk.b);
        } else {
            nvaVar = v2;
            wkVar = p;
        }
        boolean z4 = v.e;
        xo xoVar = this.d;
        xo xoVar2 = this.c;
        if (z4 && nvaVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = u45.c(i) ? Math.max(0L, c.F(i).C()) : 0L;
            xoVar2.c(oxa.j1(false, "⭐️".concat(md6.E(j, ' ')), 0.7f, this.e), z, true);
            if (wkVar.l()) {
                xoVar.setVisibility(8);
            } else {
                xoVar.setVisibility(0);
                String concat = "⭐️".concat(wkVar.o(2).d());
                jm2[] jm2VarArr = this.f;
                xoVar.c(oxa.j1(true, concat, 0.7f, jm2VarArr), z, true);
                jm2 jm2Var = jm2VarArr[0];
                if (jm2Var != null) {
                    jm2Var.a(eve.Rl);
                }
            }
            this.n = j;
            return;
        }
        if (this.h == null) {
            SpannableString spannableString = new SpannableString("x");
            this.h = spannableString;
            z2 = false;
            z3 = true;
            spannableString.setSpan(new hc6(pm.M(48.0f), xoVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        xoVar2.c(this.h, z2, z3);
        xoVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.E3 || i == jq7.i4) {
            b(true);
        }
    }

    public View getContent() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
        int i = this.a;
        jq7.f(i).a(this, jq7.E3);
        jq7.f(i).a(this, jq7.i4);
        if (u45.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        jq7.f(i).n(this, jq7.E3);
        jq7.f(i).n(this, jq7.i4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : jq7.d4);
        invalidate();
    }
}
