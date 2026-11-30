// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class oo2 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new oo2());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        po2 po2Var = (po2) view;
        no2 no2Var = (no2) accVar.H;
        TLRPC.User user = no2Var.b;
        long j = no2Var.a;
        mo2 mo2Var = (mo2) accVar.I;
        boolean z2 = no2Var.c;
        boolean z3 = !accVar.j;
        int i = po2.I;
        TextView textView = po2Var.d;
        po2Var.F = mo2Var;
        po2Var.G = j;
        po2Var.H = user.id;
        int i2 = po2Var.b;
        TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
        po2Var.f.setText(ig3.k(wec.t0, j));
        po2Var.h.setText(hl.N2(xd6.a0(null, null, X1 != null ? 2131751855 : gd2.V(M0) ? 2131751854 : 2131751853, ig3.t(user)), xrb.Zl, null, new kc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(po2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? xd6.E(j2, ',') : hl.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = po2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        po2Var.y = z3;
        de0 de0Var = po2Var.c;
        if (X1 != null) {
            de0Var.g(X1, new rb0(0, X1));
        } else {
            de0Var.g(M0, new rb0(M0));
        }
        po2Var.e.g(user, new rb0(0, user));
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        po2 po2Var = new po2(i, trbVar, context);
        po2Var.setLayoutParams(new gb9(-1, -2));
        po2Var.setClickable(false);
        return po2Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        no2 no2Var = (no2) accVar.H;
        no2 no2Var2 = (no2) accVar2.H;
        return no2Var.a == no2Var2.a && ig3.d(no2Var.b) == ig3.d(no2Var2.b);
    }
}
