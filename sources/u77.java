// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u77 implements zb2 {
    public final /* synthetic */ jr a;

    public u77(jr jrVar) {
        this.a = jrVar;
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // zb2
    public final nh8 J1() {
        return null;
    }

    @Override // zb2
    public final boolean K() {
        return true;
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
        v77 v77Var = (v77) this.a.d;
        if (v77Var.a != 2 || v77Var.d0.d.w == characterStyle || fc2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        b87 b87Var = v77Var.d0;
        e77 e77Var = b87Var.d;
        e77Var.w = uRLSpan;
        e77Var.v = null;
        cv1 cv1Var = b87Var.c;
        if (cv1Var != null && url != null) {
            cv1Var.tb(url, true);
        }
        v77Var.h(fc2Var);
    }

    @Override // zb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // zb2
    public final boolean M() {
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final int N() {
        return 0;
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        return null;
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean Z() {
        return false;
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        v77 v77Var = (v77) this.a.d;
        if (v77Var.a != 2) {
            return null;
        }
        e77 e77Var = v77Var.d0.d;
        if (e77Var.n) {
            return null;
        }
        return e77Var.w;
    }

    @Override // zb2
    public final boolean b() {
        v77 v77Var = (v77) this.a.d;
        if (v77Var.a != 2) {
            return false;
        }
        e77 e77Var = v77Var.d0.d;
        return (e77Var.n || e77Var.i) ? false : true;
    }

    @Override // zb2
    public final boolean c0() {
        return b();
    }

    @Override // zb2
    public final boolean h() {
        return true;
    }

    @Override // zb2
    public final boolean i1() {
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        v77 v77Var = (v77) this.a.d;
        if (v77Var.a != 2 || i != 1) {
            return false;
        }
        e77 e77Var = v77Var.d0.d;
        if (e77Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = e77Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // zb2
    public final zpb l2() {
        return ((v77) this.a.d).e;
    }

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // zb2
    public final String t(long j) {
        return null;
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        return false;
    }

    @Override // zb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Q0() {
    }

    @Override // zb2
    public final void T(a77 a77Var) {
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void Y(int i) {
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void d() {
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
    }

    @Override // zb2
    public final void d2() {
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void g0(String str) {
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void i() {
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k2() {
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
    }

    @Override // zb2
    public final void q() {
    }

    @Override // zb2
    public final void r0() {
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void z1() {
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void K1(String str, String str2) {
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // zb2
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
