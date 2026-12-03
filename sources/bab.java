// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bab implements my2 {
    public final /* synthetic */ mab a;

    public bab(mab mabVar) {
        this.a = mabVar;
    }

    @Override // my2
    public final boolean A() {
        return true;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
        mab mabVar = this.a;
        mabVar.I1.documents.remove(document);
        boolean isEmpty = mabVar.I1.documents.isEmpty();
        if (isEmpty) {
            mabVar.dismiss();
        }
        mabVar.j1.f();
        pd pdVar = new pd(3, mabVar.H0, mabVar.getContext());
        pdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = gw6.c0(document, "").document;
        ConnectionsManager.getInstance(mabVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1((Object) this, isEmpty, (Object) pdVar, (byte) 14));
    }

    @Override // my2
    public final String D(boolean z) {
        return null;
    }

    @Override // my2
    public final boolean H() {
        return true;
    }

    @Override // my2
    public final by5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final void K(vca vcaVar) {
        this.a.H0(vcaVar);
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // my2
    public final boolean U() {
        return false;
    }

    @Override // my2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).a();
        }
        return 0L;
    }

    @Override // my2
    public final boolean b() {
        jab jabVar = this.a.R1;
        return jabVar != null && jabVar.b();
    }

    @Override // my2
    public final boolean c() {
        jab jabVar = this.a.R1;
        return jabVar != null && jabVar.c();
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // my2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        mab mabVar = this.a;
        jab jabVar = mabVar.R1;
        if (jabVar == null) {
            return;
        }
        jabVar.e(document, str, obj, null, mabVar.Y1, z, i, 0);
        mabVar.dismiss();
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
        mab mabVar = this.a;
        mab.B0(mabVar.B1, mabVar.I1, document);
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final s87 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void G(TLRPC.Document document) {
    }

    @Override // my2
    public final void N() {
    }

    @Override // my2
    public final void P() {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // my2
    public final void p() {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
    }

    @Override // my2
    public final void v(String str) {
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
