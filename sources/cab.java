// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cab implements my2 {
    public final /* synthetic */ nab a;

    public cab(nab nabVar) {
        this.a = nabVar;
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
        nab nabVar = this.a;
        nabVar.I1.documents.remove(document);
        boolean isEmpty = nabVar.I1.documents.isEmpty();
        if (isEmpty) {
            nabVar.dismiss();
        }
        nabVar.j1.f();
        pd pdVar = new pd(3, nabVar.H0, nabVar.getContext());
        pdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = hw6.c0(document, "").document;
        ConnectionsManager.getInstance(nabVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1((Object) this, isEmpty, (Object) pdVar, (byte) 14));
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
    public final cy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final void K(wca wcaVar) {
        this.a.H0(wcaVar);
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
        kab kabVar = this.a.R1;
        return kabVar != null && kabVar.b();
    }

    @Override // my2
    public final boolean c() {
        kab kabVar = this.a.R1;
        return kabVar != null && kabVar.c();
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
        nab nabVar = this.a;
        kab kabVar = nabVar.R1;
        if (kabVar == null) {
            return;
        }
        kabVar.e(document, str, obj, null, nabVar.Y1, z, i, 0);
        nabVar.dismiss();
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
        nab nabVar = this.a;
        nab.B0(nabVar.B1, nabVar.I1, document);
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
    public final t87 x() {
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
