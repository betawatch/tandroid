// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pcb implements ty2 {
    public final /* synthetic */ adb a;

    public pcb(adb adbVar) {
        this.a = adbVar;
    }

    @Override // ty2
    public final boolean B() {
        return true;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final void D(TLRPC.Document document) {
        adb adbVar = this.a;
        adbVar.I1.documents.remove(document);
        boolean isEmpty = adbVar.I1.documents.isEmpty();
        if (isEmpty) {
            adbVar.dismiss();
        }
        adbVar.j1.f();
        ce ceVar = new ce(3, adbVar.H0, adbVar.getContext());
        ceVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = rx6.c0(document, "").document;
        ConnectionsManager.getInstance(adbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new fk1((Object) this, isEmpty, (Object) ceVar, (byte) 15));
    }

    @Override // ty2
    public final String E(boolean z) {
        return null;
    }

    @Override // ty2
    public final boolean H() {
        return true;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
        this.a.H0(bfaVar);
    }

    @Override // ty2
    public final boolean M() {
        return false;
    }

    @Override // ty2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ty2
    public final boolean U() {
        return false;
    }

    @Override // ty2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof hw1) {
            return ((hw1) eVar).a();
        }
        return 0L;
    }

    @Override // ty2
    public final boolean b() {
        xcb xcbVar = this.a.R1;
        return xcbVar != null && xcbVar.b();
    }

    @Override // ty2
    public final boolean c() {
        xcb xcbVar = this.a.R1;
        return xcbVar != null && xcbVar.c();
    }

    @Override // ty2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ty2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ty2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    @Override // ty2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        adb adbVar = this.a;
        xcb xcbVar = adbVar.R1;
        if (xcbVar == null) {
            return;
        }
        xcbVar.e(document, str, obj, null, adbVar.Y1, z, i, 0);
        adbVar.dismiss();
    }

    @Override // ty2
    public final void m(TLRPC.Document document) {
        adb adbVar = this.a;
        adb.B0(adbVar.B1, adbVar.I1, document);
    }

    @Override // ty2
    public final boolean n() {
        return false;
    }

    @Override // ty2
    public final boolean t() {
        return true;
    }

    @Override // ty2
    public final ca7 x() {
        return null;
    }

    @Override // ty2
    public final boolean y() {
        return false;
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
    }

    @Override // ty2
    public final void N() {
    }

    @Override // ty2
    public final void P() {
    }

    @Override // ty2
    public final void S(String str) {
    }

    @Override // ty2
    public final void l(String str) {
    }

    @Override // ty2
    public final void o(TLRPC.Document document) {
    }

    @Override // ty2
    public final void p() {
    }

    @Override // ty2
    public final void q() {
    }

    @Override // ty2
    public final void r(TLRPC.Document document) {
    }

    @Override // ty2
    public final void v(String str) {
    }

    @Override // ty2
    public final void z(TLRPC.Document document) {
    }

    @Override // ty2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ty2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
