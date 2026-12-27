// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qnb implements f13 {
    public final /* synthetic */ bob a;

    public qnb(bob bobVar) {
        this.a = bobVar;
    }

    @Override // f13
    public final vh7 D() {
        return null;
    }

    @Override // f13
    public final boolean E() {
        return false;
    }

    @Override // f13
    public final boolean G() {
        return true;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
        bob bobVar = this.a;
        bobVar.L1.documents.remove(document);
        boolean isEmpty = bobVar.L1.documents.isEmpty();
        if (isEmpty) {
            bobVar.dismiss();
        }
        bobVar.m1.f();
        df dfVar = new df(3, bobVar.K0, bobVar.getContext());
        dfVar.r(350L);
        xhd xhdVar = new xhd();
        xhdVar.sticker = q57.d0(document, "").document;
        ConnectionsManager.getInstance(bobVar.a).sendRequest(xhdVar, new wl1((Object) this, isEmpty, (Object) dfVar, (byte) 16));
    }

    @Override // f13
    public final String J(boolean z) {
        return null;
    }

    @Override // f13
    public final boolean L() {
        return true;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final void O(ppa ppaVar) {
        this.a.I0(ppaVar);
    }

    @Override // f13
    public final boolean Q() {
        return false;
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // f13
    public final boolean Z() {
        return false;
    }

    @Override // f13
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).a();
        }
        return 0L;
    }

    @Override // f13
    public final boolean b() {
        ynb ynbVar = this.a.U1;
        return ynbVar != null && ynbVar.b();
    }

    @Override // f13
    public final boolean d() {
        ynb ynbVar = this.a.U1;
        return ynbVar != null && ynbVar.d();
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final boolean g() {
        return this.a.Q1 != null;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // f13
    public final boolean k() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        return this.a.U1 != null;
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        bob bobVar = this.a;
        ynb ynbVar = bobVar.U1;
        if (ynbVar == null) {
            return;
        }
        ynbVar.e(document, str, obj, null, bobVar.b2, z, i, 0);
        bobVar.dismiss();
    }

    @Override // f13
    public final void r(TLRPC.Document document) {
        bob bobVar = this.a;
        bob.C0(bobVar.E1, bobVar.L1, document);
    }

    @Override // f13
    public final boolean s() {
        return false;
    }

    @Override // f13
    public final boolean z() {
        return true;
    }

    @Override // f13
    public final void R() {
    }

    @Override // f13
    public final void T() {
    }

    @Override // f13
    public final void v() {
    }

    @Override // f13
    public final void w() {
    }

    @Override // f13
    public final void B(String str) {
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
    }

    @Override // f13
    public final void W(String str) {
    }

    @Override // f13
    public final void p(String str) {
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
