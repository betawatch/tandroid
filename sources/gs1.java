// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gs1 implements vx2 {
    public final /* synthetic */ zv1 a;

    public gs1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // vx2
    public final boolean B() {
        return false;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final String F(boolean z) {
        return null;
    }

    @Override // vx2
    public final boolean I() {
        return false;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // vx2
    public final boolean M() {
        return false;
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                p7b p7bVar = new p7b(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.a0, zv1Var.Ca);
                boolean Y7 = zv1Var.Y7();
                p7bVar.i0 = Y7;
                p7bVar.n = Y7;
                p7bVar.c2 = z;
                zv1Var.showDialog(p7bVar);
            }
        }
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // vx2
    public final boolean U() {
        return true;
    }

    @Override // vx2
    public final long a() {
        return this.a.l6;
    }

    @Override // vx2
    public final boolean b() {
        return this.a.M4();
    }

    @Override // vx2
    public final boolean c() {
        return this.a.g4 == 1;
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final boolean f() {
        return false;
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // vx2
    public final boolean h() {
        return true;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    @Override // vx2
    public final boolean j(int i) {
        return true;
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.a0.e(document, str, obj, null, true, z, i, i2);
    }

    @Override // vx2
    public final boolean o() {
        return false;
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void P() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void r() {
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
    }

    @Override // vx2
    public final void K(caa caaVar) {
    }

    @Override // vx2
    public final void S(String str) {
    }

    @Override // vx2
    public final void l(String str) {
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
    }

    @Override // vx2
    public final void x(String str) {
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
