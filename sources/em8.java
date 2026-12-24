// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_saveDefaultSendAs;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class em8 implements a22 {
    public final /* synthetic */ jn8 a;

    public em8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override // a22
    public final boolean B0() {
        s sVar = this.a.n2;
        return sVar != null && sVar.y();
    }

    @Override // a22
    public final void B1() {
        this.a.D0();
    }

    @Override // a22
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        jn8 jn8Var = this.a;
        if (jn8Var.H2 == null) {
            fm8 fm8Var = new fm8(jn8Var, jn8Var.getContext(), jn8Var.f1, jn8Var.n0.f, jn8Var.f0);
            jn8Var.H2 = fm8Var;
            fm8Var.p(new gm8(jn8Var));
            jn8Var.addView(jn8Var.H2, mgf.e(-1, -1, 83));
        }
        if (jn8Var.H2.getAdapter() != null) {
            jn8Var.H2.setDialogId(jn8Var.f1);
            boolean z3 = jn8Var.s1.f;
            fm8 fm8Var2 = jn8Var.H2;
            if (z3) {
                cf7 adapter = fm8Var2.getAdapter();
                if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                    adapter.A0 = null;
                    adapter.J = null;
                    ArrayList arrayList = adapter.E0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.V;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.X = null;
                    adapter.Y = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.M;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.N;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.Q;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.R;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                cf7 adapter2 = fm8Var2.getAdapter();
                pq7.v1(jn8Var.g2).a2(Long.valueOf(jn8Var.f1));
                TLRPC.Chat N0 = pq7.v1(jn8Var.g2).N0(Long.valueOf(-jn8Var.f1));
                adapter2.getClass();
                adapter2.p0 = N0;
                jn8Var.H2.getAdapter().U(charSequence, jn8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        jn8Var.invalidate();
    }

    @Override // a22
    public final void E0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.W();
        }
    }

    @Override // a22
    public final boolean F0() {
        TLRPC.User a2;
        jn8 jn8Var = this.a;
        return (jn8Var.f1 < 0 || (a2 = pq7.v1(jn8Var.g2).a2(Long.valueOf(jn8Var.f1))) == null || uwc.D(a2) || a2.bot) ? false : true;
    }

    @Override // a22
    public final void H0() {
        this.a.B0();
    }

    @Override // a22
    public final nx1 K() {
        return null;
    }

    @Override // a22
    public final void K0() {
        this.a.requestLayout();
    }

    @Override // a22
    public final boolean Y0() {
        return false;
    }

    @Override // a22
    public final boolean a0() {
        return true;
    }

    @Override // a22
    public final boolean d() {
        return false;
    }

    @Override // a22
    public final int e() {
        return 0;
    }

    @Override // a22
    public final TLRPC.Peer g() {
        fn6 fn6Var;
        lwb lwbVar = this.a.n0;
        if (lwbVar == null || (fn6Var = lwbVar.E0) == null) {
            return null;
        }
        if (fn6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return fn6Var.l();
    }

    @Override // a22
    public final void n1() {
        String str;
        jn8 jn8Var = this.a;
        if (jn8Var.i1) {
            jn8Var.S0();
            return;
        }
        if (jn8Var.A2 == null) {
            xs5 xs5Var = new xs5(9, jn8Var.f0, jn8Var.getContext(), false);
            jn8Var.A2 = xs5Var;
            xs5Var.setVisibility(8);
            jn8Var.addView(jn8Var.A2, mgf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = jn8Var.f1;
        int i = jn8Var.g2;
        if (j >= 0) {
            str = uwc.k(pq7.v1(i).a2(Long.valueOf(jn8Var.f1)), true);
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-jn8Var.f1));
            str = N0 != null ? N0.title : "";
        }
        jn8Var.A2.setText(cn.W2(xo6.a0(null, null, jn8Var.F1.g1 ? 2131743040 : 2131742963, str)));
        jn8Var.A2.c(jn8Var.F1.getAudioVideoButtonContainer());
    }

    @Override // a22
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        jn8 jn8Var = this.a;
        if (jn8Var.k2) {
            cn.h3(new jv(this, j, (byte) 25), 200L);
        } else {
            jn8Var.U(j <= 0);
        }
    }

    @Override // a22
    public final TLRPC.TL_channels_sendAsPeers r() {
        fn6 fn6Var;
        jn8 jn8Var = this.a;
        if (!jn8Var.s1.f) {
            return null;
        }
        lwb lwbVar = jn8Var.n0;
        if (lwbVar != null && (fn6Var = lwbVar.E0) != null) {
            if (fn6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return jn8Var.r3;
    }

    @Override // a22
    public final void t(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // a22
    public final int w0() {
        return this.a.getHeight();
    }

    @Override // a22
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
        jn8 jn8Var = this.a;
        boolean z2 = false;
        if (jn8Var.n2 == null && CameraView.isCameraAllowed()) {
            jn8Var.n2 = new s(jn8Var.getContext(), new mm8(jn8Var), jn8Var.f0, false);
            jn8Var.addView(jn8Var.n2, Math.min(jn8Var.indexOfChild(jn8Var.F1.getRecordCircle()), jn8Var.indexOfChild(jn8Var.F1.G2)), mgf.e(-1, -1, 51));
        }
        s sVar = jn8Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.L();
                return;
            }
            if (i == 1 || i == 3 || i == 4) {
                sVar.H(i, i2, i3, j, j2, z);
                return;
            }
            if (i == 2) {
                z2 = true;
            } else if (i != 5) {
                return;
            }
            sVar.l(z2);
        }
    }

    @Override // a22
    public final TL_stories.StoryItem y0() {
        return this.a.s1.a;
    }

    @Override // a22
    public final boolean z0(long j) {
        jn8 jn8Var = this.a;
        in8 in8Var = jn8Var.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TLMethod_phone_saveDefaultSendAs tLMethod_phone_saveDefaultSendAs = new TLMethod_phone_saveDefaultSendAs();
            tLMethod_phone_saveDefaultSendAs.call = ((TLRPC.TL_messageMediaVideoStream) in8Var.a.media).call;
            tLMethod_phone_saveDefaultSendAs.send_as = pq7.v1(jn8Var.g2).m1(j);
            ConnectionsManager.getInstance(jn8Var.g2).sendRequest(tLMethod_phone_saveDefaultSendAs, null);
            fn6 fn6Var = jn8Var.n0.E0;
            if (fn6Var != null) {
                TLRPC.Peer B1 = pq7.v1(jn8Var.g2).B1(j);
                TLRPC.GroupCall groupCall = fn6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    fn6Var.s.default_send_as = B1;
                }
            }
            jn8Var.b0(true);
            jn8Var.F1.O2(true);
            jn8Var.F1.R(true);
            jn8Var.W0(false);
        }
        return true;
    }

    @Override // a22
    public final void A1() {
    }

    @Override // a22
    public final void C() {
    }

    @Override // a22
    public final void J0() {
    }

    @Override // a22
    public final void M() {
    }

    @Override // a22
    public final void a() {
    }

    @Override // a22
    public final void a1() {
    }

    @Override // a22
    public final void c() {
    }

    @Override // a22
    public final void f0() {
    }

    @Override // a22
    public final void h() {
    }

    @Override // a22
    public final void h0() {
    }

    @Override // a22
    public final void i1() {
    }

    @Override // a22
    public final void k0() {
    }

    @Override // a22
    public final void l1() {
    }

    @Override // a22
    public final void m() {
    }

    @Override // a22
    public final void n() {
    }

    @Override // a22
    public final void w() {
    }

    @Override // a22
    public final void z1() {
    }

    @Override // a22
    public final void W0(CharSequence charSequence) {
    }

    @Override // a22
    public final void i(float f) {
    }

    @Override // a22
    public final void l(boolean z) {
    }

    @Override // a22
    public final void m1(int i) {
    }

    @Override // a22
    public final void v0(int i) {
    }

    @Override // a22
    public final void v1(boolean z) {
    }

    @Override // a22
    public final void x(boolean z) {
    }

    @Override // a22
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }
}
