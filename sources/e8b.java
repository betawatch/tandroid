// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e8b implements ax2 {
    public final /* synthetic */ p8b a;

    public e8b(p8b p8bVar) {
        this.a = p8bVar;
    }

    @Override // ax2
    public final boolean A() {
        return true;
    }

    @Override // ax2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final void D(TLRPC.Document document) {
        p8b p8bVar = this.a;
        p8bVar.M1.documents.remove(document);
        boolean isEmpty = p8bVar.M1.documents.isEmpty();
        if (isEmpty) {
            p8bVar.dismiss();
        }
        p8bVar.n1.f();
        id idVar = new id(3, p8bVar.J0, p8bVar.getContext());
        idVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = qu6.c0(document, "").document;
        ConnectionsManager.getInstance(p8bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new xi1((Object) this, isEmpty, (Object) idVar, (byte) 14));
    }

    @Override // ax2
    public final String E(boolean z) {
        return null;
    }

    @Override // ax2
    public final boolean H() {
        return true;
    }

    @Override // ax2
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ax2
    public final void K(dba dbaVar) {
        this.a.N0(dbaVar);
    }

    @Override // ax2
    public final boolean M() {
        return false;
    }

    @Override // ax2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ax2
    public final boolean U() {
        return false;
    }

    @Override // ax2
    public final long a() {
        e eVar = this.a.F1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return 0L;
    }

    @Override // ax2
    public final boolean b() {
        m8b m8bVar = this.a.V1;
        return m8bVar != null && m8bVar.b();
    }

    @Override // ax2
    public final boolean c() {
        m8b m8bVar = this.a.V1;
        return m8bVar != null && m8bVar.c();
    }

    @Override // ax2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ax2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final boolean f() {
        return this.a.R1 != null;
    }

    @Override // ax2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ax2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.M1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // ax2
    public final boolean i() {
        return false;
    }

    @Override // ax2
    public final boolean j(int i) {
        return this.a.V1 != null;
    }

    @Override // ax2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        p8b p8bVar = this.a;
        m8b m8bVar = p8bVar.V1;
        if (m8bVar == null) {
            return;
        }
        m8bVar.e(document, str, obj, null, p8bVar.c2, z, i, 0);
        p8bVar.dismiss();
    }

    @Override // ax2
    public final void m(TLRPC.Document document) {
        p8b p8bVar = this.a;
        p8b.H0(p8bVar.F1, p8bVar.M1, document);
    }

    @Override // ax2
    public final boolean n() {
        return false;
    }

    @Override // ax2
    public final boolean u() {
        return true;
    }

    @Override // ax2
    public final a77 x() {
        return null;
    }

    @Override // ax2
    public final boolean y() {
        return false;
    }

    @Override // ax2
    public final void G(TLRPC.Document document) {
    }

    @Override // ax2
    public final void N() {
    }

    @Override // ax2
    public final void O() {
    }

    @Override // ax2
    public final void S(String str) {
    }

    @Override // ax2
    public final void l(String str) {
    }

    @Override // ax2
    public final void o(TLRPC.Document document) {
    }

    @Override // ax2
    public final void p() {
    }

    @Override // ax2
    public final void q() {
    }

    @Override // ax2
    public final void r(TLRPC.Document document) {
    }

    @Override // ax2
    public final void w(String str) {
    }

    @Override // ax2
    public final void z(TLRPC.Document document) {
    }

    @Override // ax2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ax2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ax2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ax2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // ax2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
