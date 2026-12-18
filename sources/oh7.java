// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oh7 implements ve2 {
    public final /* synthetic */ ks a;

    public oh7(ks ksVar) {
        this.a = ksVar;
    }

    @Override // ve2
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // ve2
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // ve2
    public final qt8 H1() {
        return null;
    }

    @Override // ve2
    public final boolean I() {
        return true;
    }

    @Override // ve2
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        ph7 ph7Var = (ph7) this.a.d;
        if (ph7Var.a != 2 || ph7Var.g0.d.w == characterStyle || bf2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        vh7 vh7Var = ph7Var.g0;
        yg7 yg7Var = vh7Var.d;
        yg7Var.w = uRLSpan;
        yg7Var.v = null;
        zw1 zw1Var = vh7Var.c;
        if (zw1Var != null && url != null) {
            zw1Var.yb(url, true);
        }
        ph7Var.h(bf2Var);
    }

    @Override // ve2
    public final boolean K() {
        return false;
    }

    @Override // ve2
    public final boolean K1(long j) {
        return false;
    }

    @Override // ve2
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override // ve2
    public final int P() {
        return 0;
    }

    @Override // ve2
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override // ve2
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override // ve2
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // ve2
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override // ve2
    public final jx1 T() {
        return null;
    }

    @Override // ve2
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override // ve2
    public final boolean Z() {
        return false;
    }

    @Override // ve2
    public final CharacterStyle a0(bf2 bf2Var) {
        ph7 ph7Var = (ph7) this.a.d;
        if (ph7Var.a != 2) {
            return null;
        }
        yg7 yg7Var = ph7Var.g0.d;
        if (yg7Var.n) {
            return null;
        }
        return yg7Var.w;
    }

    @Override // ve2
    public final boolean b() {
        ph7 ph7Var = (ph7) this.a.d;
        if (ph7Var.a != 2) {
            return false;
        }
        yg7 yg7Var = ph7Var.g0.d;
        return (yg7Var.n || yg7Var.i) ? false : true;
    }

    @Override // ve2
    public final boolean b2(int i) {
        return false;
    }

    @Override // ve2
    public final boolean c0() {
        return b();
    }

    @Override // ve2
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override // ve2
    public final l4c e2() {
        return ((ph7) this.a.d).e;
    }

    @Override // ve2
    public final boolean h1() {
        return false;
    }

    @Override // ve2
    public final boolean i() {
        return true;
    }

    @Override // ve2
    public final /* synthetic */ boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override // ve2
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override // ve2
    public final boolean j1(bf2 bf2Var, int i) {
        ph7 ph7Var = (ph7) this.a.d;
        if (ph7Var.a != 2 || i != 1) {
            return false;
        }
        yg7 yg7Var = ph7Var.g0.d;
        if (yg7Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = yg7Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // ve2
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // ve2
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // ve2
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override // ve2
    public final String t(long j) {
        return null;
    }

    @Override // ve2
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override // ve2
    public final boolean u1() {
        return false;
    }

    @Override // ve2
    public final int v0() {
        return 0;
    }

    @Override // ve2
    public final boolean y0(long j) {
        return false;
    }

    @Override // ve2
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override // ve2
    public final void S0() {
    }

    @Override // ve2
    public final void X1() {
    }

    @Override // ve2
    public final void d2() {
    }

    @Override // ve2
    public final void k() {
    }

    @Override // ve2
    public final void p0() {
    }

    @Override // ve2
    public final void r() {
    }

    @Override // ve2
    public final void y1() {
    }

    @Override // ve2
    public final void D0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void E(bf2 bf2Var) {
    }

    @Override // ve2
    public final void E1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void G1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void L0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void M1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Q(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Q0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void S(bf2 bf2Var) {
    }

    @Override // ve2
    public final void T0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void U(ug7 ug7Var) {
    }

    @Override // ve2
    public final void W0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Y(int i) {
    }

    @Override // ve2
    public final void Y0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void Y1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void d0(ug7 ug7Var) {
    }

    @Override // ve2
    public final void e0(String str) {
    }

    @Override // ve2
    public final void f2(bf2 bf2Var) {
    }

    @Override // ve2
    public final void g1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void h0(bf2 bf2Var) {
    }

    @Override // ve2
    public final void l1(rg7 rg7Var) {
    }

    @Override // ve2
    public final void m(bf2 bf2Var) {
    }

    @Override // ve2
    public final void t1(bf2 bf2Var) {
    }

    @Override // ve2
    public final void z(bf2 bf2Var) {
    }

    @Override // ve2
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override // ve2
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ve2
    public final void J1(String str, String str2) {
    }

    @Override // ve2
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ve2
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // ve2
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override // ve2
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override // ve2
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ve2
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override // ve2
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override // ve2
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override // ve2
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override // ve2
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ve2
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override // ve2
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void W1(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override // ve2
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override // ve2
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override // ve2
    public final void v(bf2 bf2Var, float f, float f2) {
    }

    @Override // ve2
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // ve2
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
    }

    @Override // ve2
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // ve2
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // ve2
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
    }

    @Override // ve2
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // ve2
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ve2
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // ve2
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
