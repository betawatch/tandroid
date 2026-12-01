// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i9b implements tx2 {
    public final /* synthetic */ t9b a;

    public i9b(t9b t9bVar) {
        this.a = t9bVar;
    }

    @Override // tx2
    public final boolean A() {
        return true;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
        t9b t9bVar = this.a;
        t9bVar.I1.documents.remove(document);
        boolean isEmpty = t9bVar.I1.documents.isEmpty();
        if (isEmpty) {
            t9bVar.dismiss();
        }
        t9bVar.j1.f();
        hd hdVar = new hd(3, t9bVar.H0, t9bVar.getContext());
        hdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = ov6.c0(document, "").document;
        ConnectionsManager.getInstance(t9bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new jj1((Object) this, isEmpty, (Object) hdVar, (byte) 14));
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final boolean H() {
        return true;
    }

    @Override // tx2
    public final ix5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final void K(gca gcaVar) {
        this.a.H0(gcaVar);
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // tx2
    public final boolean U() {
        return false;
    }

    @Override // tx2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof ov1) {
            return ((ov1) eVar).a();
        }
        return 0L;
    }

    @Override // tx2
    public final boolean b() {
        q9b q9bVar = this.a.R1;
        return q9bVar != null && q9bVar.b();
    }

    @Override // tx2
    public final boolean c() {
        q9b q9bVar = this.a.R1;
        return q9bVar != null && q9bVar.c();
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // tx2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        t9b t9bVar = this.a;
        q9b q9bVar = t9bVar.R1;
        if (q9bVar == null) {
            return;
        }
        q9bVar.e(document, str, obj, null, t9bVar.Y1, z, i, 0);
        t9bVar.dismiss();
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
        t9b t9bVar = this.a;
        t9b.B0(t9bVar.B1, t9bVar.I1, document);
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final a87 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
