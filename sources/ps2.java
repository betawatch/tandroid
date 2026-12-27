// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ps2 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new ps2());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        qs2 qs2Var = (qs2) view;
        os2 os2Var = (os2) lceVar.H;
        TLRPC.User user = os2Var.b;
        long j = os2Var.a;
        ns2 ns2Var = (ns2) lceVar.I;
        boolean z2 = os2Var.c;
        boolean z3 = !lceVar.j;
        int i = qs2.L;
        TextView textView = qs2Var.d;
        qs2Var.I = ns2Var;
        qs2Var.J = j;
        qs2Var.K = user.id;
        int i2 = qs2Var.b;
        TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
        TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
        qs2Var.f.setText(dm3.k(mfe.w0, j));
        qs2Var.h.setText(an.R2(qo6.a0(null, null, b2 != null ? 2131751821 : yg2.V(O0) ? 2131751820 : 2131751819, dm3.t(user)), ord.Rl, null, new wd((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 == null || O0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(qs2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? qo6.E(j2, ',') : an.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = qs2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        qs2Var.y = z3;
        vg0 vg0Var = qs2Var.c;
        if (b2 != null) {
            vg0Var.g(b2, new je0(0, b2));
        } else {
            vg0Var.g(O0, new je0(O0));
        }
        qs2Var.e.g(user, new je0(0, user));
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        qs2 qs2Var = new qs2(i, krdVar, context);
        qs2Var.setLayoutParams(new bp9(-1, -2));
        qs2Var.setClickable(false);
        return qs2Var;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        os2 os2Var = (os2) lceVar.H;
        os2 os2Var2 = (os2) lceVar2.H;
        return os2Var.a == os2Var2.a && dm3.d(os2Var.b) == dm3.d(os2Var2.b);
    }
}
