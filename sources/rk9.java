// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rk9 extends FrameLayout implements uv7, jta {
    public final int a;
    public final LinearLayout b;
    public final vo c;
    public final vo d;
    public final so2[] e;
    public final so2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public rk9(int i, wie wieVar, Context context) {
        super(context);
        this.e = new so2[1];
        this.f = new so2[1];
        this.n = -1L;
        this.a = i;
        int M = nm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(nm.M(13.0f), 0, nm.M(14.0f), 0);
        addView(linearLayout, nqh.c(-1.0f, -2));
        vo a = a(context, wieVar);
        this.c = a;
        linearLayout.addView(a, nqh.r(-2, 18, 5));
        vo a2 = a(context, wieVar);
        this.d = a2;
        linearLayout.addView(a2, nqh.r(-2, 18, 5));
        b(false);
    }

    public static vo a(Context context, wie wieVar) {
        vo voVar = new vo(context, false, true, false);
        voVar.n = true;
        voVar.setOnWidthUpdatedListener(new mo(voVar, (byte) 1));
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(5);
        cke.U(voVar, aje.A6, wieVar);
        return voVar;
    }

    public final void b(boolean z) {
        o5b o5bVar;
        uk ukVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        o5b v = o5b.v(i, false);
        o5b v2 = o5b.v(i, true);
        long j = v.m().amount;
        uk p = v2.p();
        if (k95.c(i)) {
            o5bVar = v2;
            ukVar = uk.j(Math.max(0L, c.F(i).C()) + p.b, vk.b);
        } else {
            o5bVar = v2;
            ukVar = p;
        }
        boolean z4 = v.e;
        vo voVar = this.d;
        vo voVar2 = this.c;
        if (z4 && o5bVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = k95.c(i) ? Math.max(0L, c.F(i).C()) : 0L;
            voVar2.c(s7b.j1(false, "⭐️".concat(ki6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ukVar.l()) {
                voVar.setVisibility(8);
            } else {
                voVar.setVisibility(0);
                String concat = "⭐️".concat(ukVar.o(2).d());
                so2[] so2VarArr = this.f;
                voVar.c(s7b.j1(true, concat, 0.7f, so2VarArr), z, true);
                so2 so2Var = so2VarArr[0];
                if (so2Var != null) {
                    so2Var.a(aje.Rl);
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
            spannableString.setSpan(new th6(nm.M(48.0f), voVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        voVar2.c(this.h, z2, z3);
        voVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E3 || i == yv7.i4) {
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
        yv7.f(i).a(this, yv7.E3);
        yv7.f(i).a(this, yv7.i4);
        if (k95.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.E3);
        yv7.f(i).n(this, yv7.i4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : yv7.d4);
        invalidate();
    }
}
