// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class kp2 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new kp2());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        lp2 lp2Var = (lp2) view;
        jp2 jp2Var = (jp2) ebcVar.H;
        TLRPC.User user = jp2Var.b;
        long j = jp2Var.a;
        ip2 ip2Var = (ip2) ebcVar.I;
        boolean z2 = jp2Var.c;
        boolean z3 = !ebcVar.j;
        int i = lp2.I;
        TextView textView = lp2Var.d;
        lp2Var.F = ip2Var;
        lp2Var.G = j;
        lp2Var.H = user.id;
        int i2 = lp2Var.b;
        TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
        lp2Var.f.setText(fh3.k(aec.t0, j));
        lp2Var.h.setText(hm.M2(nd6.a0(null, null, Y1 != null ? 2131751831 : de2.V(N0) ? 2131751830 : 2131751829, fh3.t(user)), brb.Zl, null, new kd((byte) 10), false));
        if (Y1 != null) {
            textView.setVisibility(8);
        } else if (N0 == null || N0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(lp2Var.s, 0, 1, 33);
            long j2 = N0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? nd6.E(j2, ',') : hm.o0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = lp2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        lp2Var.y = z3;
        df0 df0Var = lp2Var.c;
        if (Y1 != null) {
            df0Var.g(Y1, new rc0(0, Y1));
        } else {
            df0Var.g(N0, new rc0(N0));
        }
        lp2Var.e.g(user, new rc0(0, user));
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        lp2 lp2Var = new lp2(i, wqbVar, context);
        lp2Var.setLayoutParams(new ja9(-1, -2));
        lp2Var.setClickable(false);
        return lp2Var;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        jp2 jp2Var = (jp2) ebcVar.H;
        jp2 jp2Var2 = (jp2) ebcVar2.H;
        return jp2Var.a == jp2Var2.a && fh3.d(jp2Var.b) == fh3.d(jp2Var2.b);
    }
}
