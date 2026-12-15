// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r43 extends wz0 {
    public final boolean O1;
    public final j26 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public kjc V1;
    public final boolean W1;
    public u1 X1;

    public r43(e eVar, TLRPC.Peer peer, long j, boolean z, j26 j26Var) {
        super(eVar, false);
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = j26Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = ij7.s1(this.a).M0(Long.valueOf(-j));
        boolean z2 = M0 != null && M0.creator;
        this.W1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(2131743010, null));
        xyb.X(textView, vxb.Bi, this.H0);
        int M = bm.M(8.0f);
        int i = vxb.xi;
        int u0 = vxb.u0(i, this.H0);
        int i2 = vxb.X5;
        int o = hp2.o(vxb.v0(null, i2, false), ov7.E1);
        tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
        tyb M2 = xyb.M(i);
        tyb g = xyb.g(i2, ov7.E1);
        rxb rxbVar = this.H0;
        textView.setBackground(g0);
        xyb.j(textView, g0, M2, g, rxbVar);
        this.b.addView(textView, x2f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new fd1((Object) this, (Object) peer, (byte) 26));
        if (z2) {
            o61 o61Var = new o61(this.H0, context, false);
            o61Var.setColor(vxb.v0(null, vxb.l7, false));
            o61Var.d.x(bm.o());
            o61Var.i(fi6.M0(2131748518, null), false, true);
            o61Var.setOnClickListener(new hp0(this, context, o61Var, j, (byte) 1));
            this.b.addView(o61Var, x2f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, bm.M((z2 ? 52 : 0) + 72));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        G();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = ij7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new tf(this, (byte) 16));
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, true, new la2(this, (byte) 15), this.H0);
        this.V1 = kjcVar;
        return kjcVar;
    }

    @Override // vy0
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        j26 j26Var = this.P1;
        if (j26Var == null || (inputPeer = this.Q1) == null) {
            return;
        }
        j26Var.a(inputPeer, this.R1, false, true);
    }

    @Override // wz0
    public final CharSequence E0() {
        return fi6.M0(2131743994, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [r43, vy0, wz0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [vy0] */
    public r43(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, qo9 qo9Var, s83 s83Var) {
        int i2;
        TLRPC.Chat M0;
        r43 wz0Var = new wz0(context, null, false, false, s83Var);
        wz0Var.O1 = true;
        wz0Var.q1 = 0.126f;
        wz0Var.P1 = null;
        wz0Var.R1 = false;
        long m = ri3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = qo9Var != null && (m >= 0 || ((M0 = ij7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (qo9Var != null) {
            wz0Var.W1 = true;
            o61 o61Var = new o61(s83Var, context, true);
            o61Var.i(fi6.M0(2131748520, null), false, true);
            wz0Var.b.addView(o61Var, x2f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            o61Var.setOnClickListener(new x81(wz0Var, qo9Var, o61Var));
            if (z) {
                o61 o61Var2 = new o61(s83Var, context, false);
                o61Var2.setColor(vxb.v0(null, vxb.l7, false));
                o61Var2.d.x(bm.o());
                o61Var2.i(fi6.M0(2131748518, null), false, true);
                wz0Var = this;
                o61Var2.setOnClickListener(new ve(this, context, s83Var, i, o61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                wz0Var.b.addView(o61Var2, x2f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        wz0Var.j1.setItemAnimator(ve3Var);
        ag9 ag9Var = wz0Var.j1;
        int i3 = wz0Var.s0;
        if (wz0Var.W1) {
            i2 = bm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        ag9Var.setPadding(i3, 0, i3, i2);
        wz0Var.G();
        wz0Var.R0();
        wz0Var.S1 = groupcallstreamrtmpurl.url;
        wz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wz0Var.T1);
        wz0Var.U1 = spannableStringBuilder;
        owb owbVar = new owb();
        owbVar.a |= 256;
        owbVar.b = 0;
        owbVar.c = spannableStringBuilder.length();
        wz0Var.U1.setSpan(new pwb(owbVar, 0), 0, wz0Var.U1.length(), 0);
        wz0Var.V1.O(false);
    }
}
