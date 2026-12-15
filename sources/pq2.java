// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class pq2 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new pq2());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        qq2 qq2Var = (qq2) view;
        oq2 oq2Var = (oq2) kicVar.H;
        TLRPC.User user = oq2Var.b;
        long j = oq2Var.a;
        nq2 nq2Var = (nq2) kicVar.I;
        boolean z2 = oq2Var.c;
        boolean z3 = !kicVar.j;
        int i = qq2.I;
        TextView textView = qq2Var.d;
        qq2Var.F = nq2Var;
        qq2Var.G = j;
        qq2Var.H = user.id;
        int i2 = qq2Var.b;
        TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
        qq2Var.f.setText(si3.k(ilc.t0, j));
        qq2Var.h.setText(bm.P2(ki6.a0(null, null, X1 != null ? 2131751857 : bf2.V(M0) ? 2131751856 : 2131751855, si3.t(user)), gyb.Rl, null, new vc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(qq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? ki6.E(j2, ',') : bm.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = qq2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        qq2Var.y = z3;
        mf0 mf0Var = qq2Var.c;
        if (X1 != null) {
            mf0Var.g(X1, new ad0(0, X1));
        } else {
            mf0Var.g(M0, new ad0(M0));
        }
        qq2Var.e.g(user, new ad0(0, user));
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        qq2 qq2Var = new qq2(i, cybVar, context);
        qq2Var.setLayoutParams(new tg9(-1, -2));
        qq2Var.setClickable(false);
        return qq2Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        oq2 oq2Var = (oq2) kicVar.H;
        oq2 oq2Var2 = (oq2) kicVar2.H;
        return oq2Var.a == oq2Var2.a && si3.d(oq2Var.b) == si3.d(oq2Var2.b);
    }
}
