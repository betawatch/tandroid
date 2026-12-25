// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ct9 extends FrameLayout implements r28, s3b {
    public final int a;
    public final LinearLayout b;
    public final kp c;
    public final kp d;
    public final nr2[] e;
    public final nr2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public ct9(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = new nr2[1];
        this.f = new nr2[1];
        this.n = -1L;
        this.a = i;
        int M = cn.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(cn.M(13.0f), 0, cn.M(14.0f), 0);
        addView(linearLayout, eff.c(-1.0f, -2));
        kp a = a(context, z6cVar);
        this.c = a;
        linearLayout.addView(a, eff.r(-2, 18, 5));
        kp a2 = a(context, z6cVar);
        this.d = a2;
        linearLayout.addView(a2, eff.r(-2, 18, 5));
        b(false);
    }

    public static kp a(Context context, z6c z6cVar) {
        kp kpVar = new kp(context, false, true, false);
        kpVar.n = true;
        kpVar.setOnWidthUpdatedListener(new bp(kpVar, (byte) 1));
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(5);
        f8c.U(kpVar, d7c.A6, z6cVar);
        return kpVar;
    }

    public final void b(boolean z) {
        zfb zfbVar;
        jl jlVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        zfb v = zfb.v(i, false);
        zfb v2 = zfb.v(i, true);
        long j = v.m().amount;
        jl p = v2.p();
        if (qd5.c(i)) {
            zfbVar = v2;
            jlVar = jl.j(Math.max(0L, c.F(i).C()) + p.b, kl.b);
        } else {
            zfbVar = v2;
            jlVar = p;
        }
        boolean z4 = v.e;
        kp kpVar = this.d;
        kp kpVar2 = this.c;
        if (z4 && zfbVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = qd5.c(i) ? Math.max(0L, c.F(i).C()) : 0L;
            kpVar2.c(eib.j1(false, "⭐️".concat(uo6.E(j, ' ')), 0.7f, this.e), z, true);
            if (jlVar.l()) {
                kpVar.setVisibility(8);
            } else {
                kpVar.setVisibility(0);
                String concat = "⭐️".concat(jlVar.o(2).d());
                nr2[] nr2VarArr = this.f;
                kpVar.c(eib.j1(true, concat, 0.7f, nr2VarArr), z, true);
                nr2 nr2Var = nr2VarArr[0];
                if (nr2Var != null) {
                    nr2Var.a(d7c.Rl);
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
            spannableString.setSpan(new do6(cn.M(48.0f), kpVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        kpVar2.c(this.h, z2, z3);
        kpVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E3 || i == v28.i4) {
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
        v28.f(i).a(this, v28.E3);
        v28.f(i).a(this, v28.i4);
        if (qd5.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v28.f(i).n(this, v28.E3);
        v28.f(i).n(this, v28.i4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : v28.d4);
        invalidate();
    }
}
