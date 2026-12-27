// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class os2 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new os2());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ps2 ps2Var = (ps2) view;
        ns2 ns2Var = (ns2) zaeVar.H;
        TLRPC.User user = ns2Var.b;
        long j = ns2Var.a;
        ms2 ms2Var = (ms2) zaeVar.I;
        boolean z2 = ns2Var.c;
        boolean z3 = !zaeVar.j;
        int i = ps2.L;
        TextView textView = ps2Var.d;
        ps2Var.I = ms2Var;
        ps2Var.J = j;
        ps2Var.K = user.id;
        int i2 = ps2Var.b;
        TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-j));
        TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(j));
        ps2Var.f.setText(cm3.k(aee.w0, j));
        ps2Var.h.setText(an.R2(oo6.a0(null, null, b2 != null ? 2131751821 : xg2.V(O0) ? 2131751820 : 2131751819, cm3.t(user)), fqd.Rl, null, new wd((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 == null || O0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(ps2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? oo6.E(j2, ',') : an.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = ps2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        ps2Var.y = z3;
        vg0 vg0Var = ps2Var.c;
        if (b2 != null) {
            vg0Var.g(b2, new je0(0, b2));
        } else {
            vg0Var.g(O0, new je0(O0));
        }
        ps2Var.e.g(user, new je0(0, user));
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        ps2 ps2Var = new ps2(i, bqdVar, context);
        ps2Var.setLayoutParams(new co9(-1, -2));
        ps2Var.setClickable(false);
        return ps2Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        ns2 ns2Var = (ns2) zaeVar.H;
        ns2 ns2Var2 = (ns2) zaeVar2.H;
        return ns2Var.a == ns2Var2.a && cm3.d(ns2Var.b) == cm3.d(ns2Var2.b);
    }
}
