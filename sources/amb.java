// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class amb implements l03 {
    public final /* synthetic */ lmb a;

    public amb(lmb lmbVar) {
        this.a = lmbVar;
    }

    @Override // l03
    public final ug7 B() {
        return null;
    }

    @Override // l03
    public final boolean D() {
        return false;
    }

    @Override // l03
    public final boolean F() {
        return true;
    }

    @Override // l03
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final void H(TLRPC.Document document) {
        lmb lmbVar = this.a;
        lmbVar.L1.documents.remove(document);
        boolean isEmpty = lmbVar.L1.documents.isEmpty();
        if (isEmpty) {
            lmbVar.dismiss();
        }
        lmbVar.m1.f();
        ee eeVar = new ee(3, lmbVar.K0, lmbVar.getContext());
        eeVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = l47.c0(document, "").document;
        ConnectionsManager.getInstance(lmbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new el1((Object) this, isEmpty, (Object) eeVar, (byte) 15));
    }

    @Override // l03
    public final String I(boolean z) {
        return null;
    }

    @Override // l03
    public final boolean K() {
        return true;
    }

    @Override // l03
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l03
    public final void O(goa goaVar) {
        this.a.H0(goaVar);
    }

    @Override // l03
    public final boolean Q() {
        return false;
    }

    @Override // l03
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final Boolean W(TLRPC.Document document) {
        return null;
    }

    @Override // l03
    public final boolean X() {
        return false;
    }

    @Override // l03
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof zw1) {
            return ((zw1) eVar).a();
        }
        return 0L;
    }

    @Override // l03
    public final boolean b() {
        imb imbVar = this.a.U1;
        return imbVar != null && imbVar.b();
    }

    @Override // l03
    public final boolean d() {
        imb imbVar = this.a.U1;
        return imbVar != null && imbVar.d();
    }

    @Override // l03
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l03
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final boolean h() {
        return this.a.Q1 != null;
    }

    @Override // l03
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l03
    public final boolean l() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // l03
    public final boolean n() {
        return false;
    }

    @Override // l03
    public final boolean o(int i) {
        return this.a.U1 != null;
    }

    @Override // l03
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        lmb lmbVar = this.a;
        imb imbVar = lmbVar.U1;
        if (imbVar == null) {
            return;
        }
        imbVar.e(document, str, obj, null, lmbVar.b2, z, i, 0);
        lmbVar.dismiss();
    }

    @Override // l03
    public final void r(TLRPC.Document document) {
        lmb lmbVar = this.a;
        lmb.B0(lmbVar.E1, lmbVar.L1, document);
    }

    @Override // l03
    public final boolean s() {
        return false;
    }

    @Override // l03
    public final boolean y() {
        return true;
    }

    @Override // l03
    public final void R() {
    }

    @Override // l03
    public final void S() {
    }

    @Override // l03
    public final void u() {
    }

    @Override // l03
    public final void v() {
    }

    @Override // l03
    public final void A(String str) {
    }

    @Override // l03
    public final void E(TLRPC.Document document) {
    }

    @Override // l03
    public final void J(TLRPC.Document document) {
    }

    @Override // l03
    public final void V(String str) {
    }

    @Override // l03
    public final void q(String str) {
    }

    @Override // l03
    public final void t(TLRPC.Document document) {
    }

    @Override // l03
    public final void w(TLRPC.Document document) {
    }

    @Override // l03
    public final void P(Object obj, Object obj2) {
    }

    @Override // l03
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // l03
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l03
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    @Override // l03
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
