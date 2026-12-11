// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ps1 implements ty2 {
    public final /* synthetic */ hw1 a;

    public ps1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // ty2
    public final boolean B() {
        return false;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final String E(boolean z) {
        return null;
    }

    @Override // ty2
    public final boolean H() {
        return false;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ty2
    public final boolean M() {
        return false;
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            hw1 hw1Var = this.a;
            if (hw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                adb adbVar = new adb(hw1Var.getParentActivity(), hw1Var, tL_inputStickerSetID, null, hw1Var.a0, hw1Var.Ha);
                boolean Y7 = hw1Var.Y7();
                adbVar.g0 = Y7;
                adbVar.h = Y7;
                adbVar.Y1 = z;
                hw1Var.showDialog(adbVar);
            }
        }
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
        return true;
    }

    @Override // ty2
    public final long a() {
        return this.a.l6;
    }

    @Override // ty2
    public final boolean b() {
        return this.a.N4();
    }

    @Override // ty2
    public final boolean c() {
        return this.a.g4 == 1;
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
        return false;
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ty2
    public final boolean h() {
        return true;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    @Override // ty2
    public final boolean j(int i) {
        return true;
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.a0.e(document, str, obj, null, true, z, i, i2);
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
    public final void D(TLRPC.Document document) {
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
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
    public final void m(TLRPC.Document document) {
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
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
