// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class feb implements gz2 {
    public final /* synthetic */ qeb a;

    public feb(qeb qebVar) {
        this.a = qebVar;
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
        qeb qebVar = this.a;
        qebVar.I1.documents.remove(document);
        boolean isEmpty = qebVar.I1.documents.isEmpty();
        if (isEmpty) {
            qebVar.dismiss();
        }
        qebVar.j1.f();
        de deVar = new de(3, qebVar.H0, qebVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = qy6.c0(document, "").document;
        ConnectionsManager.getInstance(qebVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1((Object) this, isEmpty, (Object) deVar, (byte) 15));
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
    public final t06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final void J(kga kgaVar) {
        this.a.H0(kgaVar);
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
        neb nebVar = this.a.R1;
        return nebVar != null && nebVar.b();
    }

    @Override // gz2
    public final boolean c() {
        neb nebVar = this.a.R1;
        return nebVar != null && nebVar.c();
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
        qeb qebVar = this.a;
        neb nebVar = qebVar.R1;
        if (nebVar == null) {
            return;
        }
        nebVar.e(document, str, obj, null, qebVar.Y1, z, i, 0);
        qebVar.dismiss();
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
        qeb qebVar = this.a;
        qeb.B0(qebVar.B1, qebVar.I1, document);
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
    public final bb7 x() {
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
