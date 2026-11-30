// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class no2 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new no2());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        oo2 oo2Var = (oo2) view;
        mo2 mo2Var = (mo2) tacVar.H;
        TLRPC.User user = mo2Var.b;
        long j = mo2Var.a;
        lo2 lo2Var = (lo2) tacVar.I;
        boolean z2 = mo2Var.c;
        boolean z3 = !tacVar.j;
        int i = oo2.I;
        TextView textView = oo2Var.d;
        oo2Var.F = lo2Var;
        oo2Var.G = j;
        oo2Var.H = user.id;
        int i2 = oo2Var.b;
        TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
        TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
        oo2Var.f.setText(fg3.k(pdc.t0, j));
        oo2Var.h.setText(gl.N2(sc6.a0(null, null, X1 != null ? 2131751855 : fd2.V(M0) ? 2131751854 : 2131751853, fg3.t(user)), pqb.Zl, null, new jc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 == null || M0.participants_count <= 0) {
            textView.setVisibility(8);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(oo2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            spannableStringBuilder.append((CharSequence) (j2 < 1000000 ? sc6.E(j2, ',') : gl.p0((int) j2, 1000000)));
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        }
        TextView textView2 = oo2Var.n;
        if (z2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        oo2Var.y = z3;
        de0 de0Var = oo2Var.c;
        if (X1 != null) {
            de0Var.g(X1, new rb0(0, X1));
        } else {
            de0Var.g(M0, new rb0(M0));
        }
        oo2Var.e.g(user, new rb0(0, user));
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        oo2 oo2Var = new oo2(i, kqbVar, context);
        oo2Var.setLayoutParams(new z99(-1, -2));
        oo2Var.setClickable(false);
        return oo2Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        mo2 mo2Var = (mo2) tacVar.H;
        mo2 mo2Var2 = (mo2) tacVar2.H;
        return mo2Var.a == mo2Var2.a && fg3.d(mo2Var.b) == fg3.d(mo2Var2.b);
    }
}
