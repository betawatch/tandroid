// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ht1 implements l03 {
    public final /* synthetic */ zw1 a;

    public ht1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // l03
    public final ug7 B() {
        return null;
    }

    @Override // l03
    public final boolean D() {
        return false;
    }

    @Override // l03
    public final boolean F() {
        return false;
    }

    @Override // l03
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final String I(boolean z) {
        return null;
    }

    @Override // l03
    public final boolean K() {
        return false;
    }

    @Override // l03
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l03
    public final boolean Q() {
        return false;
    }

    @Override // l03
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                lmb lmbVar = new lmb(zw1Var.getParentActivity(), zw1Var, tL_inputStickerSetID, null, zw1Var.d0, zw1Var.Ka);
                boolean b8 = zw1Var.b8();
                lmbVar.j0 = b8;
                lmbVar.h = b8;
                lmbVar.b2 = z;
                zw1Var.showDialog(lmbVar);
            }
        }
    }

    @Override // l03
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final Boolean W(TLRPC.Document document) {
        return null;
    }

    @Override // l03
    public final boolean X() {
        return true;
    }

    @Override // l03
    public final long a() {
        return this.a.o6;
    }

    @Override // l03
    public final boolean b() {
        return this.a.S4();
    }

    @Override // l03
    public final boolean d() {
        return this.a.j4 == 1;
    }

    @Override // l03
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l03
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l03
    public final boolean h() {
        return false;
    }

    @Override // l03
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l03
    public final boolean l() {
        return true;
    }

    @Override // l03
    public final boolean n() {
        return false;
    }

    @Override // l03
    public final boolean o(int i) {
        return true;
    }

    @Override // l03
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.d0.e(document, str, obj, null, true, z, i, i2);
    }

    @Override // l03
    public final boolean s() {
        return false;
    }

    @Override // l03
    public final boolean y() {
        return true;
    }

    @Override // l03
    public final void R() {
    }

    @Override // l03
    public final void S() {
    }

    @Override // l03
    public final void u() {
    }

    @Override // l03
    public final void v() {
    }

    @Override // l03
    public final void A(String str) {
    }

    @Override // l03
    public final void E(TLRPC.Document document) {
    }

    @Override // l03
    public final void H(TLRPC.Document document) {
    }

    @Override // l03
    public final void J(TLRPC.Document document) {
    }

    @Override // l03
    public final void O(goa goaVar) {
    }

    @Override // l03
    public final void V(String str) {
    }

    @Override // l03
    public final void q(String str) {
    }

    @Override // l03
    public final void r(TLRPC.Document document) {
    }

    @Override // l03
    public final void t(TLRPC.Document document) {
    }

    @Override // l03
    public final void w(TLRPC.Document document) {
    }

    @Override // l03
    public final void P(Object obj, Object obj2) {
    }

    @Override // l03
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l03
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    @Override // l03
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
