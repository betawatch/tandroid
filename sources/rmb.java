// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rmb implements e13 {
    public final /* synthetic */ cnb a;

    public rmb(cnb cnbVar) {
        this.a = cnbVar;
    }

    @Override // e13
    public final hh7 D() {
        return null;
    }

    @Override // e13
    public final boolean E() {
        return false;
    }

    @Override // e13
    public final boolean G() {
        return true;
    }

    @Override // e13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final void I(TLRPC.Document document) {
        cnb cnbVar = this.a;
        cnbVar.L1.documents.remove(document);
        boolean isEmpty = cnbVar.L1.documents.isEmpty();
        if (isEmpty) {
            cnbVar.dismiss();
        }
        cnbVar.m1.f();
        df dfVar = new df(3, cnbVar.K0, cnbVar.getContext());
        dfVar.r(350L);
        ngd ngdVar = new ngd();
        ngdVar.sticker = c57.d0(document, "").document;
        ConnectionsManager.getInstance(cnbVar.a).sendRequest(ngdVar, new vl1((Object) this, isEmpty, (Object) dfVar, (byte) 16));
    }

    @Override // e13
    public final String J(boolean z) {
        return null;
    }

    @Override // e13
    public final boolean L() {
        return true;
    }

    @Override // e13
    public final w66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // e13
    public final void O(qoa qoaVar) {
        this.a.I0(qoaVar);
    }

    @Override // e13
    public final boolean Q() {
        return false;
    }

    @Override // e13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final Boolean Y(TLRPC.Document document) {
        return null;
    }

    @Override // e13
    public final boolean Z() {
        return false;
    }

    @Override // e13
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof qx1) {
            return ((qx1) eVar).a();
        }
        return 0L;
    }

    @Override // e13
    public final boolean b() {
        zmb zmbVar = this.a.U1;
        return zmbVar != null && zmbVar.b();
    }

    @Override // e13
    public final boolean d() {
        zmb zmbVar = this.a.U1;
        return zmbVar != null && zmbVar.d();
    }

    @Override // e13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // e13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final boolean g() {
        return this.a.Q1 != null;
    }

    @Override // e13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // e13
    public final boolean k() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // e13
    public final boolean m() {
        return false;
    }

    @Override // e13
    public final boolean n(int i) {
        return this.a.U1 != null;
    }

    @Override // e13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        cnb cnbVar = this.a;
        zmb zmbVar = cnbVar.U1;
        if (zmbVar == null) {
            return;
        }
        zmbVar.e(document, str, obj, null, cnbVar.b2, z, i, 0);
        cnbVar.dismiss();
    }

    @Override // e13
    public final void r(TLRPC.Document document) {
        cnb cnbVar = this.a;
        cnb.C0(cnbVar.E1, cnbVar.L1, document);
    }

    @Override // e13
    public final boolean s() {
        return false;
    }

    @Override // e13
    public final boolean z() {
        return true;
    }

    @Override // e13
    public final void R() {
    }

    @Override // e13
    public final void T() {
    }

    @Override // e13
    public final void v() {
    }

    @Override // e13
    public final void w() {
    }

    @Override // e13
    public final void B(String str) {
    }

    @Override // e13
    public final void F(TLRPC.Document document) {
    }

    @Override // e13
    public final void K(TLRPC.Document document) {
    }

    @Override // e13
    public final void W(String str) {
    }

    @Override // e13
    public final void p(String str) {
    }

    @Override // e13
    public final void u(TLRPC.Document document) {
    }

    @Override // e13
    public final void x(TLRPC.Document document) {
    }

    @Override // e13
    public final void P(Object obj, Object obj2) {
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // e13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // e13
    public final void q(CharSequence charSequence, String str, ow1 ow1Var) {
    }

    @Override // e13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
