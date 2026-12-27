// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p63 extends e11 {
    public final boolean R1;
    public final r86 S1;
    public TLRPC.InputPeer T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public kce Y1;
    public final boolean Z1;
    public t1 a2;

    public p63(e eVar, TLRPC.Peer peer, long j, boolean z, r86 r86Var) {
        super(eVar, false);
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = r86Var;
        this.U1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-j));
        boolean z2 = O0 != null && O0.creator;
        this.Z1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131742901, null));
        hrd.X(textView, fqd.Bi, this.K0);
        int M = an.M(8.0f);
        int i = fqd.xi;
        int u0 = fqd.u0(i, this.K0);
        int i2 = fqd.X5;
        int p = fr2.p(fqd.v0(null, i2, false), q28.E1);
        f3a h0 = fqd.h0(M, M, M, M, u0, p, p);
        drd M2 = hrd.M(i);
        drd g = hrd.g(i2, q28.E1);
        bqd bqdVar = this.K0;
        textView.setBackground(h0);
        hrd.j(textView, h0, M2, g, bqdVar);
        this.b.addView(textView, hyg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new oe1((Object) this, (Object) peer, (byte) 26));
        if (z2) {
            y71 y71Var = new y71(this.K0, context, false);
            y71Var.setColor(fqd.v0(null, fqd.l7, false));
            y71Var.d.x(an.o());
            y71Var.i(oo6.M0(2131748439, null), false, true);
            y71Var.setOnClickListener(new tq0(this, context, y71Var, j, (byte) 1));
            this.b.addView(y71Var, hyg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M((z2 ? 52 : 0) + 72));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        D();
        S0();
        ved vedVar = new ved();
        vedVar.peer = wp7.w1(this.a).n1(j);
        vedVar.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(vedVar, new sg(this, (byte) 16));
    }

    @Override // d01
    public final void C() {
        TLRPC.InputPeer inputPeer;
        super.C();
        r86 r86Var = this.S1;
        if (r86Var == null || (inputPeer = this.T1) == null) {
            return;
        }
        r86Var.a(inputPeer, this.U1, false, true);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new gc2(this, (byte) 15), this.K0);
        this.Y1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131743887, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [d01, e11, p63] */
    /* JADX WARN: Type inference failed for: r0v4, types: [d01] */
    public p63(Context context, int i, ved vedVar, aoc aocVar, qt9 qt9Var, ta3 ta3Var) {
        int i2;
        TLRPC.Chat O0;
        p63 e11Var = new e11(context, (e) null, false, false, (bqd) ta3Var);
        e11Var.R1 = true;
        e11Var.t1 = 0.126f;
        e11Var.S1 = null;
        e11Var.U1 = false;
        long m = cm3.m(vedVar.peer);
        boolean z = qt9Var != null && (m >= 0 || ((O0 = wp7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (qt9Var != null) {
            e11Var.Z1 = true;
            y71 y71Var = new y71(ta3Var, context, true);
            y71Var.i(oo6.M0(2131748441, null), false, true);
            e11Var.b.addView(y71Var, hyg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            y71Var.setOnClickListener(new s91(e11Var, qt9Var, y71Var));
            if (z) {
                y71 y71Var2 = new y71(ta3Var, context, false);
                y71Var2.setColor(fqd.v0(null, fqd.l7, false));
                y71Var2.d.x(an.o());
                y71Var2.i(oo6.M0(2131748439, null), false, true);
                e11Var = this;
                y71Var2.setOnClickListener(new wf(this, context, i, ta3Var, y71Var2, vedVar, (byte) 3));
                e11Var.b.addView(y71Var2, hyg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        e11Var.m1.setItemAnimator(kh3Var);
        pn9 pn9Var = e11Var.m1;
        int i3 = e11Var.v0;
        if (e11Var.Z1) {
            i2 = an.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        pn9Var.setPadding(i3, 0, i3, i2);
        e11Var.D();
        e11Var.S0();
        e11Var.V1 = aocVar.url;
        e11Var.W1 = aocVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e11Var.W1);
        e11Var.X1 = spannableStringBuilder;
        xod xodVar = new xod();
        xodVar.a |= 256;
        xodVar.b = 0;
        xodVar.c = spannableStringBuilder.length();
        e11Var.X1.setSpan(new yod(xodVar, 0), 0, e11Var.X1.length(), 0);
        e11Var.Y1.O(false);
    }
}
