// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s67 implements yb2 {
    public final /* synthetic */ jr a;

    public s67(jr jrVar) {
        this.a = jrVar;
    }

    @Override // yb2
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override // yb2
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // yb2
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // yb2
    public final fg8 J1() {
        return null;
    }

    @Override // yb2
    public final boolean K() {
        return true;
    }

    @Override // yb2
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
        t67 t67Var = (t67) this.a.d;
        if (t67Var.a != 2 || t67Var.d0.d.w == characterStyle || ec2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        z67 z67Var = t67Var.d0;
        c67 c67Var = z67Var.d;
        c67Var.w = uRLSpan;
        c67Var.v = null;
        cv1 cv1Var = z67Var.c;
        if (cv1Var != null && url != null) {
            cv1Var.tb(url, true);
        }
        t67Var.h(ec2Var);
    }

    @Override // yb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // yb2
    public final boolean M() {
        return false;
    }

    @Override // yb2
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override // yb2
    public final int N() {
        return 0;
    }

    @Override // yb2
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override // yb2
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // yb2
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override // yb2
    public final lv1 S() {
        return null;
    }

    @Override // yb2
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override // yb2
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override // yb2
    public final boolean Z() {
        return false;
    }

    @Override // yb2
    public final CharacterStyle a0(ec2 ec2Var) {
        t67 t67Var = (t67) this.a.d;
        if (t67Var.a != 2) {
            return null;
        }
        c67 c67Var = t67Var.d0.d;
        if (c67Var.n) {
            return null;
        }
        return c67Var.w;
    }

    @Override // yb2
    public final boolean b() {
        t67 t67Var = (t67) this.a.d;
        if (t67Var.a != 2) {
            return false;
        }
        c67 c67Var = t67Var.d0.d;
        return (c67Var.n || c67Var.i) ? false : true;
    }

    @Override // yb2
    public final boolean c0() {
        return b();
    }

    @Override // yb2
    public final boolean h() {
        return true;
    }

    @Override // yb2
    public final boolean i1() {
        return false;
    }

    @Override // yb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // yb2
    public final /* synthetic */ boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override // yb2
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override // yb2
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override // yb2
    public final boolean k1(ec2 ec2Var, int i) {
        t67 t67Var = (t67) this.a.d;
        if (t67Var.a != 2 || i != 1) {
            return false;
        }
        c67 c67Var = t67Var.d0.d;
        if (c67Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = c67Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // yb2
    public final rob l2() {
        return ((t67) this.a.d).e;
    }

    @Override // yb2
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // yb2
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // yb2
    public final String u(long j) {
        return null;
    }

    @Override // yb2
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override // yb2
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override // yb2
    public final boolean w1() {
        return false;
    }

    @Override // yb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // yb2
    public final void Q0() {
    }

    @Override // yb2
    public final void d() {
    }

    @Override // yb2
    public final void d2() {
    }

    @Override // yb2
    public final void i() {
    }

    @Override // yb2
    public final void k2() {
    }

    @Override // yb2
    public final void r() {
    }

    @Override // yb2
    public final void r0() {
    }

    @Override // yb2
    public final void z1() {
    }

    @Override // yb2
    public final void A(ec2 ec2Var) {
    }

    @Override // yb2
    public final void C0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void G(ec2 ec2Var) {
    }

    @Override // yb2
    public final void G1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void I1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void J0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void O(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Q(ec2 ec2Var) {
    }

    @Override // yb2
    public final void T(y57 y57Var) {
    }

    @Override // yb2
    public final void U0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Y(int i) {
    }

    @Override // yb2
    public final void Y0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void a1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void d0(y57 y57Var) {
    }

    @Override // yb2
    public final void e2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void g0(String str) {
    }

    @Override // yb2
    public final void h1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void j0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void l(ec2 ec2Var) {
    }

    @Override // yb2
    public final void m2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void n1(v57 v57Var) {
    }

    @Override // yb2
    public final void v1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void K1(String str, String str2) {
    }

    @Override // yb2
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override // yb2
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // yb2
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // yb2
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override // yb2
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override // yb2
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override // yb2
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override // yb2
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // yb2
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override // yb2
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void a2(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override // yb2
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void v(ec2 ec2Var, float f, float f2) {
    }

    @Override // yb2
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // yb2
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // yb2
    public final void q0(ec2 ec2Var, float f, float f2, boolean z) {
    }

    @Override // yb2
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // yb2
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
    }

    @Override // yb2
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // yb2
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // yb2
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // yb2
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
