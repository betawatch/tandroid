// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ucb implements wy2 {
    public final /* synthetic */ fdb a;

    public ucb(fdb fdbVar) {
        this.a = fdbVar;
    }

    @Override // wy2
    public final boolean A() {
        return true;
    }

    @Override // wy2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final void D(TLRPC.Document document) {
        fdb fdbVar = this.a;
        fdbVar.I1.documents.remove(document);
        boolean isEmpty = fdbVar.I1.documents.isEmpty();
        if (isEmpty) {
            fdbVar.dismiss();
        }
        fdbVar.j1.f();
        de deVar = new de(3, fdbVar.H0, fdbVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = dy6.c0(document, "").document;
        ConnectionsManager.getInstance(fdbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1((Object) this, isEmpty, (Object) deVar, (byte) 15));
    }

    @Override // wy2
    public final String E(boolean z) {
        return null;
    }

    @Override // wy2
    public final boolean H() {
        return true;
    }

    @Override // wy2
    public final wz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // wy2
    public final void J(jfa jfaVar) {
        this.a.H0(jfaVar);
    }

    @Override // wy2
    public final boolean M() {
        return false;
    }

    @Override // wy2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // wy2
    public final boolean U() {
        return false;
    }

    @Override // wy2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof kw1) {
            return ((kw1) eVar).a();
        }
        return 0L;
    }

    @Override // wy2
    public final boolean b() {
        cdb cdbVar = this.a.R1;
        return cdbVar != null && cdbVar.b();
    }

    @Override // wy2
    public final boolean c() {
        cdb cdbVar = this.a.R1;
        return cdbVar != null && cdbVar.c();
    }

    @Override // wy2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // wy2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // wy2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // wy2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // wy2
    public final boolean i() {
        return false;
    }

    @Override // wy2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // wy2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        fdb fdbVar = this.a;
        cdb cdbVar = fdbVar.R1;
        if (cdbVar == null) {
            return;
        }
        cdbVar.e(document, str, obj, null, fdbVar.Y1, z, i, 0);
        fdbVar.dismiss();
    }

    @Override // wy2
    public final void m(TLRPC.Document document) {
        fdb fdbVar = this.a;
        fdb.B0(fdbVar.B1, fdbVar.I1, document);
    }

    @Override // wy2
    public final boolean n() {
        return false;
    }

    @Override // wy2
    public final boolean t() {
        return true;
    }

    @Override // wy2
    public final pa7 x() {
        return null;
    }

    @Override // wy2
    public final boolean y() {
        return false;
    }

    @Override // wy2
    public final void G(TLRPC.Document document) {
    }

    @Override // wy2
    public final void N() {
    }

    @Override // wy2
    public final void O() {
    }

    @Override // wy2
    public final void S(String str) {
    }

    @Override // wy2
    public final void l(String str) {
    }

    @Override // wy2
    public final void o(TLRPC.Document document) {
    }

    @Override // wy2
    public final void p() {
    }

    @Override // wy2
    public final void q() {
    }

    @Override // wy2
    public final void r(TLRPC.Document document) {
    }

    @Override // wy2
    public final void v(String str) {
    }

    @Override // wy2
    public final void z(TLRPC.Document document) {
    }

    @Override // wy2
    public final void K(Object obj, Object obj2) {
    }

    @Override // wy2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // wy2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // wy2
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }

    @Override // wy2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
