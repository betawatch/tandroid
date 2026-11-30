// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g78 implements az1 {
    public final /* synthetic */ m88 a;

    public g78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // az1
    public final void B(float f, int i) {
        r rVar = this.a.t2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // az1
    public final void D1() {
        String str;
        m88 m88Var = this.a;
        if (m88Var.o1) {
            m88Var.Y0();
            return;
        }
        if (m88Var.G2 == null) {
            kh5 kh5Var = new kh5(9, m88Var.l0, m88Var.getContext(), false);
            m88Var.G2 = kh5Var;
            kh5Var.setVisibility(8);
            m88Var.addView(m88Var.G2, que.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = m88Var.l1;
        int i = m88Var.m2;
        if (j >= 0) {
            str = cec.k(ce7.s1(i).X1(Long.valueOf(m88Var.l1)), true);
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-m88Var.l1));
            str = M0 != null ? M0.title : "";
        }
        m88Var.G2.setText(gl.T2(sc6.a0(null, null, m88Var.L1.d1 ? 2131743241 : 2131743164, str)));
        m88Var.G2.c(m88Var.L1.getAudioVideoButtonContainer());
    }

    @Override // az1
    public final int E0() {
        return this.a.getHeight();
    }

    @Override // az1
    public final TL_stories.StoryItem F0() {
        return this.a.y1.a;
    }

    @Override // az1
    public final boolean H0(long j) {
        m88 m88Var = this.a;
        l88 l88Var = m88Var.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) l88Var.a.media).call;
            savedefaultsendas.send_as = ce7.s1(m88Var.m2).j1(j);
            ConnectionsManager.getInstance(m88Var.m2).sendRequest(savedefaultsendas, null);
            ab6 ab6Var = m88Var.t0.B0;
            if (ab6Var != null) {
                TLRPC.Peer y1 = ce7.s1(m88Var.m2).y1(j);
                TLRPC.GroupCall groupCall = ab6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    ab6Var.s.default_send_as = y1;
                }
            }
            m88Var.h0(true);
            m88Var.L1.I2(true);
            m88Var.L1.P(true);
            m88Var.c1(false);
        }
        return true;
    }

    @Override // az1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        m88 m88Var = this.a;
        boolean z2 = false;
        if (m88Var.t2 == null && CameraView.isCameraAllowed()) {
            m88Var.t2 = new r(m88Var.getContext(), new o78(m88Var), m88Var.l0, false);
            m88Var.addView(m88Var.t2, Math.min(m88Var.indexOfChild(m88Var.L1.getRecordCircle()), m88Var.indexOfChild(m88Var.L1.D2)), que.e(-1, -1, 51));
        }
        r rVar = m88Var.t2;
        if (rVar != null) {
            if (i == 0) {
                rVar.v();
                return;
            }
            if (i == 1 || i == 3 || i == 4) {
                rVar.u(i, i2, i3, j, j2, z);
                return;
            }
            if (i == 2) {
                z2 = true;
            } else if (i != 5) {
                return;
            }
            rVar.f(z2);
        }
    }

    @Override // az1
    public final boolean L0() {
        sr9 sr9Var;
        r rVar = this.a.t2;
        if (rVar == null || (sr9Var = rVar.S) == null) {
            return false;
        }
        int i = sr9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // az1
    public final ru1 R() {
        return null;
    }

    @Override // az1
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
        m88 m88Var = this.a;
        if (m88Var.N2 == null) {
            h78 h78Var = new h78(m88Var, m88Var.getContext(), m88Var.l1, m88Var.t0.f, m88Var.l0);
            m88Var.N2 = h78Var;
            h78Var.p(new i78(m88Var));
            m88Var.addView(m88Var.N2, que.e(-1, -1, 83));
        }
        if (m88Var.N2.getAdapter() != null) {
            m88Var.N2.setDialogId(m88Var.l1);
            boolean z3 = m88Var.y1.f;
            h78 h78Var2 = m88Var.N2;
            if (z3) {
                v27 adapter = h78Var2.getAdapter();
                if (adapter.k0 == 0 && adapter.v0 == 0 && adapter.u0 == 0 && adapter.F0 == 0) {
                    adapter.x0 = null;
                    adapter.G = null;
                    ArrayList arrayList = adapter.B0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.S;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.U = null;
                    adapter.V = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.J;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.K;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.N;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.O;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                v27 adapter2 = h78Var2.getAdapter();
                ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1));
                TLRPC.Chat M0 = ce7.s1(m88Var.m2).M0(Long.valueOf(-m88Var.l1));
                adapter2.getClass();
                adapter2.m0 = M0;
                m88Var.N2.getAdapter().U(charSequence, m88Var.L1.getCursorPosition(), null, false, false);
            }
        }
        m88Var.invalidate();
    }

    @Override // az1
    public final void S0() {
        r rVar = this.a.t2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // az1
    public final void S1() {
        this.a.J0();
    }

    @Override // az1
    public final boolean T0() {
        TLRPC.User X1;
        m88 m88Var = this.a;
        return (m88Var.l1 < 0 || (X1 = ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1))) == null || cec.D(X1) || X1.bot) ? false : true;
    }

    @Override // az1
    public final void W0() {
        this.a.H0();
    }

    @Override // az1
    public final void Z0() {
        this.a.requestLayout();
    }

    @Override // az1
    public final boolean e0() {
        return true;
    }

    @Override // az1
    public final boolean e1() {
        return false;
    }

    @Override // az1
    public final boolean g() {
        return false;
    }

    @Override // az1
    public final int j() {
        return 0;
    }

    @Override // az1
    public final TLRPC.Peer k() {
        ab6 ab6Var;
        cfb cfbVar = this.a.t0;
        if (cfbVar == null || (ab6Var = cfbVar.B0) == null) {
            return null;
        }
        if (ab6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return ab6Var.l();
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        m88 m88Var = this.a;
        if (m88Var.q2) {
            gl.e3(new jt(this, j, (byte) 23), 200L);
        } else {
            m88Var.a0(j <= 0);
        }
    }

    @Override // az1
    public final TLRPC.TL_channels_sendAsPeers y() {
        ab6 ab6Var;
        m88 m88Var = this.a;
        if (!m88Var.y1.f) {
            return null;
        }
        cfb cfbVar = m88Var.t0;
        if (cfbVar != null && (ab6Var = cfbVar.B0) != null) {
            if (ab6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return m88Var.x3;
    }

    @Override // az1
    public final void B1() {
    }

    @Override // az1
    public final void C() {
    }

    @Override // az1
    public final void J() {
    }

    @Override // az1
    public final void O1() {
    }

    @Override // az1
    public final void P1() {
    }

    @Override // az1
    public final void V() {
    }

    @Override // az1
    public final void X0() {
    }

    @Override // az1
    public final void a() {
    }

    @Override // az1
    public final void e() {
    }

    @Override // az1
    public final void f0() {
    }

    @Override // az1
    public final void g1() {
    }

    @Override // az1
    public final void i0() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void p1() {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void t0() {
    }

    @Override // az1
    public final void w() {
    }

    @Override // az1
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void E1(boolean z) {
    }

    @Override // az1
    public final void d1(CharSequence charSequence) {
    }

    @Override // az1
    public final void o(float f) {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // az1
    public final void z0(int i) {
    }

    @Override // az1
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }
}
