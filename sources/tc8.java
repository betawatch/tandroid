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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tc8 implements e02 {
    public final /* synthetic */ zd8 a;

    public tc8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override // e02
    public final int E0() {
        return this.a.getHeight();
    }

    @Override // e02
    public final wv1 I() {
        return null;
    }

    @Override // e02
    public final TL_stories.StoryItem L0() {
        return this.a.o1.a;
    }

    @Override // e02
    public final boolean M0(long j) {
        zd8 zd8Var = this.a;
        yd8 yd8Var = zd8Var.o1;
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) yd8Var.a.media).call;
            savedefaultsendas.send_as = li7.s1(zd8Var.c2).j1(j);
            ConnectionsManager.getInstance(zd8Var.c2).sendRequest(savedefaultsendas, null);
            rf6 rf6Var = zd8Var.j0.B0;
            if (rf6Var != null) {
                TLRPC.Peer y1 = li7.s1(zd8Var.c2).y1(j);
                TLRPC.GroupCall groupCall = rf6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    rf6Var.s.default_send_as = y1;
                }
            }
            zd8Var.b0(true);
            zd8Var.B1.G2(true);
            zd8Var.B1.Q(true);
            zd8Var.W0(false);
        }
        return true;
    }

    @Override // e02
    public final void P1() {
        String str;
        zd8 zd8Var = this.a;
        if (zd8Var.e1) {
            zd8Var.S0();
            return;
        }
        if (zd8Var.w2 == null) {
            yl5 yl5Var = new yl5(9, zd8Var.b0, zd8Var.getContext(), false);
            zd8Var.w2 = yl5Var;
            yl5Var.setVisibility(8);
            zd8Var.addView(zd8Var.w2, b1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = zd8Var.b1;
        int i = zd8Var.c2;
        if (j >= 0) {
            str = rjc.k(li7.s1(i).X1(Long.valueOf(zd8Var.b1)), true);
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-zd8Var.b1));
            str = M0 != null ? M0.title : "";
        }
        zd8Var.w2.setText(am.V2(jh6.a0(null, null, zd8Var.B1.d1 ? 2131743168 : 2131743091, str)));
        zd8Var.w2.c(zd8Var.B1.getAudioVideoButtonContainer());
    }

    @Override // e02
    public final boolean R0() {
        vw9 vw9Var;
        r rVar = this.a.j2;
        if (rVar == null || (vw9Var = rVar.S) == null) {
            return false;
        }
        int i = vw9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // e02
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
        zd8 zd8Var = this.a;
        boolean z2 = false;
        if (zd8Var.j2 == null && CameraView.isCameraAllowed()) {
            zd8Var.j2 = new r(zd8Var.getContext(), new bd8(zd8Var), zd8Var.b0, false);
            zd8Var.addView(zd8Var.j2, Math.min(zd8Var.indexOfChild(zd8Var.B1.getRecordCircle()), zd8Var.indexOfChild(zd8Var.B1.D2)), b1f.e(-1, -1, 51));
        }
        r rVar = zd8Var.j2;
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

    @Override // e02
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
        zd8 zd8Var = this.a;
        if (zd8Var.D2 == null) {
            uc8 uc8Var = new uc8(zd8Var, zd8Var.getContext(), zd8Var.b1, zd8Var.j0.f, zd8Var.b0);
            zd8Var.D2 = uc8Var;
            uc8Var.p(new vc8(zd8Var));
            zd8Var.addView(zd8Var.D2, b1f.e(-1, -1, 83));
        }
        if (zd8Var.D2.getAdapter() != null) {
            zd8Var.D2.setDialogId(zd8Var.b1);
            boolean z3 = zd8Var.o1.f;
            uc8 uc8Var2 = zd8Var.D2;
            if (z3) {
                y67 adapter = uc8Var2.getAdapter();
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
                y67 adapter2 = uc8Var2.getAdapter();
                li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
                TLRPC.Chat M0 = li7.s1(zd8Var.c2).M0(Long.valueOf(-zd8Var.b1));
                adapter2.getClass();
                adapter2.m0 = M0;
                zd8Var.D2.getAdapter().U(charSequence, zd8Var.B1.getCursorPosition(), null, false, false);
            }
        }
        zd8Var.invalidate();
    }

    @Override // e02
    public final void V0() {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // e02
    public final boolean W0() {
        TLRPC.User X1;
        zd8 zd8Var = this.a;
        return (zd8Var.b1 < 0 || (X1 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1))) == null || rjc.D(X1) || X1.bot) ? false : true;
    }

    @Override // e02
    public final void Z0() {
        this.a.B0();
    }

    @Override // e02
    public final boolean a0() {
        return true;
    }

    @Override // e02
    public final void c1() {
        this.a.requestLayout();
    }

    @Override // e02
    public final void c2() {
        this.a.D0();
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final boolean h1() {
        return false;
    }

    @Override // e02
    public final int i() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer j() {
        rf6 rf6Var;
        ukb ukbVar = this.a.j0;
        if (ukbVar == null || (rf6Var = ukbVar.B0) == null) {
            return null;
        }
        if (rf6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return rf6Var.l();
    }

    @Override // e02
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        zd8 zd8Var = this.a;
        if (zd8Var.g2) {
            am.g3(new gu(this, j, (byte) 23), 200L);
        } else {
            zd8Var.U(j <= 0);
        }
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers w() {
        rf6 rf6Var;
        zd8 zd8Var = this.a;
        if (!zd8Var.o1.f) {
            return null;
        }
        ukb ukbVar = zd8Var.j0;
        if (ukbVar != null && (rf6Var = ukbVar.B0) != null) {
            if (rf6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return zd8Var.n3;
    }

    @Override // e02
    public final void x(float f, int i) {
        r rVar = this.a.j2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // e02
    public final void A() {
    }

    @Override // e02
    public final void B(boolean z) {
    }

    @Override // e02
    public final void C() {
    }

    @Override // e02
    public final void D0(int i) {
    }

    @Override // e02
    public final void E1() {
    }

    @Override // e02
    public final void K() {
    }

    @Override // e02
    public final void O1(int i) {
    }

    @Override // e02
    public final void Q1(boolean z) {
    }

    @Override // e02
    public final void X1() {
    }

    @Override // e02
    public final void Z1() {
    }

    @Override // e02
    public final void a1() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void g1(CharSequence charSequence) {
    }

    @Override // e02
    public final void h0() {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void l1() {
    }

    @Override // e02
    public final void m(float f) {
    }

    @Override // e02
    public final void o(boolean z) {
    }

    @Override // e02
    public final void o0() {
    }

    @Override // e02
    public final void p() {
    }

    @Override // e02
    public final void s() {
    }

    @Override // e02
    public final void t1() {
    }

    @Override // e02
    public final void y0() {
    }

    @Override // e02
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }
}
