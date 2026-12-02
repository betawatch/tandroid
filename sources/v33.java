// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v33 extends lz0 {
    public final boolean O1;
    public final wz5 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public lfc V1;
    public final boolean W1;
    public u1 X1;

    public v33(e eVar, TLRPC.Peer peer, long j, boolean z, wz5 wz5Var) {
        super(eVar, false);
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = wz5Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(-j));
        boolean z2 = M0 != null && M0.creator;
        this.W1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131743094, null));
        vub.X(textView, xtb.Ji, this.H0);
        int M = ol.M(8.0f);
        int i = xtb.Fi;
        int v0 = xtb.v0(i, this.H0);
        int i2 = xtb.d6;
        int o = lo2.o(xtb.w0(null, i2, false), es7.E1);
        eg0 i0 = xtb.i0(M, M, M, M, v0, o, o);
        rub M2 = vub.M(i);
        rub g = vub.g(i2, es7.E1);
        stb stbVar = this.H0;
        textView.setBackground(i0);
        vub.j(textView, i0, M2, g, stbVar);
        this.b.addView(textView, tye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new rc1((Object) this, (Object) peer, (byte) 26));
        if (z2) {
            a61 a61Var = new a61(this.H0, context, false);
            a61Var.setColor(xtb.w0(null, xtb.r7, false));
            a61Var.d.x(ol.o());
            a61Var.i(pf6.M0(2131748543, null), false, true);
            a61Var.setOnClickListener(new vo0(this, context, a61Var, j, (byte) 1));
            this.b.addView(a61Var, tye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, ol.M((z2 ? 52 : 0) + 72));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        F();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = zg7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new ff(this, (byte) 16));
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 15), this.H0);
        this.V1 = lfcVar;
        return lfcVar;
    }

    @Override // ky0
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        wz5 wz5Var = this.P1;
        if (wz5Var == null || (inputPeer = this.Q1) == null) {
            return;
        }
        wz5Var.a(inputPeer, this.R1, false, true);
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(2131744077, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ky0, lz0, v33] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ky0] */
    public v33(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, pw9 pw9Var, w73 w73Var) {
        int i2;
        TLRPC.Chat M0;
        v33 lz0Var = new lz0(context, null, false, false, w73Var);
        lz0Var.O1 = true;
        lz0Var.q1 = 0.126f;
        lz0Var.P1 = null;
        lz0Var.R1 = false;
        long m = uh3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = pw9Var != null && (m >= 0 || ((M0 = zg7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (pw9Var != null) {
            lz0Var.W1 = true;
            a61 a61Var = new a61(w73Var, context, true);
            a61Var.i(pf6.M0(2131748545, null), false, true);
            lz0Var.b.addView(a61Var, tye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            a61Var.setOnClickListener(new r91(lz0Var, pw9Var, a61Var));
            if (z) {
                a61 a61Var2 = new a61(w73Var, context, false);
                a61Var2.setColor(xtb.w0(null, xtb.r7, false));
                a61Var2.d.x(ol.o());
                a61Var2.i(pf6.M0(2131748543, null), false, true);
                lz0Var = this;
                a61Var2.setOnClickListener(new ie(this, context, w73Var, i, a61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                lz0Var.b.addView(a61Var2, tye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        lz0Var.j1.setItemAnimator(yd3Var);
        mc9 mc9Var = lz0Var.j1;
        int i3 = lz0Var.s0;
        if (lz0Var.W1) {
            i2 = ol.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        mc9Var.setPadding(i3, 0, i3, i2);
        lz0Var.F();
        lz0Var.R0();
        lz0Var.S1 = groupcallstreamrtmpurl.url;
        lz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lz0Var.T1);
        lz0Var.U1 = spannableStringBuilder;
        psb psbVar = new psb();
        psbVar.a |= 256;
        psbVar.b = 0;
        psbVar.c = spannableStringBuilder.length();
        lz0Var.U1.setSpan(new qsb(psbVar, 0), 0, lz0Var.U1.length(), 0);
        lz0Var.V1.O(false);
    }
}
