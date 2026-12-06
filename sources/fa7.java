// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fa7 implements kd2 {
    public final /* synthetic */ bs a;

    public fa7(bs bsVar) {
        this.a = bsVar;
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return true;
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        ga7 ga7Var = (ga7) this.a.d;
        if (ga7Var.a != 2 || ga7Var.d0.d.w == characterStyle || qd2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        ma7 ma7Var = ga7Var.d0;
        o97 o97Var = ma7Var.d;
        o97Var.w = uRLSpan;
        o97Var.v = null;
        gw1 gw1Var = ma7Var.c;
        if (gw1Var != null && url != null) {
            gw1Var.ub(url, true);
        }
        ga7Var.h(qd2Var);
    }

    @Override // kd2
    public final boolean K1(long j) {
        return false;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        ga7 ga7Var = (ga7) this.a.d;
        if (ga7Var.a != 2) {
            return null;
        }
        o97 o97Var = ga7Var.d0.d;
        if (o97Var.n) {
            return null;
        }
        return o97Var.w;
    }

    @Override // kd2
    public final boolean b() {
        ga7 ga7Var = (ga7) this.a.d;
        if (ga7Var.a != 2) {
            return false;
        }
        o97 o97Var = ga7Var.d0.d;
        return (o97Var.n || o97Var.i) ? false : true;
    }

    @Override // kd2
    public final boolean b0() {
        return b();
    }

    @Override // kd2
    public final boolean f() {
        return true;
    }

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return ((ga7) this.a.d).e;
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        ga7 ga7Var = (ga7) this.a.d;
        if (ga7Var.a != 2 || i != 1) {
            return false;
        }
        o97 o97Var = ga7Var.d0.d;
        if (o97Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = o97Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // kd2
    public final String t(long j) {
        return null;
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // kd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // kd2
    public final void g() {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
