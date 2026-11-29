// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e7b implements vx2 {
    public final /* synthetic */ p7b a;

    public e7b(p7b p7bVar) {
        this.a = p7bVar;
    }

    @Override // vx2
    public final boolean B() {
        return true;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
        p7b p7bVar = this.a;
        p7bVar.M1.documents.remove(document);
        boolean isEmpty = p7bVar.M1.documents.isEmpty();
        if (isEmpty) {
            p7bVar.dismiss();
        }
        p7bVar.n1.f();
        ie ieVar = new ie(3, p7bVar.J0, p7bVar.getContext());
        ieVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = iu6.c0(document, "").document;
        ConnectionsManager.getInstance(p7bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1((Object) this, isEmpty, (Object) ieVar, (byte) 13));
    }

    @Override // vx2
    public final String F(boolean z) {
        return null;
    }

    @Override // vx2
    public final boolean I() {
        return true;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // vx2
    public final void K(caa caaVar) {
        this.a.N0(caaVar);
    }

    @Override // vx2
    public final boolean M() {
        return false;
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // vx2
    public final boolean U() {
        return false;
    }

    @Override // vx2
    public final long a() {
        e eVar = this.a.F1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).a();
        }
        return 0L;
    }

    @Override // vx2
    public final boolean b() {
        m7b m7bVar = this.a.V1;
        return m7bVar != null && m7bVar.b();
    }

    @Override // vx2
    public final boolean c() {
        m7b m7bVar = this.a.V1;
        return m7bVar != null && m7bVar.c();
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final boolean f() {
        return this.a.R1 != null;
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // vx2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.M1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    @Override // vx2
    public final boolean j(int i) {
        return this.a.V1 != null;
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        p7b p7bVar = this.a;
        m7b m7bVar = p7bVar.V1;
        if (m7bVar == null) {
            return;
        }
        m7bVar.e(document, str, obj, null, p7bVar.c2, z, i, 0);
        p7bVar.dismiss();
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
        p7b p7bVar = this.a;
        p7b.H0(p7bVar.F1, p7bVar.M1, document);
    }

    @Override // vx2
    public final boolean o() {
        return false;
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void P() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void r() {
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
    }

    @Override // vx2
    public final void S(String str) {
    }

    @Override // vx2
    public final void l(String str) {
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
    }

    @Override // vx2
    public final void x(String str) {
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
