// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class heb implements gz2 {
    public final /* synthetic */ seb a;

    public heb(seb sebVar) {
        this.a = sebVar;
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
        seb sebVar = this.a;
        sebVar.I1.documents.remove(document);
        boolean isEmpty = sebVar.I1.documents.isEmpty();
        if (isEmpty) {
            sebVar.dismiss();
        }
        sebVar.j1.f();
        de deVar = new de(3, sebVar.H0, sebVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = sy6.c0(document, "").document;
        ConnectionsManager.getInstance(sebVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1((Object) this, isEmpty, (Object) deVar, (byte) 15));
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
    public final v06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void J(mga mgaVar) {
        this.a.H0(mgaVar);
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
        peb pebVar = this.a.R1;
        return pebVar != null && pebVar.b();
    }

    @Override // gz2
    public final boolean c() {
        peb pebVar = this.a.R1;
        return pebVar != null && pebVar.c();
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
        seb sebVar = this.a;
        peb pebVar = sebVar.R1;
        if (pebVar == null) {
            return;
        }
        pebVar.e(document, str, obj, null, sebVar.Y1, z, i, 0);
        sebVar.dismiss();
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
        seb sebVar = this.a;
        seb.B0(sebVar.B1, sebVar.I1, document);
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
    public final db7 x() {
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
