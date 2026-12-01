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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r98 implements mz1 {
    public final /* synthetic */ ya8 a;

    public r98(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override // mz1
    public final void A1() {
        String str;
        ya8 ya8Var = this.a;
        if (ya8Var.u1) {
            ya8Var.Y0();
            return;
        }
        if (ya8Var.M2 == null) {
            lj5 lj5Var = new lj5(9, ya8Var.r0, ya8Var.getContext(), false);
            ya8Var.M2 = lj5Var;
            lj5Var.setVisibility(8);
            ya8Var.addView(ya8Var.M2, vxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = ya8Var.r1;
        int i = ya8Var.s2;
        if (j >= 0) {
            str = rgc.k(fg7.s1(i).X1(Long.valueOf(ya8Var.r1)), true);
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-ya8Var.r1));
            str = M0 != null ? M0.title : "";
        }
        ya8Var.M2.setText(gl.T2(ue6.a0(null, null, ya8Var.R1.d1 ? 2131743239 : 2131743162, str)));
        ya8Var.M2.c(ya8Var.R1.getAudioVideoButtonContainer());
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
        ya8 ya8Var = this.a;
        xa8 xa8Var = ya8Var.E1;
        TL_stories.StoryItem storyItem = xa8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) xa8Var.a.media).call;
            savedefaultsendas.send_as = fg7.s1(ya8Var.s2).j1(j);
            ConnectionsManager.getInstance(ya8Var.s2).sendRequest(savedefaultsendas, null);
            cd6 cd6Var = ya8Var.z0.B0;
            if (cd6Var != null) {
                TLRPC.Peer y1 = fg7.s1(ya8Var.s2).y1(j);
                TLRPC.GroupCall groupCall = cd6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    cd6Var.s.default_send_as = y1;
                }
            }
            ya8Var.h0(true);
            ya8Var.R1.I2(true);
            ya8Var.R1.Q(true);
            ya8Var.c1(false);
        }
        return true;
    }

    @Override // mz1
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        ya8 ya8Var = this.a;
        boolean z2 = false;
        if (ya8Var.z2 == null && CameraView.isCameraAllowed()) {
            ya8Var.z2 = new r(ya8Var.getContext(), new z98(ya8Var), ya8Var.r0, false);
            ya8Var.addView(ya8Var.z2, Math.min(ya8Var.indexOfChild(ya8Var.R1.getRecordCircle()), ya8Var.indexOfChild(ya8Var.R1.D2)), vxe.e(-1, -1, 51));
        }
        r rVar = ya8Var.z2;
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
        cu9 cu9Var;
        r rVar = this.a.z2;
        if (rVar == null || (cu9Var = rVar.S) == null) {
            return false;
        }
        int i = cu9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // mz1
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        ya8 ya8Var = this.a;
        if (ya8Var.T2 == null) {
            s98 s98Var = new s98(ya8Var, ya8Var.getContext(), ya8Var.r1, ya8Var.z0.f, ya8Var.r0);
            ya8Var.T2 = s98Var;
            s98Var.p(new t98(ya8Var));
            ya8Var.addView(ya8Var.T2, vxe.e(-1, -1, 83));
        }
        if (ya8Var.T2.getAdapter() != null) {
            ya8Var.T2.setDialogId(ya8Var.r1);
            boolean z3 = ya8Var.E1.f;
            s98 s98Var2 = ya8Var.T2;
            if (z3) {
                v47 adapter = s98Var2.getAdapter();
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
                v47 adapter2 = s98Var2.getAdapter();
                fg7.s1(ya8Var.s2).X1(Long.valueOf(ya8Var.r1));
                TLRPC.Chat M0 = fg7.s1(ya8Var.s2).M0(Long.valueOf(-ya8Var.r1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ya8Var.T2.getAdapter().U(charSequence, ya8Var.R1.getCursorPosition(), null, false, false);
            }
        }
        ya8Var.invalidate();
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
        ya8 ya8Var = this.a;
        return (ya8Var.r1 < 0 || (X1 = fg7.s1(ya8Var.s2).X1(Long.valueOf(ya8Var.r1))) == null || rgc.D(X1) || X1.bot) ? false : true;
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
        cd6 cd6Var;
        ohb ohbVar = this.a.z0;
        if (ohbVar == null || (cd6Var = ohbVar.B0) == null) {
            return null;
        }
        if (cd6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return cd6Var.l();
    }

    @Override // mz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        ya8 ya8Var = this.a;
        if (ya8Var.w2) {
            gl.e3(new ht(this, j, (byte) 23), 200L);
        } else {
            ya8Var.a0(j <= 0);
        }
    }

    @Override // mz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        cd6 cd6Var;
        ya8 ya8Var = this.a;
        if (!ya8Var.E1.f) {
            return null;
        }
        ohb ohbVar = ya8Var.z0;
        if (ohbVar != null && (cd6Var = ohbVar.B0) != null) {
            if (cd6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return ya8Var.D3;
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
    public final void r() {
    }

    @Override // mz1
    public final void s1() {
    }

    @Override // mz1
    public final void v() {
    }

    @Override // mz1
    public final void C(boolean z) {
    }

    @Override // mz1
    public final void E1(boolean z) {
    }

    @Override // mz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // mz1
    public final void o(float f) {
    }

    @Override // mz1
    public final void p(boolean z) {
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
