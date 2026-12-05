// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class obb implements my2 {
    public final /* synthetic */ zbb a;

    public obb(zbb zbbVar) {
        this.a = zbbVar;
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
    public final void D(TLRPC.Document document) {
        zbb zbbVar = this.a;
        zbbVar.I1.documents.remove(document);
        boolean isEmpty = zbbVar.I1.documents.isEmpty();
        if (isEmpty) {
            zbbVar.dismiss();
        }
        zbbVar.j1.f();
        qd qdVar = new qd(3, zbbVar.H0, zbbVar.getContext());
        qdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = sw6.c0(document, "").document;
        ConnectionsManager.getInstance(zbbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1((Object) this, isEmpty, (Object) qdVar, (byte) 15));
    }

    @Override // my2
    public final String E(boolean z) {
        return null;
    }

    @Override // my2
    public final boolean I() {
        return true;
    }

    @Override // my2
    public final ny5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final void K(dea deaVar) {
        this.a.H0(deaVar);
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
        wbb wbbVar = this.a.R1;
        return wbbVar != null && wbbVar.b();
    }

    @Override // my2
    public final boolean c() {
        wbb wbbVar = this.a.R1;
        return wbbVar != null && wbbVar.c();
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
        zbb zbbVar = this.a;
        wbb wbbVar = zbbVar.R1;
        if (wbbVar == null) {
            return;
        }
        wbbVar.e(document, str, obj, null, zbbVar.Y1, z, i, 0);
        zbbVar.dismiss();
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
        zbb zbbVar = this.a;
        zbb.B0(zbbVar.B1, zbbVar.I1, document);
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
    public final e97 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void H(TLRPC.Document document) {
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
    public final void w(String str) {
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
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
