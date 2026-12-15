// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ps1 implements gz2 {
    public final /* synthetic */ gw1 a;

    public ps1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final q06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                meb mebVar = new meb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Ga);
                boolean U7 = gw1Var.U7();
                mebVar.g0 = U7;
                mebVar.h = U7;
                mebVar.Y1 = z;
                gw1Var.showDialog(mebVar);
            }
        }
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
        return true;
    }

    @Override // gz2
    public final long a() {
        return this.a.l6;
    }

    @Override // gz2
    public final boolean b() {
        return this.a.L4();
    }

    @Override // gz2
    public final boolean c() {
        return this.a.g4 == 1;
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
        return false;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // gz2
    public final boolean i() {
        return false;
    }

    @Override // gz2
    public final boolean j(int i) {
        return true;
    }

    @Override // gz2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.a0.e(document, str, obj, null, true, z, i, i2);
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
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(gga ggaVar) {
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
    public final void m(TLRPC.Document document) {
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
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // gz2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
