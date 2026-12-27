// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class al8 implements s12 {
    public final /* synthetic */ fm8 a;

    public al8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // s12
    public final void B0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override // s12
    public final fx1 D() {
        return null;
    }

    @Override // s12
    public final boolean D0() {
        TLRPC.User b2;
        fm8 fm8Var = this.a;
        return (fm8Var.f1 < 0 || (b2 = wp7.w1(fm8Var.g2).b2(Long.valueOf(fm8Var.f1))) == null || nee.D(b2) || b2.bot) ? false : true;
    }

    @Override // s12
    public final void E0() {
        this.a.B0();
    }

    @Override // s12
    public final void G0() {
        this.a.requestLayout();
    }

    @Override // s12
    public final boolean N() {
        return true;
    }

    @Override // s12
    public final boolean U0() {
        return false;
    }

    @Override // s12
    public final boolean d() {
        return false;
    }

    @Override // s12
    public final int e() {
        return 0;
    }

    @Override // s12
    public final TLRPC.Peer f() {
        wm6 wm6Var;
        gvb gvbVar = this.a.n0;
        if (gvbVar == null || (wm6Var = gvbVar.E0) == null) {
            return null;
        }
        if (wm6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return wm6Var.l();
    }

    @Override // s12
    public final void m1() {
        String str;
        fm8 fm8Var = this.a;
        if (fm8Var.i1) {
            fm8Var.S0();
            return;
        }
        if (fm8Var.A2 == null) {
            ms5 ms5Var = new ms5(9, fm8Var.f0, fm8Var.getContext(), false);
            fm8Var.A2 = ms5Var;
            ms5Var.setVisibility(8);
            fm8Var.addView(fm8Var.A2, hyg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = fm8Var.f1;
        int i = fm8Var.g2;
        if (j >= 0) {
            str = nee.k(wp7.w1(i).b2(Long.valueOf(fm8Var.f1)), true);
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-fm8Var.f1));
            str = O0 != null ? O0.title : "";
        }
        fm8Var.A2.setText(an.X2(oo6.a0(null, null, fm8Var.F1.g1 ? 2131743043 : 2131742966, str)));
        fm8Var.A2.c(fm8Var.F1.getAudioVideoButtonContainer());
    }

    @Override // s12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        fm8 fm8Var = this.a;
        if (fm8Var.k2) {
            an.i3(new hv(this, j, (byte) 23), 200L);
        } else {
            fm8Var.U(j <= 0);
        }
    }

    @Override // s12
    public final void o1(int i, int i2, int i3, long j, long j2, boolean z) {
        fm8 fm8Var = this.a;
        boolean z2 = false;
        if (fm8Var.n2 == null && CameraView.isCameraAllowed()) {
            fm8Var.n2 = new s(fm8Var.getContext(), new il8(fm8Var), fm8Var.f0, false);
            fm8Var.addView(fm8Var.n2, Math.min(fm8Var.indexOfChild(fm8Var.F1.getRecordCircle()), fm8Var.indexOfChild(fm8Var.F1.G2)), hyg.e(-1, -1, 51));
        }
        s sVar = fm8Var.n2;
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

    @Override // s12
    public final TLRPC.TL_channels_sendAsPeers p() {
        wm6 wm6Var;
        fm8 fm8Var = this.a;
        if (!fm8Var.s1.f) {
            return null;
        }
        gvb gvbVar = fm8Var.n0;
        if (gvbVar != null && (wm6Var = gvbVar.E0) != null) {
            if (wm6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return fm8Var.r3;
    }

    @Override // s12
    public final int r0() {
        return this.a.getHeight();
    }

    @Override // s12
    public final void s(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // s12
    public final TL_stories.StoryItem v0() {
        return this.a.s1.a;
    }

    @Override // s12
    public final boolean w0(long j) {
        fm8 fm8Var = this.a;
        em8 em8Var = fm8Var.s1;
        TL_stories.StoryItem storyItem = em8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            ifd ifdVar = new ifd();
            ifdVar.call = ((TLRPC.TL_messageMediaVideoStream) em8Var.a.media).call;
            ifdVar.send_as = wp7.w1(fm8Var.g2).n1(j);
            ConnectionsManager.getInstance(fm8Var.g2).sendRequest(ifdVar, null);
            wm6 wm6Var = fm8Var.n0.E0;
            if (wm6Var != null) {
                TLRPC.Peer C1 = wp7.w1(fm8Var.g2).C1(j);
                TLRPC.GroupCall groupCall = wm6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    wm6Var.s.default_send_as = C1;
                }
            }
            fm8Var.b0(true);
            fm8Var.F1.O2(true);
            fm8Var.F1.R(true);
            fm8Var.W0(false);
        }
        return true;
    }

    @Override // s12
    public final boolean y0() {
        s sVar = this.a.n2;
        return sVar != null && sVar.z();
    }

    @Override // s12
    public final void y1() {
        this.a.D0();
    }

    @Override // s12
    public final void z0(CharSequence charSequence, boolean z, boolean z2) {
        fm8 fm8Var = this.a;
        if (fm8Var.H2 == null) {
            bl8 bl8Var = new bl8(fm8Var, fm8Var.getContext(), fm8Var.f1, fm8Var.n0.f, fm8Var.f0);
            fm8Var.H2 = bl8Var;
            bl8Var.p(new cl8(fm8Var));
            fm8Var.addView(fm8Var.H2, hyg.e(-1, -1, 83));
        }
        if (fm8Var.H2.getAdapter() != null) {
            fm8Var.H2.setDialogId(fm8Var.f1);
            boolean z3 = fm8Var.s1.f;
            bl8 bl8Var2 = fm8Var.H2;
            if (z3) {
                ge7 adapter = bl8Var2.getAdapter();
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
                ge7 adapter2 = bl8Var2.getAdapter();
                wp7.w1(fm8Var.g2).b2(Long.valueOf(fm8Var.f1));
                TLRPC.Chat O0 = wp7.w1(fm8Var.g2).O0(Long.valueOf(-fm8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                fm8Var.H2.getAdapter().U(charSequence, fm8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        fm8Var.invalidate();
    }

    @Override // s12
    public final void F0() {
    }

    @Override // s12
    public final void I() {
    }

    @Override // s12
    public final void S() {
    }

    @Override // s12
    public final void W0() {
    }

    @Override // s12
    public final void X() {
    }

    @Override // s12
    public final void Z0() {
    }

    @Override // s12
    public final void a() {
    }

    @Override // s12
    public final void b0() {
    }

    @Override // s12
    public final void c() {
    }

    @Override // s12
    public final void c1() {
    }

    @Override // s12
    public final void g() {
    }

    @Override // s12
    public final void l() {
    }

    @Override // s12
    public final void m() {
    }

    @Override // s12
    public final void p1() {
    }

    @Override // s12
    public final void s1() {
    }

    @Override // s12
    public final void v() {
    }

    @Override // s12
    public final void z() {
    }

    @Override // s12
    public final void J0(CharSequence charSequence) {
    }

    @Override // s12
    public final void d1(int i) {
    }

    @Override // s12
    public final void h(float f) {
    }

    @Override // s12
    public final void k(boolean z) {
    }

    @Override // s12
    public final void l0(int i) {
    }

    @Override // s12
    public final void n1(boolean z) {
    }

    @Override // s12
    public final void x(boolean z) {
    }

    @Override // s12
    public final void I0(View view, CharSequence charSequence, boolean z) {
    }
}
