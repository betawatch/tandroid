// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eeb implements gz2 {
    public final /* synthetic */ peb a;

    public eeb(peb pebVar) {
        this.a = pebVar;
    }

    @Override // gz2
    public final boolean A() {
        return true;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
        peb pebVar = this.a;
        pebVar.I1.documents.remove(document);
        boolean isEmpty = pebVar.I1.documents.isEmpty();
        if (isEmpty) {
            pebVar.dismiss();
        }
        pebVar.j1.f();
        de deVar = new de(3, pebVar.H0, pebVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = py6.c0(document, "").document;
        ConnectionsManager.getInstance(pebVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1((Object) this, isEmpty, (Object) deVar, (byte) 15));
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final boolean F() {
        return true;
    }

    @Override // gz2
    public final s06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void J(jga jgaVar) {
        this.a.H0(jgaVar);
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // gz2
    public final boolean T() {
        return false;
    }

    @Override // gz2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override // gz2
    public final boolean b() {
        meb mebVar = this.a.R1;
        return mebVar != null && mebVar.b();
    }

    @Override // gz2
    public final boolean c() {
        meb mebVar = this.a.R1;
        return mebVar != null && mebVar.c();
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // gz2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        return this.a.R1 != null;
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        peb pebVar = this.a;
        meb mebVar = pebVar.R1;
        if (mebVar == null) {
            return;
        }
        mebVar.e(document, str, obj, null, pebVar.Y1, z, i, 0);
        pebVar.dismiss();
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
        peb pebVar = this.a;
        peb.B0(pebVar.B1, pebVar.I1, document);
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final ab7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void m(String str) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
