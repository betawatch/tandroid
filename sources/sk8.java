// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sk8 implements c12 {
    public final /* synthetic */ xl8 a;

    public sk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // c12
    public final boolean A0() {
        s sVar = this.a.n2;
        return sVar != null && sVar.y();
    }

    @Override // c12
    public final void B1() {
        this.a.D0();
    }

    @Override // c12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        xl8 xl8Var = this.a;
        if (xl8Var.H2 == null) {
            tk8 tk8Var = new tk8(xl8Var, xl8Var.getContext(), xl8Var.f1, xl8Var.n0.f, xl8Var.f0);
            xl8Var.H2 = tk8Var;
            tk8Var.p(new uk8(xl8Var));
            xl8Var.addView(xl8Var.H2, zdf.e(-1, -1, 83));
        }
        if (xl8Var.H2.getAdapter() != null) {
            xl8Var.H2.setDialogId(xl8Var.f1);
            boolean z3 = xl8Var.s1.f;
            tk8 tk8Var2 = xl8Var.H2;
            if (z3) {
                pd7 adapter = tk8Var2.getAdapter();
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
                pd7 adapter2 = tk8Var2.getAdapter();
                ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1));
                TLRPC.Chat M0 = ep7.s1(xl8Var.g2).M0(Long.valueOf(-xl8Var.f1));
                adapter2.getClass();
                adapter2.p0 = M0;
                xl8Var.H2.getAdapter().U(charSequence, xl8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        xl8Var.invalidate();
    }

    @Override // c12
    public final void E0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.W();
        }
    }

    @Override // c12
    public final ow1 F() {
        return null;
    }

    @Override // c12
    public final boolean F0() {
        TLRPC.User X1;
        xl8 xl8Var = this.a;
        return (xl8Var.f1 < 0 || (X1 = ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1))) == null || muc.D(X1) || X1.bot) ? false : true;
    }

    @Override // c12
    public final void G0() {
        this.a.B0();
    }

    @Override // c12
    public final void K0() {
        this.a.requestLayout();
    }

    @Override // c12
    public final boolean N() {
        return true;
    }

    @Override // c12
    public final boolean X0() {
        return false;
    }

    @Override // c12
    public final boolean d() {
        return false;
    }

    @Override // c12
    public final int e() {
        return 0;
    }

    @Override // c12
    public final TLRPC.Peer f() {
        wl6 wl6Var;
        kub kubVar = this.a.n0;
        if (kubVar == null || (wl6Var = kubVar.E0) == null) {
            return null;
        }
        if (wl6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return wl6Var.l();
    }

    @Override // c12
    public final void n1() {
        String str;
        xl8 xl8Var = this.a;
        if (xl8Var.i1) {
            xl8Var.S0();
            return;
        }
        if (xl8Var.A2 == null) {
            qr5 qr5Var = new qr5(9, xl8Var.f0, xl8Var.getContext(), false);
            xl8Var.A2 = qr5Var;
            qr5Var.setVisibility(8);
            xl8Var.addView(xl8Var.A2, zdf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = xl8Var.f1;
        int i = xl8Var.g2;
        if (j >= 0) {
            str = muc.k(ep7.s1(i).X1(Long.valueOf(xl8Var.f1)), true);
        } else {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-xl8Var.f1));
            str = M0 != null ? M0.title : "";
        }
        xl8Var.A2.setText(cm.V2(on6.a0(null, null, xl8Var.F1.g1 ? 2131743116 : 2131743039, str)));
        xl8Var.A2.c(xl8Var.F1.getAudioVideoButtonContainer());
    }

    @Override // c12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        xl8 xl8Var = this.a;
        if (xl8Var.k2) {
            cm.g3(new ju(this, j, (byte) 25), 200L);
        } else {
            xl8Var.U(j <= 0);
        }
    }

    @Override // c12
    public final TLRPC.TL_channels_sendAsPeers q() {
        wl6 wl6Var;
        xl8 xl8Var = this.a;
        if (!xl8Var.s1.f) {
            return null;
        }
        kub kubVar = xl8Var.n0;
        if (kubVar != null && (wl6Var = kubVar.E0) != null) {
            if (wl6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return xl8Var.r3;
    }

    @Override // c12
    public final void s(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // c12
    public final int w0() {
        return this.a.getHeight();
    }

    @Override // c12
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
        xl8 xl8Var = this.a;
        boolean z2 = false;
        if (xl8Var.n2 == null && CameraView.isCameraAllowed()) {
            xl8Var.n2 = new s(xl8Var.getContext(), new al8(xl8Var), xl8Var.f0, false);
            xl8Var.addView(xl8Var.n2, Math.min(xl8Var.indexOfChild(xl8Var.F1.getRecordCircle()), xl8Var.indexOfChild(xl8Var.F1.G2)), zdf.e(-1, -1, 51));
        }
        s sVar = xl8Var.n2;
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

    @Override // c12
    public final TL_stories.StoryItem x0() {
        return this.a.s1.a;
    }

    @Override // c12
    public final boolean z0(long j) {
        xl8 xl8Var = this.a;
        wl8 wl8Var = xl8Var.s1;
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) wl8Var.a.media).call;
            savedefaultsendas.send_as = ep7.s1(xl8Var.g2).j1(j);
            ConnectionsManager.getInstance(xl8Var.g2).sendRequest(savedefaultsendas, null);
            wl6 wl6Var = xl8Var.n0.E0;
            if (wl6Var != null) {
                TLRPC.Peer y1 = ep7.s1(xl8Var.g2).y1(j);
                TLRPC.GroupCall groupCall = wl6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    wl6Var.s.default_send_as = y1;
                }
            }
            xl8Var.b0(true);
            xl8Var.F1.I2(true);
            xl8Var.F1.P(true);
            xl8Var.W0(false);
        }
        return true;
    }

    @Override // c12
    public final void A1() {
    }

    @Override // c12
    public final void C() {
    }

    @Override // c12
    public final void J0() {
    }

    @Override // c12
    public final void M() {
    }

    @Override // c12
    public final void O() {
    }

    @Override // c12
    public final void Z0() {
    }

    @Override // c12
    public final void a() {
    }

    @Override // c12
    public final void b0() {
    }

    @Override // c12
    public final void c() {
    }

    @Override // c12
    public final void c1() {
    }

    @Override // c12
    public final void d1() {
    }

    @Override // c12
    public final void g() {
    }

    @Override // c12
    public final void i0() {
    }

    @Override // c12
    public final void l() {
    }

    @Override // c12
    public final void n() {
    }

    @Override // c12
    public final void w() {
    }

    @Override // c12
    public final void x1() {
    }

    @Override // c12
    public final void V0(CharSequence charSequence) {
    }

    @Override // c12
    public final void h(float f) {
    }

    @Override // c12
    public final void j(boolean z) {
    }

    @Override // c12
    public final void m1(int i) {
    }

    @Override // c12
    public final void o1(boolean z) {
    }

    @Override // c12
    public final void s0(int i) {
    }

    @Override // c12
    public final void x(boolean z) {
    }

    @Override // c12
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }
}
