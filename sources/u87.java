// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class u87 implements sc2 {
    public final /* synthetic */ ir a;

    public u87(ir irVar) {
        this.a = irVar;
    }

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return true;
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        v87 v87Var = (v87) this.a.d;
        if (v87Var.a != 2 || v87Var.d0.d.w == characterStyle || yc2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        b97 b97Var = v87Var.d0;
        d87 d87Var = b97Var.d;
        d87Var.w = uRLSpan;
        d87Var.v = null;
        ov1 ov1Var = b97Var.c;
        if (ov1Var != null && url != null) {
            ov1Var.ub(url, true);
        }
        v87Var.h(yc2Var);
    }

    @Override // sc2
    public final si8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        v87 v87Var = (v87) this.a.d;
        if (v87Var.a != 2) {
            return null;
        }
        d87 d87Var = v87Var.d0.d;
        if (d87Var.n) {
            return null;
        }
        return d87Var.w;
    }

    @Override // sc2
    public final boolean b() {
        v87 v87Var = (v87) this.a.d;
        if (v87Var.a != 2) {
            return false;
        }
        d87 d87Var = v87Var.d0.d;
        return (d87Var.n || d87Var.i) ? false : true;
    }

    @Override // sc2
    public final boolean d0() {
        return b();
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        v87 v87Var = (v87) this.a.d;
        if (v87Var.a != 2 || i != 1) {
            return false;
        }
        d87 d87Var = v87Var.d0.d;
        if (d87Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = d87Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sc2
    public final hrb p2() {
        return ((v87) this.a.d).e;
    }

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(z77 z77Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
