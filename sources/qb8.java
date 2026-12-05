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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qb8 implements zz1 {
    public final /* synthetic */ wc8 a;

    public qb8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override // zz1
    public final int A0() {
        return this.a.getHeight();
    }

    @Override // zz1
    public final void D1() {
        String str;
        wc8 wc8Var = this.a;
        if (wc8Var.y1) {
            wc8Var.a1();
            return;
        }
        if (wc8Var.Q2 == null) {
            pk5 pk5Var = new pk5(9, wc8Var.v0, wc8Var.getContext(), false);
            wc8Var.Q2 = pk5Var;
            pk5Var.setVisibility(8);
            wc8Var.addView(wc8Var.Q2, j0f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = wc8Var.v1;
        int i = wc8Var.w2;
        if (j >= 0) {
            str = bjc.k(kh7.s1(i).X1(Long.valueOf(wc8Var.v1)), true);
        } else {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-wc8Var.v1));
            str = M0 != null ? M0.title : "";
        }
        wc8Var.Q2.setText(pl.U2(ag6.a0(null, null, wc8Var.V1.d1 ? 2131743190 : 2131743113, str)));
        wc8Var.Q2.c(wc8Var.V1.getAudioVideoButtonContainer());
    }

    @Override // zz1
    public final TL_stories.StoryItem E0() {
        return this.a.I1.a;
    }

    @Override // zz1
    public final boolean F0(long j) {
        wc8 wc8Var = this.a;
        vc8 vc8Var = wc8Var.I1;
        TL_stories.StoryItem storyItem = vc8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) vc8Var.a.media).call;
            savedefaultsendas.send_as = kh7.s1(wc8Var.w2).j1(j);
            ConnectionsManager.getInstance(wc8Var.w2).sendRequest(savedefaultsendas, null);
            ie6 ie6Var = wc8Var.D0.B0;
            if (ie6Var != null) {
                TLRPC.Peer y1 = kh7.s1(wc8Var.w2).y1(j);
                TLRPC.GroupCall groupCall = ie6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    ie6Var.s.default_send_as = y1;
                }
            }
            wc8Var.j0(true);
            wc8Var.V1.F2(true);
            wc8Var.V1.Q(true);
            wc8Var.e1(false);
        }
        return true;
    }

    @Override // zz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        wc8 wc8Var = this.a;
        boolean z2 = false;
        if (wc8Var.D2 == null && CameraView.isCameraAllowed()) {
            wc8Var.D2 = new r(wc8Var.getContext(), new yb8(wc8Var), wc8Var.v0, false);
            wc8Var.addView(wc8Var.D2, Math.min(wc8Var.indexOfChild(wc8Var.V1.getRecordCircle()), wc8Var.indexOfChild(wc8Var.V1.D2)), j0f.e(-1, -1, 51));
        }
        r rVar = wc8Var.D2;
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
    public final boolean G0() {
        xv9 xv9Var;
        r rVar = this.a.D2;
        if (rVar == null || (xv9Var = rVar.S) == null) {
            return false;
        }
        int i = xv9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // zz1
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
        wc8 wc8Var = this.a;
        if (wc8Var.X2 == null) {
            rb8 rb8Var = new rb8(wc8Var, wc8Var.getContext(), wc8Var.v1, wc8Var.D0.f, wc8Var.v0);
            wc8Var.X2 = rb8Var;
            rb8Var.p(new sb8(wc8Var));
            wc8Var.addView(wc8Var.X2, j0f.e(-1, -1, 83));
        }
        if (wc8Var.X2.getAdapter() != null) {
            wc8Var.X2.setDialogId(wc8Var.v1);
            boolean z3 = wc8Var.I1.f;
            rb8 rb8Var2 = wc8Var.X2;
            if (z3) {
                a67 adapter = rb8Var2.getAdapter();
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
                a67 adapter2 = rb8Var2.getAdapter();
                kh7.s1(wc8Var.w2).X1(Long.valueOf(wc8Var.v1));
                TLRPC.Chat M0 = kh7.s1(wc8Var.w2).M0(Long.valueOf(-wc8Var.v1));
                adapter2.getClass();
                adapter2.m0 = M0;
                wc8Var.X2.getAdapter().U(charSequence, wc8Var.V1.getCursorPosition(), null, false, false);
            }
        }
        wc8Var.invalidate();
    }

    @Override // zz1
    public final qv1 J() {
        return null;
    }

    @Override // zz1
    public final void M0() {
        r rVar = this.a.D2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // zz1
    public final void R1() {
        this.a.L0();
    }

    @Override // zz1
    public final boolean S0() {
        TLRPC.User X1;
        wc8 wc8Var = this.a;
        return (wc8Var.v1 < 0 || (X1 = kh7.s1(wc8Var.w2).X1(Long.valueOf(wc8Var.v1))) == null || bjc.D(X1) || X1.bot) ? false : true;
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
    public final boolean i() {
        return false;
    }

    @Override // zz1
    public final int j() {
        return 0;
    }

    @Override // zz1
    public final TLRPC.Peer k() {
        ie6 ie6Var;
        ujb ujbVar = this.a.D0;
        if (ujbVar == null || (ie6Var = ujbVar.B0) == null) {
            return null;
        }
        if (ie6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return ie6Var.l();
    }

    @Override // zz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        wc8 wc8Var = this.a;
        if (wc8Var.A2) {
            pl.f3(new wt(this, j, (byte) 23), 200L);
        } else {
            wc8Var.c0(j <= 0);
        }
    }

    @Override // zz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        ie6 ie6Var;
        wc8 wc8Var = this.a;
        if (!wc8Var.I1.f) {
            return null;
        }
        ujb ujbVar = wc8Var.D0;
        if (ujbVar != null && (ie6Var = ujbVar.B0) != null) {
            if (ie6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return wc8Var.H3;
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
    public final void I1() {
    }

    @Override // zz1
    public final void L() {
    }

    @Override // zz1
    public final void P1() {
    }

    @Override // zz1
    public final void W0() {
    }

    @Override // zz1
    public final void c() {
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
    public final void h1() {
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
    public final void p0() {
    }

    @Override // zz1
    public final void q() {
    }

    @Override // zz1
    public final void v() {
    }

    @Override // zz1
    public final void y1() {
    }

    @Override // zz1
    public final void z0(int i) {
    }

    @Override // zz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }
}
