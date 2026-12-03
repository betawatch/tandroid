// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class up2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new up2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        vp2 vp2Var = (vp2) view;
        tp2 tp2Var = (tp2) cecVar.H;
        TLRPC.User user = tp2Var.b;
        long j = tp2Var.a;
        sp2 sp2Var = (sp2) cecVar.I;
        boolean z2 = tp2Var.c;
        boolean z3 = !cecVar.j;
        int i = vp2.I;
        TextView textView = vp2Var.d;
        vp2Var.F = sp2Var;
        vp2Var.G = j;
        vp2Var.H = user.id;
        int i2 = vp2Var.b;
        TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(j));
        vp2Var.f.setText(uh3.k(ygc.t0, j));
        vp2Var.h.setText(ol.N2(pf6.a0(null, null, X1 != null ? 2131751855 : ne2.V(M0) ? 2131751854 : 2131751853, uh3.t(user)), xtb.Zl, null, new rc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(vp2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? pf6.E(j2, ',') : ol.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = vp2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        vp2Var.y = z3;
        af0 af0Var = vp2Var.c;
        if (X1 != null) {
            af0Var.g(X1, new oc0(0, X1));
        } else {
            af0Var.g(M0, new oc0(M0));
        }
        vp2Var.e.g(user, new oc0(0, user));
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        vp2 vp2Var = new vp2(i, stbVar, context);
        vp2Var.setLayoutParams(new bd9(-1, -2));
        vp2Var.setClickable(false);
        return vp2Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        tp2 tp2Var = (tp2) cecVar.H;
        tp2 tp2Var2 = (tp2) cecVar2.H;
        return tp2Var.a == tp2Var2.a && uh3.d(tp2Var.b) == uh3.d(tp2Var2.b);
    }
}
