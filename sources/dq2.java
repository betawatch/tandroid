// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dq2 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new dq2());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        eq2 eq2Var = (eq2) view;
        cq2 cq2Var = (cq2) ggcVar.H;
        TLRPC.User user = cq2Var.b;
        long j = cq2Var.a;
        bq2 bq2Var = (bq2) ggcVar.I;
        boolean z2 = cq2Var.c;
        boolean z3 = !ggcVar.j;
        int i = eq2.I;
        TextView textView = eq2Var.d;
        eq2Var.F = bq2Var;
        eq2Var.G = j;
        eq2Var.H = user.id;
        int i2 = eq2Var.b;
        TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
        eq2Var.f.setText(fi3.k(djc.t0, j));
        eq2Var.h.setText(am.P2(jh6.a0(null, null, X1 != null ? 2131751857 : ve2.V(M0) ? 2131751856 : 2131751855, fi3.t(user)), jwb.Xl, null, new uc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(eq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? jh6.E(j2, ',') : am.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = eq2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        eq2Var.y = z3;
        lf0 lf0Var = eq2Var.c;
        if (X1 != null) {
            lf0Var.g(X1, new zc0(0, X1));
        } else {
            lf0Var.g(M0, new zc0(M0));
        }
        eq2Var.e.g(user, new zc0(0, user));
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        eq2 eq2Var = new eq2(i, ewbVar, context);
        eq2Var.setLayoutParams(new lf9(-1, -2));
        eq2Var.setClickable(false);
        return eq2Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        cq2 cq2Var = (cq2) ggcVar.H;
        cq2 cq2Var2 = (cq2) ggcVar2.H;
        return cq2Var.a == cq2Var2.a && fi3.d(cq2Var.b) == fi3.d(cq2Var2.b);
    }
}
