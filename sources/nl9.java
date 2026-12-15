// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nl9 extends FrameLayout implements ov7, zua {
    public final int a;
    public final LinearLayout b;
    public final jo c;
    public final jo d;
    public final ip2[] e;
    public final ip2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public nl9(int i, ayb aybVar, Context context) {
        super(context);
        this.e = new ip2[1];
        this.f = new ip2[1];
        this.n = -1L;
        this.a = i;
        int M = bm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(13.0f), 0, bm.M(14.0f), 0);
        addView(linearLayout, j3f.c(-1.0f, -2));
        jo a = a(context, aybVar);
        this.c = a;
        linearLayout.addView(a, j3f.r(-2, 18, 5));
        jo a2 = a(context, aybVar);
        this.d = a2;
        linearLayout.addView(a2, j3f.r(-2, 18, 5));
        b(false);
    }

    public static jo a(Context context, ayb aybVar) {
        jo joVar = new jo(context, false, true, false);
        joVar.n = true;
        joVar.setOnWidthUpdatedListener(new zn(joVar, (byte) 1));
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(5);
        gzb.U(joVar, eyb.A6, aybVar);
        return joVar;
    }

    public final void b(boolean z) {
        e7b e7bVar;
        ik ikVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        e7b v = e7b.v(i, false);
        e7b v2 = e7b.v(i, true);
        long j = v.m().amount;
        ik p = v2.p();
        if (v75.c(i)) {
            e7bVar = v2;
            ikVar = ik.j(Math.max(0L, c.D(i).A()) + p.b, jk.b);
        } else {
            e7bVar = v2;
            ikVar = p;
        }
        boolean z4 = v.e;
        jo joVar = this.d;
        jo joVar2 = this.c;
        if (z4 && e7bVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = v75.c(i) ? Math.max(0L, c.D(i).A()) : 0L;
            joVar2.c(k9b.c1(false, "⭐️".concat(ii6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ikVar.l()) {
                joVar.setVisibility(8);
            } else {
                joVar.setVisibility(0);
                String concat = "⭐️".concat(ikVar.o(2).d());
                ip2[] ip2VarArr = this.f;
                joVar.c(k9b.c1(true, concat, 0.7f, ip2VarArr), z, true);
                ip2 ip2Var = ip2VarArr[0];
                if (ip2Var != null) {
                    ip2Var.a(eyb.Rl);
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
            spannableString.setSpan(new rh6(bm.M(48.0f), joVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        joVar2.c(this.h, z2, z3);
        joVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.B3 || i == sv7.e4) {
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
        sv7.f(i).a(this, sv7.B3);
        sv7.f(i).a(this, sv7.e4);
        if (v75.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        sv7.f(i).n(this, sv7.B3);
        sv7.f(i).n(this, sv7.e4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : sv7.d4);
        invalidate();
    }
}
