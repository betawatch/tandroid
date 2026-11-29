// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m77 implements vc2 {
    public final /* synthetic */ js a;

    public m77(js jsVar) {
        this.a = jsVar;
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return true;
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
        n77 n77Var = (n77) this.a.d;
        if (n77Var.a != 2 || n77Var.d0.d.w == characterStyle || bd2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        t77 t77Var = n77Var.d0;
        w67 w67Var = t77Var.d;
        w67Var.w = uRLSpan;
        w67Var.v = null;
        zv1 zv1Var = t77Var.c;
        if (zv1Var != null && url != null) {
            zv1Var.ub(url, true);
        }
        n77Var.h(bd2Var);
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        n77 n77Var = (n77) this.a.d;
        if (n77Var.a != 2) {
            return null;
        }
        w67 w67Var = n77Var.d0.d;
        if (w67Var.n) {
            return null;
        }
        return w67Var.w;
    }

    @Override // vc2
    public final boolean b() {
        n77 n77Var = (n77) this.a.d;
        if (n77Var.a != 2) {
            return false;
        }
        w67 w67Var = n77Var.d0.d;
        return (w67Var.n || w67Var.i) ? false : true;
    }

    @Override // vc2
    public final boolean c0() {
        return b();
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        n77 n77Var = (n77) this.a.d;
        if (n77Var.a != 2 || i != 1) {
            return false;
        }
        w67 w67Var = n77Var.d0.d;
        if (w67Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = w67Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // vc2
    public final dpb l2() {
        return ((n77) this.a.d).e;
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
