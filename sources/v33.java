// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v33 extends mz0 {
    public final boolean O1;
    public final g06 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public ahc V1;
    public final boolean W1;
    public u1 X1;

    public v33(e eVar, TLRPC.Peer peer, long j, boolean z, g06 g06Var) {
        super(eVar, false);
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = g06Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-j));
        boolean z2 = M0 != null && M0.creator;
        this.W1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131743049, null));
        jwb.X(textView, lvb.Ji, this.H0);
        int M = pl.M(8.0f);
        int i = lvb.Fi;
        int v0 = lvb.v0(i, this.H0);
        int i2 = lvb.d6;
        int o = mo2.o(lvb.w0(null, i2, false), rt7.E1);
        fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
        fwb M2 = jwb.M(i);
        fwb g = jwb.g(i2, rt7.E1);
        hvb hvbVar = this.H0;
        textView.setBackground(i0);
        jwb.j(textView, i0, M2, g, hvbVar);
        this.b.addView(textView, j0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new sc1((Object) this, (Object) peer, (byte) 26));
        if (z2) {
            b61 b61Var = new b61(this.H0, context, false);
            b61Var.setColor(lvb.w0(null, lvb.r7, false));
            b61Var.d.x(pl.o());
            b61Var.i(ag6.M0(2131748543, null), false, true);
            b61Var.setOnClickListener(new wo0(this, context, b61Var, j, (byte) 1));
            this.b.addView(b61Var, j0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, pl.M((z2 ? 52 : 0) + 72));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        F();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = kh7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new gf(this, (byte) 16));
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 15), this.H0);
        this.V1 = ahcVar;
        return ahcVar;
    }

    @Override // ly0
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        g06 g06Var = this.P1;
        if (g06Var == null || (inputPeer = this.Q1) == null) {
            return;
        }
        g06Var.a(inputPeer, this.R1, false, true);
    }

    @Override // mz0
    public final CharSequence E0() {
        return ag6.M0(2131744032, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ly0, mz0, v33] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ly0] */
    public v33(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, xx9 xx9Var, w73 w73Var) {
        int i2;
        TLRPC.Chat M0;
        v33 mz0Var = new mz0(context, null, false, false, w73Var);
        mz0Var.O1 = true;
        mz0Var.q1 = 0.126f;
        mz0Var.P1 = null;
        mz0Var.R1 = false;
        long m = uh3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = xx9Var != null && (m >= 0 || ((M0 = kh7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (xx9Var != null) {
            mz0Var.W1 = true;
            b61 b61Var = new b61(w73Var, context, true);
            b61Var.i(ag6.M0(2131748545, null), false, true);
            mz0Var.b.addView(b61Var, j0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            b61Var.setOnClickListener(new s91(mz0Var, xx9Var, b61Var));
            if (z) {
                b61 b61Var2 = new b61(w73Var, context, false);
                b61Var2.setColor(lvb.w0(null, lvb.r7, false));
                b61Var2.d.x(pl.o());
                b61Var2.i(ag6.M0(2131748543, null), false, true);
                mz0Var = this;
                b61Var2.setOnClickListener(new je(this, context, w73Var, i, b61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                mz0Var.b.addView(b61Var2, j0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        mz0Var.j1.setItemAnimator(yd3Var);
        td9 td9Var = mz0Var.j1;
        int i3 = mz0Var.s0;
        if (mz0Var.W1) {
            i2 = pl.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        td9Var.setPadding(i3, 0, i3, i2);
        mz0Var.F();
        mz0Var.R0();
        mz0Var.S1 = groupcallstreamrtmpurl.url;
        mz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mz0Var.T1);
        mz0Var.U1 = spannableStringBuilder;
        cub cubVar = new cub();
        cubVar.a |= 256;
        cubVar.b = 0;
        cubVar.c = spannableStringBuilder.length();
        mz0Var.U1.setSpan(new dub(cubVar, 0), 0, mz0Var.U1.length(), 0);
        mz0Var.V1.O(false);
    }
}
