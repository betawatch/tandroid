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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q98 implements mz1 {
    public final /* synthetic */ xa8 a;

    public q98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override // mz1
    public final void A1() {
        String str;
        xa8 xa8Var = this.a;
        if (xa8Var.u1) {
            xa8Var.Y0();
            return;
        }
        if (xa8Var.M2 == null) {
            mj5 mj5Var = new mj5(9, xa8Var.r0, xa8Var.getContext(), false);
            xa8Var.M2 = mj5Var;
            mj5Var.setVisibility(8);
            xa8Var.addView(xa8Var.M2, uxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = xa8Var.r1;
        int i = xa8Var.s2;
        if (j >= 0) {
            str = ogc.k(fg7.s1(i).X1(Long.valueOf(xa8Var.r1)), true);
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-xa8Var.r1));
            str = M0 != null ? M0.title : "";
        }
        xa8Var.M2.setText(gl.T2(ve6.a0(null, null, xa8Var.R1.d1 ? 2131743241 : 2131743164, str)));
        xa8Var.M2.c(xa8Var.R1.getAudioVideoButtonContainer());
    }

    @Override // mz1
    public final int B0() {
        return this.a.getHeight();
    }

    @Override // mz1
    public final TL_stories.StoryItem C0() {
        return this.a.E1.a;
    }

    @Override // mz1
    public final boolean E0(long j) {
        xa8 xa8Var = this.a;
        wa8 wa8Var = xa8Var.E1;
        TL_stories.StoryItem storyItem = wa8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) wa8Var.a.media).call;
            savedefaultsendas.send_as = fg7.s1(xa8Var.s2).j1(j);
            ConnectionsManager.getInstance(xa8Var.s2).sendRequest(savedefaultsendas, null);
            dd6 dd6Var = xa8Var.z0.B0;
            if (dd6Var != null) {
                TLRPC.Peer y1 = fg7.s1(xa8Var.s2).y1(j);
                TLRPC.GroupCall groupCall = dd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    dd6Var.s.default_send_as = y1;
                }
            }
            xa8Var.h0(true);
            xa8Var.R1.H2(true);
            xa8Var.R1.Q(true);
            xa8Var.c1(false);
        }
        return true;
    }

    @Override // mz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        xa8 xa8Var = this.a;
        boolean z2 = false;
        if (xa8Var.z2 == null && CameraView.isCameraAllowed()) {
            xa8Var.z2 = new r(xa8Var.getContext(), new y98(xa8Var), xa8Var.r0, false);
            xa8Var.addView(xa8Var.z2, Math.min(xa8Var.indexOfChild(xa8Var.R1.getRecordCircle()), xa8Var.indexOfChild(xa8Var.R1.D2)), uxe.e(-1, -1, 51));
        }
        r rVar = xa8Var.z2;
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

    @Override // mz1
    public final boolean G0() {
        bu9 bu9Var;
        r rVar = this.a.z2;
        if (rVar == null || (bu9Var = rVar.S) == null) {
            return false;
        }
        int i = bu9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // mz1
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        xa8 xa8Var = this.a;
        if (xa8Var.T2 == null) {
            r98 r98Var = new r98(xa8Var, xa8Var.getContext(), xa8Var.r1, xa8Var.z0.f, xa8Var.r0);
            xa8Var.T2 = r98Var;
            r98Var.p(new s98(xa8Var));
            xa8Var.addView(xa8Var.T2, uxe.e(-1, -1, 83));
        }
        if (xa8Var.T2.getAdapter() != null) {
            xa8Var.T2.setDialogId(xa8Var.r1);
            boolean z3 = xa8Var.E1.f;
            r98 r98Var2 = xa8Var.T2;
            if (z3) {
                w47 adapter = r98Var2.getAdapter();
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
                w47 adapter2 = r98Var2.getAdapter();
                fg7.s1(xa8Var.s2).X1(Long.valueOf(xa8Var.r1));
                TLRPC.Chat M0 = fg7.s1(xa8Var.s2).M0(Long.valueOf(-xa8Var.r1));
                adapter2.getClass();
                adapter2.m0 = M0;
                xa8Var.T2.getAdapter().U(charSequence, xa8Var.R1.getCursorPosition(), null, false, false);
            }
        }
        xa8Var.invalidate();
    }

    @Override // mz1
    public final void I0() {
        r rVar = this.a.z2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // mz1
    public final dv1 J() {
        return null;
    }

    @Override // mz1
    public final boolean K0() {
        TLRPC.User X1;
        xa8 xa8Var = this.a;
        return (xa8Var.r1 < 0 || (X1 = fg7.s1(xa8Var.s2).X1(Long.valueOf(xa8Var.r1))) == null || ogc.D(X1) || X1.bot) ? false : true;
    }

    @Override // mz1
    public final void O0() {
        this.a.H0();
    }

    @Override // mz1
    public final void R1() {
        this.a.J0();
    }

    @Override // mz1
    public final void Y0() {
        this.a.requestLayout();
    }

    @Override // mz1
    public final boolean b0() {
        return true;
    }

    @Override // mz1
    public final boolean d1() {
        return false;
    }

    @Override // mz1
    public final boolean i() {
        return false;
    }

    @Override // mz1
    public final int j() {
        return 0;
    }

    @Override // mz1
    public final TLRPC.Peer k() {
        dd6 dd6Var;
        nhb nhbVar = this.a.z0;
        if (nhbVar == null || (dd6Var = nhbVar.B0) == null) {
            return null;
        }
        if (dd6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return dd6Var.l();
    }

    @Override // mz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        xa8 xa8Var = this.a;
        if (xa8Var.w2) {
            gl.e3(new ht(this, j, (byte) 23), 200L);
        } else {
            xa8Var.a0(j <= 0);
        }
    }

    @Override // mz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        dd6 dd6Var;
        xa8 xa8Var = this.a;
        if (!xa8Var.E1.f) {
            return null;
        }
        nhb nhbVar = xa8Var.z0;
        if (nhbVar != null && (dd6Var = nhbVar.B0) != null) {
            if (dd6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return xa8Var.D3;
    }

    @Override // mz1
    public final void y(float f, int i) {
        r rVar = this.a.z2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // mz1
    public final void B() {
    }

    @Override // mz1
    public final void C(boolean z) {
    }

    @Override // mz1
    public final void E1(boolean z) {
    }

    @Override // mz1
    public final void G1() {
    }

    @Override // mz1
    public final void H1() {
    }

    @Override // mz1
    public final void I() {
    }

    @Override // mz1
    public final void L() {
    }

    @Override // mz1
    public final void W0() {
    }

    @Override // mz1
    public final void a() {
    }

    @Override // mz1
    public final void c0() {
    }

    @Override // mz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // mz1
    public final void e() {
    }

    @Override // mz1
    public final void e1() {
    }

    @Override // mz1
    public final void f0() {
    }

    @Override // mz1
    public final void j1() {
    }

    @Override // mz1
    public final void n() {
    }

    @Override // mz1
    public final void n0() {
    }

    @Override // mz1
    public final void o(float f) {
    }

    @Override // mz1
    public final void p(boolean z) {
    }

    @Override // mz1
    public final void r() {
    }

    @Override // mz1
    public final void s1() {
    }

    @Override // mz1
    public final void v() {
    }

    @Override // mz1
    public final void v1(int i) {
    }

    @Override // mz1
    public final void z0(int i) {
    }

    @Override // mz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }
}
