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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ha8 implements zz1 {
    public final /* synthetic */ ob8 a;

    public ha8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // zz1
    public final int D0() {
        return this.a.getHeight();
    }

    @Override // zz1
    public final void D1() {
        String str;
        ob8 ob8Var = this.a;
        if (ob8Var.y1) {
            ob8Var.a1();
            return;
        }
        if (ob8Var.Q2 == null) {
            gk5 gk5Var = new gk5(9, ob8Var.v0, ob8Var.getContext(), false);
            ob8Var.Q2 = gk5Var;
            gk5Var.setVisibility(8);
            ob8Var.addView(ob8Var.Q2, tye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = ob8Var.v1;
        int i = ob8Var.w2;
        if (j >= 0) {
            str = mhc.k(zg7.s1(i).X1(Long.valueOf(ob8Var.v1)), true);
        } else {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-ob8Var.v1));
            str = M0 != null ? M0.title : "";
        }
        ob8Var.Q2.setText(ol.T2(pf6.a0(null, null, ob8Var.V1.d1 ? 2131743235 : 2131743158, str)));
        ob8Var.Q2.c(ob8Var.V1.getAudioVideoButtonContainer());
    }

    @Override // zz1
    public final TL_stories.StoryItem E0() {
        return this.a.I1.a;
    }

    @Override // zz1
    public final boolean F0(long j) {
        ob8 ob8Var = this.a;
        nb8 nb8Var = ob8Var.I1;
        TL_stories.StoryItem storyItem = nb8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) nb8Var.a.media).call;
            savedefaultsendas.send_as = zg7.s1(ob8Var.w2).j1(j);
            ConnectionsManager.getInstance(ob8Var.w2).sendRequest(savedefaultsendas, null);
            xd6 xd6Var = ob8Var.D0.B0;
            if (xd6Var != null) {
                TLRPC.Peer y1 = zg7.s1(ob8Var.w2).y1(j);
                TLRPC.GroupCall groupCall = xd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    xd6Var.s.default_send_as = y1;
                }
            }
            ob8Var.j0(true);
            ob8Var.V1.H2(true);
            ob8Var.V1.Q(true);
            ob8Var.e1(false);
        }
        return true;
    }

    @Override // zz1
    public final boolean H0() {
        su9 su9Var;
        r rVar = this.a.D2;
        if (rVar == null || (su9Var = rVar.S) == null) {
            return false;
        }
        int i = su9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // zz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
        ob8 ob8Var = this.a;
        boolean z2 = false;
        if (ob8Var.D2 == null && CameraView.isCameraAllowed()) {
            ob8Var.D2 = new r(ob8Var.getContext(), new pa8(ob8Var), ob8Var.v0, false);
            ob8Var.addView(ob8Var.D2, Math.min(ob8Var.indexOfChild(ob8Var.V1.getRecordCircle()), ob8Var.indexOfChild(ob8Var.V1.D2)), tye.e(-1, -1, 51));
        }
        r rVar = ob8Var.D2;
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

    @Override // zz1
    public final qv1 J() {
        return null;
    }

    @Override // zz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        ob8 ob8Var = this.a;
        if (ob8Var.X2 == null) {
            ia8 ia8Var = new ia8(ob8Var, ob8Var.getContext(), ob8Var.v1, ob8Var.D0.f, ob8Var.v0);
            ob8Var.X2 = ia8Var;
            ia8Var.p(new ja8(ob8Var));
            ob8Var.addView(ob8Var.X2, tye.e(-1, -1, 83));
        }
        if (ob8Var.X2.getAdapter() != null) {
            ob8Var.X2.setDialogId(ob8Var.v1);
            boolean z3 = ob8Var.I1.f;
            ia8 ia8Var2 = ob8Var.X2;
            if (z3) {
                p57 adapter = ia8Var2.getAdapter();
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
                p57 adapter2 = ia8Var2.getAdapter();
                zg7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1));
                TLRPC.Chat M0 = zg7.s1(ob8Var.w2).M0(Long.valueOf(-ob8Var.v1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ob8Var.X2.getAdapter().U(charSequence, ob8Var.V1.getCursorPosition(), null, false, false);
            }
        }
        ob8Var.invalidate();
    }

    @Override // zz1
    public final void R0() {
        r rVar = this.a.D2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // zz1
    public final boolean S0() {
        TLRPC.User X1;
        ob8 ob8Var = this.a;
        return (ob8Var.v1 < 0 || (X1 = zg7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1))) == null || mhc.D(X1) || X1.bot) ? false : true;
    }

    @Override // zz1
    public final void S1() {
        this.a.L0();
    }

    @Override // zz1
    public final void V0() {
        this.a.J0();
    }

    @Override // zz1
    public final void Y0() {
        this.a.requestLayout();
    }

    @Override // zz1
    public final boolean b0() {
        return true;
    }

    @Override // zz1
    public final boolean d1() {
        return false;
    }

    @Override // zz1
    public final boolean f() {
        return false;
    }

    @Override // zz1
    public final int j() {
        return 0;
    }

    @Override // zz1
    public final TLRPC.Peer k() {
        xd6 xd6Var;
        hib hibVar = this.a.D0;
        if (hibVar == null || (xd6Var = hibVar.B0) == null) {
            return null;
        }
        if (xd6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return xd6Var.l();
    }

    @Override // zz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        ob8 ob8Var = this.a;
        if (ob8Var.A2) {
            ol.e3(new vt(this, j, (byte) 23), 200L);
        } else {
            ob8Var.c0(j <= 0);
        }
    }

    @Override // zz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        xd6 xd6Var;
        ob8 ob8Var = this.a;
        if (!ob8Var.I1.f) {
            return null;
        }
        hib hibVar = ob8Var.D0;
        if (hibVar != null && (xd6Var = hibVar.B0) != null) {
            if (xd6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return ob8Var.H3;
    }

    @Override // zz1
    public final void y(float f, int i) {
        r rVar = this.a.D2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void B1() {
    }

    @Override // zz1
    public final void C(boolean z) {
    }

    @Override // zz1
    public final void C1(int i) {
    }

    @Override // zz1
    public final void E1(boolean z) {
    }

    @Override // zz1
    public final void I() {
    }

    @Override // zz1
    public final void O1() {
    }

    @Override // zz1
    public final void P1() {
    }

    @Override // zz1
    public final void R() {
    }

    @Override // zz1
    public final void W0() {
    }

    @Override // zz1
    public final void a() {
    }

    @Override // zz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // zz1
    public final void e() {
    }

    @Override // zz1
    public final void e0() {
    }

    @Override // zz1
    public final void e1() {
    }

    @Override // zz1
    public final void f0() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // zz1
    public final void n(float f) {
    }

    @Override // zz1
    public final void o(boolean z) {
    }

    @Override // zz1
    public final void o1() {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q() {
    }

    @Override // zz1
    public final void t() {
    }

    @Override // zz1
    public final void z0(int i) {
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }
}
