// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class cab implements ny2 {
    public final /* synthetic */ nab a;

    public cab(nab nabVar) {
        this.a = nabVar;
    }

    @Override // ny2
    public final boolean A() {
        return true;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final void C(TLRPC.Document document) {
        nab nabVar = this.a;
        nabVar.I1.documents.remove(document);
        boolean isEmpty = nabVar.I1.documents.isEmpty();
        if (isEmpty) {
            nabVar.dismiss();
        }
        nabVar.j1.f();
        qd qdVar = new qd(3, nabVar.H0, nabVar.getContext());
        qdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = iw6.c0(document, "").document;
        ConnectionsManager.getInstance(nabVar.a).sendRequest(tL_stickers_removeStickerFromSet, new xj1((Object) this, isEmpty, (Object) qdVar, (byte) 14));
    }

    @Override // ny2
    public final String D(boolean z) {
        return null;
    }

    @Override // ny2
    public final boolean H() {
        return true;
    }

    @Override // ny2
    public final dy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ny2
    public final void K(wca wcaVar) {
        this.a.H0(wcaVar);
    }

    @Override // ny2
    public final boolean M() {
        return false;
    }

    @Override // ny2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ny2
    public final boolean U() {
        return false;
    }

    @Override // ny2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof cw1) {
            return ((cw1) eVar).a();
        }
        return 0L;
    }

    @Override // ny2
    public final boolean b() {
        kab kabVar = this.a.R1;
        return kabVar != null && kabVar.b();
    }

    @Override // ny2
    public final boolean c() {
        kab kabVar = this.a.R1;
        return kabVar != null && kabVar.c();
    }

    @Override // ny2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ny2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // ny2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ny2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // ny2
    public final boolean i() {
        return false;
    }

    @Override // ny2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // ny2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        nab nabVar = this.a;
        kab kabVar = nabVar.R1;
        if (kabVar == null) {
            return;
        }
        kabVar.e(document, str, obj, null, nabVar.Y1, z, i, 0);
        nabVar.dismiss();
    }

    @Override // ny2
    public final void m(TLRPC.Document document) {
        nab nabVar = this.a;
        nab.B0(nabVar.B1, nabVar.I1, document);
    }

    @Override // ny2
    public final boolean n() {
        return false;
    }

    @Override // ny2
    public final boolean t() {
        return true;
    }

    @Override // ny2
    public final u87 x() {
        return null;
    }

    @Override // ny2
    public final boolean y() {
        return false;
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
    }

    @Override // ny2
    public final void N() {
    }

    @Override // ny2
    public final void P() {
    }

    @Override // ny2
    public final void S(String str) {
    }

    @Override // ny2
    public final void l(String str) {
    }

    @Override // ny2
    public final void o(TLRPC.Document document) {
    }

    @Override // ny2
    public final void p() {
    }

    @Override // ny2
    public final void q() {
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
    }

    @Override // ny2
    public final void v(String str) {
    }

    @Override // ny2
    public final void z(TLRPC.Document document) {
    }

    @Override // ny2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ny2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ny2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ny2
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }

    @Override // ny2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
