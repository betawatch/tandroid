// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kf9 extends FrameLayout implements kp7, coa {
    public final int a;
    public final LinearLayout b;
    public final jo c;
    public final jo d;
    public final do2[] e;
    public final do2[] f;
    public SpannableString h;
    public rfc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public kf9(int i, wqb wqbVar, Context context) {
        super(context);
        this.e = new do2[1];
        this.f = new do2[1];
        this.r = -1L;
        this.a = i;
        int L = hm.L(6.0f);
        setPadding(L, L, L, L);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(hm.L(13.0f), 0, hm.L(14.0f), 0);
        addView(linearLayout, dve.c(-1.0f, -2));
        jo a = a(context, wqbVar);
        this.c = a;
        linearLayout.addView(a, dve.r(-2, 18, 5));
        jo a2 = a(context, wqbVar);
        this.d = a2;
        linearLayout.addView(a2, dve.r(-2, 18, 5));
        c(false);
    }

    public static jo a(Context context, wqb wqbVar) {
        jo joVar = new jo(context, false, true, false);
        joVar.n = true;
        joVar.setTypeface(hm.o());
        joVar.setTextSize(hm.L(14.0f));
        joVar.setGravity(5);
        asb.U(joVar, brb.G6, wqbVar);
        return joVar;
    }

    public final void b(bw5 bw5Var, rfc rfcVar, Runnable runnable) {
        long j = this.s + this.w;
        jo0 jo0Var = new jo0(rfcVar, (byte) 12);
        d29 d29Var = new d29(this, rfcVar, (byte) 17);
        if (this.r <= 0 || j <= 0) {
            if (j > 0) {
                d29Var.run();
                return;
            } else {
                jo0Var.run();
                return;
            }
        }
        String M0 = nd6.M0(2131750216, null);
        String E = nd6.E(this.r, ' ');
        int i = brb.F8;
        int i2 = brb.E8;
        bw5Var.a(R.drawable.settings_stars, null, M0, E, i, i2, jo0Var);
        bw5Var.a(R.drawable.menu_gram_24, null, nd6.M0(2131750217, null), ok.j(j, pk.b).o(2).d(), i, i2, d29Var);
        runnable.run();
    }

    public final void c(boolean z) {
        e0b e0bVar;
        ok okVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        e0b v = e0b.v(i, false);
        e0b v2 = e0b.v(i, true);
        long j = v.m().amount;
        ok p = v2.p();
        if (r35.c(i)) {
            e0bVar = v2;
            okVar = ok.j(Math.max(0L, c.C(i).z()) + p.b, pk.b);
        } else {
            e0bVar = v2;
            okVar = p;
        }
        boolean z4 = v.e;
        jo joVar = this.d;
        jo joVar2 = this.c;
        if (z4 && e0bVar.e) {
            this.s = Math.max(0L, p.b);
            this.w = r35.c(i) ? Math.max(0L, c.C(i).z()) : 0L;
            joVar2.c(h2b.b1(false, "⭐️".concat(nd6.E(j, ' ')), 0.7f, this.e), z, true);
            if (okVar.l()) {
                joVar.setVisibility(8);
            } else {
                joVar.setVisibility(0);
                String concat = "⭐️".concat(okVar.o(2).d());
                do2[] do2VarArr = this.f;
                joVar.c(h2b.b1(true, concat, 0.7f, do2VarArr), z, true);
                do2 do2Var = do2VarArr[0];
                if (do2Var != null) {
                    do2Var.a(brb.Zl);
                }
            }
            this.r = j;
            return;
        }
        if (this.h == null) {
            SpannableString spannableString = new SpannableString("x");
            this.h = spannableString;
            z2 = false;
            z3 = true;
            spannableString.setSpan(new xc6(hm.L(48.0f), joVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        joVar2.c(this.h, z2, z3);
        joVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.z3 || i == op7.d4) {
            c(true);
        }
    }

    public View getContent() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c(false);
        int i = this.a;
        op7.f(i).a(this, op7.z3);
        op7.f(i).a(this, op7.d4);
        if (r35.c(i) && c.C(i).x() == null) {
            c.C(i).J();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        op7.f(i).n(this, op7.z3);
        op7.f(i).n(this, op7.d4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        rfc rfcVar = this.n;
        if (rfcVar == null || i == i3) {
            return;
        }
        rfcVar.a(Integer.valueOf(i));
    }

    public void setOnWidthChanged(rfc rfcVar) {
        this.n = rfcVar;
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.x == z || getBackground() == null) {
            return;
        }
        this.x = z;
        getBackground().setAlpha(z ? 0 : op7.d4);
        invalidate();
    }
}
