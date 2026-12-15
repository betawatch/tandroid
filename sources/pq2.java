// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class pq2 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new pq2());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        qq2 qq2Var = (qq2) view;
        oq2 oq2Var = (oq2) zhcVar.H;
        TLRPC.User user = oq2Var.b;
        long j = oq2Var.a;
        nq2 nq2Var = (nq2) zhcVar.I;
        boolean z2 = oq2Var.c;
        boolean z3 = !zhcVar.j;
        int i = qq2.I;
        TextView textView = qq2Var.d;
        qq2Var.F = nq2Var;
        qq2Var.G = j;
        qq2Var.H = user.id;
        int i2 = qq2Var.b;
        TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
        qq2Var.f.setText(ri3.k(wkc.t0, j));
        qq2Var.h.setText(bm.P2(fi6.a0(null, null, X1 != null ? 2131751857 : bf2.V(M0) ? 2131751856 : 2131751855, ri3.t(user)), vxb.Rl, null, new vc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(qq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? fi6.E(j2, ',') : bm.p0((int) j2, 1000000)));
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

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        qq2 qq2Var = new qq2(i, rxbVar, context);
        qq2Var.setLayoutParams(new ng9(-1, -2));
        qq2Var.setClickable(false);
        return qq2Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        oq2 oq2Var = (oq2) zhcVar.H;
        oq2 oq2Var2 = (oq2) zhcVar2.H;
        return oq2Var.a == oq2Var2.a && ri3.d(oq2Var.b) == ri3.d(oq2Var2.b);
    }
}
