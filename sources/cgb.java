// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_removeStickerFromSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cgb implements dz2 {
    public final /* synthetic */ ngb a;

    public cgb(ngb ngbVar) {
        this.a = ngbVar;
    }

    @Override // dz2
    public final boolean B() {
        return true;
    }

    @Override // dz2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final void D(TLRPC.Document document) {
        ngb ngbVar = this.a;
        ngbVar.I1.documents.remove(document);
        boolean isEmpty = ngbVar.I1.documents.isEmpty();
        if (isEmpty) {
            ngbVar.dismiss();
        }
        ngbVar.j1.f();
        de deVar = new de(3, ngbVar.H0, ngbVar.getContext());
        deVar.r(350L);
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = uz6.d0(document, "").document;
        ConnectionsManager.getInstance(ngbVar.a).sendRequest(tLMethod_stickers_removeStickerFromSet, new fk1((Object) this, isEmpty, (Object) deVar, (byte) 16));
    }

    @Override // dz2
    public final String E(boolean z) {
        return null;
    }

    @Override // dz2
    public final boolean H() {
        return true;
    }

    @Override // dz2
    public final g16 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // dz2
    public final void K(iia iiaVar) {
        this.a.I0(iiaVar);
    }

    @Override // dz2
    public final boolean M() {
        return false;
    }

    @Override // dz2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // dz2
    public final boolean U() {
        return false;
    }

    @Override // dz2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).a();
        }
        return 0L;
    }

    @Override // dz2
    public final boolean b() {
        kgb kgbVar = this.a.R1;
        return kgbVar != null && kgbVar.b();
    }

    @Override // dz2
    public final boolean c() {
        kgb kgbVar = this.a.R1;
        return kgbVar != null && kgbVar.c();
    }

    @Override // dz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // dz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // dz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // dz2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // dz2
    public final boolean j() {
        return false;
    }

    @Override // dz2
    public final boolean k(int i) {
        return this.a.R1 != null;
    }

    @Override // dz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        ngb ngbVar = this.a;
        kgb kgbVar = ngbVar.R1;
        if (kgbVar == null) {
            return;
        }
        kgbVar.e(document, str, obj, null, ngbVar.Y1, z, i, 0);
        ngbVar.dismiss();
    }

    @Override // dz2
    public final void n(TLRPC.Document document) {
        ngb ngbVar = this.a;
        ngb.C0(ngbVar.B1, ngbVar.I1, document);
    }

    @Override // dz2
    public final boolean o() {
        return false;
    }

    @Override // dz2
    public final boolean u() {
        return true;
    }

    @Override // dz2
    public final fc7 y() {
        return null;
    }

    @Override // dz2
    public final boolean z() {
        return false;
    }

    @Override // dz2
    public final void N() {
    }

    @Override // dz2
    public final void P() {
    }

    @Override // dz2
    public final void q() {
    }

    @Override // dz2
    public final void r() {
    }

    @Override // dz2
    public final void A(TLRPC.Document document) {
    }

    @Override // dz2
    public final void G(TLRPC.Document document) {
    }

    @Override // dz2
    public final void S(String str) {
    }

    @Override // dz2
    public final void m(String str) {
    }

    @Override // dz2
    public final void p(TLRPC.Document document) {
    }

    @Override // dz2
    public final void s(TLRPC.Document document) {
    }

    @Override // dz2
    public final void w(String str) {
    }

    @Override // dz2
    public final void L(Object obj, Object obj2) {
    }

    @Override // dz2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // dz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // dz2
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    @Override // dz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
