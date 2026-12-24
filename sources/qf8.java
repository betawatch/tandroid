// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_saveDefaultSendAs;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qf8 implements xz1 {
    public final /* synthetic */ vg8 a;

    public qf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override // xz1
    public final boolean C0() {
        b0a b0aVar;
        r rVar = this.a.k2;
        if (rVar == null || (b0aVar = rVar.S) == null) {
            return false;
        }
        int i = b0aVar.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // xz1
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        vg8 vg8Var = this.a;
        if (vg8Var.E2 == null) {
            rf8 rf8Var = new rf8(vg8Var, vg8Var.getContext(), vg8Var.c1, vg8Var.k0.f, vg8Var.c0);
            vg8Var.E2 = rf8Var;
            rf8Var.p(new sf8(vg8Var));
            vg8Var.addView(vg8Var.E2, n6f.e(-1, -1, 83));
        }
        if (vg8Var.E2.getAdapter() != null) {
            vg8Var.E2.setDialogId(vg8Var.c1);
            boolean z3 = vg8Var.p1.f;
            rf8 rf8Var2 = vg8Var.E2;
            if (z3) {
                b97 adapter = rf8Var2.getAdapter();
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
                b97 adapter2 = rf8Var2.getAdapter();
                pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1));
                TLRPC.Chat M0 = pk7.u1(vg8Var.d2).M0(Long.valueOf(-vg8Var.c1));
                adapter2.getClass();
                adapter2.m0 = M0;
                vg8Var.E2.getAdapter().U(charSequence, vg8Var.C1.getCursorPosition(), null, false, false);
            }
        }
        vg8Var.invalidate();
    }

    @Override // xz1
    public final void E0() {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // xz1
    public final boolean F0() {
        TLRPC.User Z1;
        vg8 vg8Var = this.a;
        return (vg8Var.c1 < 0 || (Z1 = pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1))) == null || moc.D(Z1) || Z1.bot) ? false : true;
    }

    @Override // xz1
    public final void H1() {
        this.a.D0();
    }

    @Override // xz1
    public final ov1 I() {
        return null;
    }

    @Override // xz1
    public final void I0() {
        this.a.B0();
    }

    @Override // xz1
    public final boolean M() {
        return true;
    }

    @Override // xz1
    public final void M0() {
        this.a.requestLayout();
    }

    @Override // xz1
    public final boolean W0() {
        return false;
    }

    @Override // xz1
    public final boolean f() {
        return false;
    }

    @Override // xz1
    public final int g() {
        return 0;
    }

    @Override // xz1
    public final TLRPC.Peer h() {
        eh6 eh6Var;
        qob qobVar = this.a.k0;
        if (qobVar == null || (eh6Var = qobVar.B0) == null) {
            return null;
        }
        if (eh6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return eh6Var.l();
    }

    @Override // xz1
    public final int m0() {
        return this.a.getHeight();
    }

    @Override // xz1
    public final void m1() {
        String str;
        vg8 vg8Var = this.a;
        if (vg8Var.f1) {
            vg8Var.S0();
            return;
        }
        if (vg8Var.x2 == null) {
            jn5 jn5Var = new jn5(9, vg8Var.c0, vg8Var.getContext(), false);
            vg8Var.x2 = jn5Var;
            jn5Var.setVisibility(8);
            vg8Var.addView(vg8Var.x2, n6f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = vg8Var.c1;
        int i = vg8Var.d2;
        if (j >= 0) {
            str = moc.k(pk7.u1(i).Z1(Long.valueOf(vg8Var.c1)), true);
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-vg8Var.c1));
            str = M0 != null ? M0.title : "";
        }
        vg8Var.x2.setText(bm.W2(wi6.a0(null, null, vg8Var.C1.d1 ? 2131743071 : 2131742994, str)));
        vg8Var.x2.c(vg8Var.C1.getAudioVideoButtonContainer());
    }

    @Override // xz1
    public final TL_stories.StoryItem o0() {
        return this.a.p1.a;
    }

    @Override // xz1
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        vg8 vg8Var = this.a;
        if (vg8Var.h2) {
            bm.h3(new hu(this, j, (byte) 25), 200L);
        } else {
            vg8Var.U(j <= 0);
        }
    }

    @Override // xz1
    public final boolean u0(long j) {
        vg8 vg8Var = this.a;
        ug8 ug8Var = vg8Var.p1;
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TLMethod_phone_saveDefaultSendAs tLMethod_phone_saveDefaultSendAs = new TLMethod_phone_saveDefaultSendAs();
            tLMethod_phone_saveDefaultSendAs.call = ((TLRPC.TL_messageMediaVideoStream) ug8Var.a.media).call;
            tLMethod_phone_saveDefaultSendAs.send_as = pk7.u1(vg8Var.d2).l1(j);
            ConnectionsManager.getInstance(vg8Var.d2).sendRequest(tLMethod_phone_saveDefaultSendAs, null);
            eh6 eh6Var = vg8Var.k0.B0;
            if (eh6Var != null) {
                TLRPC.Peer A1 = pk7.u1(vg8Var.d2).A1(j);
                TLRPC.GroupCall groupCall = eh6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    eh6Var.s.default_send_as = A1;
                }
            }
            vg8Var.b0(true);
            vg8Var.C1.G2(true);
            vg8Var.C1.Q(true);
            vg8Var.W0(false);
        }
        return true;
    }

    @Override // xz1
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
        vg8 vg8Var = this.a;
        boolean z2 = false;
        if (vg8Var.k2 == null && CameraView.isCameraAllowed()) {
            vg8Var.k2 = new r(vg8Var.getContext(), new yf8(vg8Var), vg8Var.c0, false);
            vg8Var.addView(vg8Var.k2, Math.min(vg8Var.indexOfChild(vg8Var.C1.getRecordCircle()), vg8Var.indexOfChild(vg8Var.C1.D2)), n6f.e(-1, -1, 51));
        }
        r rVar = vg8Var.k2;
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

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers v() {
        eh6 eh6Var;
        vg8 vg8Var = this.a;
        if (!vg8Var.p1.f) {
            return null;
        }
        qob qobVar = vg8Var.k0;
        if (qobVar != null && (eh6Var = qobVar.B0) != null) {
            if (eh6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return vg8Var.o3;
    }

    @Override // xz1
    public final void x(float f, int i) {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // xz1
    public final void F() {
    }

    @Override // xz1
    public final void J() {
    }

    @Override // xz1
    public final void K0() {
    }

    @Override // xz1
    public final void Q() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void T() {
    }

    @Override // xz1
    public final void c() {
    }

    @Override // xz1
    public final void d() {
    }

    @Override // xz1
    public final void d1() {
    }

    @Override // xz1
    public final void h1() {
    }

    @Override // xz1
    public final void k1() {
    }

    @Override // xz1
    public final void l() {
    }

    @Override // xz1
    public final void p() {
    }

    @Override // xz1
    public final void s() {
    }

    @Override // xz1
    public final void w1() {
    }

    @Override // xz1
    public final void y() {
    }

    @Override // xz1
    public final void z1() {
    }

    @Override // xz1
    public final void A(boolean z) {
    }

    @Override // xz1
    public final void O0(CharSequence charSequence) {
    }

    @Override // xz1
    public final void j0(int i) {
    }

    @Override // xz1
    public final void l1(int i) {
    }

    @Override // xz1
    public final void m(float f) {
    }

    @Override // xz1
    public final void n(boolean z) {
    }

    @Override // xz1
    public final void n1(boolean z) {
    }

    @Override // xz1
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }
}
