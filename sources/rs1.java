// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rs1 implements wy2 {
    public final /* synthetic */ kw1 a;

    public rs1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // wy2
    public final boolean A() {
        return false;
    }

    @Override // wy2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final String E(boolean z) {
        return null;
    }

    @Override // wy2
    public final boolean H() {
        return false;
    }

    @Override // wy2
    public final wz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // wy2
    public final boolean M() {
        return false;
    }

    @Override // wy2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            kw1 kw1Var = this.a;
            if (kw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                fdb fdbVar = new fdb(kw1Var.getParentActivity(), kw1Var, tL_inputStickerSetID, null, kw1Var.a0, kw1Var.Da);
                boolean X7 = kw1Var.X7();
                fdbVar.g0 = X7;
                fdbVar.h = X7;
                fdbVar.Y1 = z;
                kw1Var.showDialog(fdbVar);
            }
        }
    }

    @Override // wy2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // wy2
    public final boolean U() {
        return true;
    }

    @Override // wy2
    public final long a() {
        return this.a.l6;
    }

    @Override // wy2
    public final boolean b() {
        return this.a.M4();
    }

    @Override // wy2
    public final boolean c() {
        return this.a.g4 == 1;
    }

    @Override // wy2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // wy2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // wy2
    public final boolean f() {
        return false;
    }

    @Override // wy2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // wy2
    public final boolean h() {
        return true;
    }

    @Override // wy2
    public final boolean i() {
        return false;
    }

    @Override // wy2
    public final boolean j(int i) {
        return true;
    }

    @Override // wy2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.a0.e(document, str, obj, null, true, z, i, i2);
    }

    @Override // wy2
    public final boolean n() {
        return false;
    }

    @Override // wy2
    public final boolean t() {
        return true;
    }

    @Override // wy2
    public final pa7 x() {
        return null;
    }

    @Override // wy2
    public final boolean y() {
        return false;
    }

    @Override // wy2
    public final void D(TLRPC.Document document) {
    }

    @Override // wy2
    public final void G(TLRPC.Document document) {
    }

    @Override // wy2
    public final void J(jfa jfaVar) {
    }

    @Override // wy2
    public final void N() {
    }

    @Override // wy2
    public final void O() {
    }

    @Override // wy2
    public final void S(String str) {
    }

    @Override // wy2
    public final void l(String str) {
    }

    @Override // wy2
    public final void m(TLRPC.Document document) {
    }

    @Override // wy2
    public final void o(TLRPC.Document document) {
    }

    @Override // wy2
    public final void p() {
    }

    @Override // wy2
    public final void q() {
    }

    @Override // wy2
    public final void r(TLRPC.Document document) {
    }

    @Override // wy2
    public final void v(String str) {
    }

    @Override // wy2
    public final void z(TLRPC.Document document) {
    }

    @Override // wy2
    public final void K(Object obj, Object obj2) {
    }

    @Override // wy2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // wy2
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }

    @Override // wy2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
