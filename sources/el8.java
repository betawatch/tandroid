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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class el8 implements y12 {
    public final /* synthetic */ jm8 a;

    public el8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override // y12
    public final boolean A0() {
        s sVar = this.a.n2;
        return sVar != null && sVar.z();
    }

    @Override // y12
    public final void A1() {
        this.a.D0();
    }

    @Override // y12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        jm8 jm8Var = this.a;
        if (jm8Var.H2 == null) {
            fl8 fl8Var = new fl8(jm8Var, jm8Var.getContext(), jm8Var.f1, jm8Var.n0.f, jm8Var.f0);
            jm8Var.H2 = fl8Var;
            fl8Var.p(new gl8(jm8Var));
            jm8Var.addView(jm8Var.H2, eff.e(-1, -1, 83));
        }
        if (jm8Var.H2.getAdapter() != null) {
            jm8Var.H2.setDialogId(jm8Var.f1);
            boolean z3 = jm8Var.s1.f;
            fl8 fl8Var2 = jm8Var.H2;
            if (z3) {
                ne7 adapter = fl8Var2.getAdapter();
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
                ne7 adapter2 = fl8Var2.getAdapter();
                cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1));
                TLRPC.Chat O0 = cq7.w1(jm8Var.g2).O0(Long.valueOf(-jm8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                jm8Var.H2.getAdapter().U(charSequence, jm8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        jm8Var.invalidate();
    }

    @Override // y12
    public final void D0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override // y12
    public final boolean E0() {
        TLRPC.User b2;
        jm8 jm8Var = this.a;
        return (jm8Var.f1 < 0 || (b2 = cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1))) == null || lvc.D(b2) || b2.bot) ? false : true;
    }

    @Override // y12
    public final void G0() {
        this.a.B0();
    }

    @Override // y12
    public final void J0() {
        this.a.requestLayout();
    }

    @Override // y12
    public final lx1 K() {
        return null;
    }

    @Override // y12
    public final boolean X0() {
        return false;
    }

    @Override // y12
    public final boolean Z() {
        return true;
    }

    @Override // y12
    public final boolean d() {
        return false;
    }

    @Override // y12
    public final int e() {
        return 0;
    }

    @Override // y12
    public final TLRPC.Peer g() {
        cn6 cn6Var;
        nvb nvbVar = this.a.n0;
        if (nvbVar == null || (cn6Var = nvbVar.E0) == null) {
            return null;
        }
        if (cn6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return cn6Var.l();
    }

    @Override // y12
    public final void m1() {
        String str;
        jm8 jm8Var = this.a;
        if (jm8Var.i1) {
            jm8Var.S0();
            return;
        }
        if (jm8Var.A2 == null) {
            ts5 ts5Var = new ts5(9, jm8Var.f0, jm8Var.getContext(), false);
            jm8Var.A2 = ts5Var;
            ts5Var.setVisibility(8);
            jm8Var.addView(jm8Var.A2, eff.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = jm8Var.f1;
        int i = jm8Var.g2;
        if (j >= 0) {
            str = lvc.k(cq7.w1(i).b2(Long.valueOf(jm8Var.f1)), true);
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-jm8Var.f1));
            str = O0 != null ? O0.title : "";
        }
        jm8Var.A2.setText(cn.W2(uo6.a0(null, null, jm8Var.F1.g1 ? 2131743043 : 2131742966, str)));
        jm8Var.A2.c(jm8Var.F1.getAudioVideoButtonContainer());
    }

    @Override // y12
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        jm8 jm8Var = this.a;
        if (jm8Var.k2) {
            cn.h3(new jv(this, j, (byte) 24), 200L);
        } else {
            jm8Var.U(j <= 0);
        }
    }

    @Override // y12
    public final TLRPC.TL_channels_sendAsPeers r() {
        cn6 cn6Var;
        jm8 jm8Var = this.a;
        if (!jm8Var.s1.f) {
            return null;
        }
        nvb nvbVar = jm8Var.n0;
        if (nvbVar != null && (cn6Var = nvbVar.E0) != null) {
            if (cn6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return jm8Var.r3;
    }

    @Override // y12
    public final void t(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // y12
    public final int v0() {
        return this.a.getHeight();
    }

    @Override // y12
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
        jm8 jm8Var = this.a;
        boolean z2 = false;
        if (jm8Var.n2 == null && CameraView.isCameraAllowed()) {
            jm8Var.n2 = new s(jm8Var.getContext(), new ml8(jm8Var), jm8Var.f0, false);
            jm8Var.addView(jm8Var.n2, Math.min(jm8Var.indexOfChild(jm8Var.F1.getRecordCircle()), jm8Var.indexOfChild(jm8Var.F1.G2)), eff.e(-1, -1, 51));
        }
        s sVar = jm8Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.O();
                return;
            }
            if (i == 1 || i == 3 || i == 4) {
                sVar.K(i, i2, i3, j, j2, z);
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

    @Override // y12
    public final TL_stories.StoryItem x0() {
        return this.a.s1.a;
    }

    @Override // y12
    public final boolean y0(long j) {
        jm8 jm8Var = this.a;
        im8 im8Var = jm8Var.s1;
        TL_stories.StoryItem storyItem = im8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TLMethod_phone_saveDefaultSendAs tLMethod_phone_saveDefaultSendAs = new TLMethod_phone_saveDefaultSendAs();
            tLMethod_phone_saveDefaultSendAs.call = ((TLRPC.TL_messageMediaVideoStream) im8Var.a.media).call;
            tLMethod_phone_saveDefaultSendAs.send_as = cq7.w1(jm8Var.g2).n1(j);
            ConnectionsManager.getInstance(jm8Var.g2).sendRequest(tLMethod_phone_saveDefaultSendAs, null);
            cn6 cn6Var = jm8Var.n0.E0;
            if (cn6Var != null) {
                TLRPC.Peer C1 = cq7.w1(jm8Var.g2).C1(j);
                TLRPC.GroupCall groupCall = cn6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    cn6Var.s.default_send_as = C1;
                }
            }
            jm8Var.b0(true);
            jm8Var.F1.P2(true);
            jm8Var.F1.R(true);
            jm8Var.W0(false);
        }
        return true;
    }

    @Override // y12
    public final void C() {
    }

    @Override // y12
    public final void I0() {
    }

    @Override // y12
    public final void M() {
    }

    @Override // y12
    public final void Z0() {
    }

    @Override // y12
    public final void a() {
    }

    @Override // y12
    public final void c() {
    }

    @Override // y12
    public final void e0() {
    }

    @Override // y12
    public final void g0() {
    }

    @Override // y12
    public final void h() {
    }

    @Override // y12
    public final void h1() {
    }

    @Override // y12
    public final void j0() {
    }

    @Override // y12
    public final void k1() {
    }

    @Override // y12
    public final void m() {
    }

    @Override // y12
    public final void n() {
    }

    @Override // y12
    public final void w() {
    }

    @Override // y12
    public final void y1() {
    }

    @Override // y12
    public final void z1() {
    }

    @Override // y12
    public final void V0(CharSequence charSequence) {
    }

    @Override // y12
    public final void i(float f) {
    }

    @Override // y12
    public final void l(boolean z) {
    }

    @Override // y12
    public final void l1(int i) {
    }

    @Override // y12
    public final void u0(int i) {
    }

    @Override // y12
    public final void u1(boolean z) {
    }

    @Override // y12
    public final void x(boolean z) {
    }

    @Override // y12
    public final void M0(View view, CharSequence charSequence, boolean z) {
    }
}
