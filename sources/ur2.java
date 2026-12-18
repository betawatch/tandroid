// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ur2 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ur2());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        vr2 vr2Var = (vr2) view;
        tr2 tr2Var = (tr2) zqcVar.H;
        TLRPC.User user = tr2Var.b;
        long j = tr2Var.a;
        sr2 sr2Var = (sr2) zqcVar.I;
        boolean z2 = tr2Var.c;
        boolean z3 = !zqcVar.j;
        int i = vr2.L;
        TextView textView = vr2Var.d;
        vr2Var.I = sr2Var;
        vr2Var.J = j;
        vr2Var.K = user.id;
        int i2 = vr2Var.b;
        TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
        vr2Var.f.setText(gl3.k(ztc.w0, j));
        vr2Var.h.setText(cm.P2(on6.a0(null, null, X1 != null ? 2131751857 : dg2.V(M0) ? 2131751856 : 2131751855, gl3.t(user)), j6c.Rl, null, new vc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(vr2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? on6.E(j2, ',') : cm.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = vr2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        vr2Var.y = z3;
        xf0 xf0Var = vr2Var.c;
        if (X1 != null) {
            xf0Var.g(X1, new ld0(0, X1));
        } else {
            xf0Var.g(M0, new ld0(M0));
        }
        vr2Var.e.g(user, new ld0(0, user));
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        vr2 vr2Var = new vr2(i, f6cVar, context);
        vr2Var.setLayoutParams(new on9(-1, -2));
        vr2Var.setClickable(false);
        return vr2Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        tr2 tr2Var = (tr2) zqcVar.H;
        tr2 tr2Var2 = (tr2) zqcVar2.H;
        return tr2Var.a == tr2Var2.a && gl3.d(tr2Var.b) == gl3.d(tr2Var2.b);
    }
}
