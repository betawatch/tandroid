// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class beb implements gz2 {
    public final /* synthetic */ meb a;

    public beb(meb mebVar) {
        this.a = mebVar;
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
        meb mebVar = this.a;
        mebVar.I1.documents.remove(document);
        boolean isEmpty = mebVar.I1.documents.isEmpty();
        if (isEmpty) {
            mebVar.dismiss();
        }
        mebVar.j1.f();
        de deVar = new de(3, mebVar.H0, mebVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = my6.c0(document, "").document;
        ConnectionsManager.getInstance(mebVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1((Object) this, isEmpty, (Object) deVar, (byte) 15));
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
    public final q06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void J(gga ggaVar) {
        this.a.H0(ggaVar);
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
        jeb jebVar = this.a.R1;
        return jebVar != null && jebVar.b();
    }

    @Override // gz2
    public final boolean c() {
        jeb jebVar = this.a.R1;
        return jebVar != null && jebVar.c();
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
    public final boolean i() {
        return false;
    }

    @Override // gz2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // gz2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        meb mebVar = this.a;
        jeb jebVar = mebVar.R1;
        if (jebVar == null) {
            return;
        }
        jebVar.e(document, str, obj, null, mebVar.Y1, z, i, 0);
        mebVar.dismiss();
    }

    @Override // gz2
    public final void m(TLRPC.Document document) {
        meb mebVar = this.a;
        meb.B0(mebVar.B1, mebVar.I1, document);
    }

    @Override // gz2
    public final boolean n() {
        return false;
    }

    @Override // gz2
    public final boolean t() {
        return true;
    }

    @Override // gz2
    public final xa7 x() {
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
    public final void l(String str) {
    }

    @Override // gz2
    public final void o(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p() {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void r(TLRPC.Document document) {
    }

    @Override // gz2
    public final void v(String str) {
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
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // gz2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
