// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hp2 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new hp2());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ip2 ip2Var = (ip2) view;
        gp2 gp2Var = (gp2) fdcVar.H;
        TLRPC.User user = gp2Var.b;
        long j = gp2Var.a;
        fp2 fp2Var = (fp2) fdcVar.I;
        boolean z2 = gp2Var.c;
        boolean z3 = !fdcVar.j;
        int i = ip2.I;
        TextView textView = ip2Var.d;
        ip2Var.F = fp2Var;
        ip2Var.G = j;
        ip2Var.H = user.id;
        int i2 = ip2Var.b;
        TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
        ip2Var.f.setText(bh3.k(bgc.t0, j));
        ip2Var.h.setText(gl.N2(ve6.a0(null, null, X1 != null ? 2131751855 : ae2.V(M0) ? 2131751854 : 2131751853, bh3.t(user)), ctb.Zl, null, new jc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(ip2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? ve6.E(j2, ',') : gl.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = ip2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        ip2Var.y = z3;
        ne0 ne0Var = ip2Var.c;
        if (X1 != null) {
            ne0Var.g(X1, new bc0(0, X1));
        } else {
            ne0Var.g(M0, new bc0(M0));
        }
        ip2Var.e.g(user, new bc0(0, user));
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        ip2 ip2Var = new ip2(i, ysbVar, context);
        ip2Var.setLayoutParams(new kc9(-1, -2));
        ip2Var.setClickable(false);
        return ip2Var;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        gp2 gp2Var = (gp2) fdcVar.H;
        gp2 gp2Var2 = (gp2) fdcVar2.H;
        return gp2Var.a == gp2Var2.a && bh3.d(gp2Var.b) == bh3.d(gp2Var2.b);
    }
}
