// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gx1 implements n13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ eg2 c;
    public final /* synthetic */ ix1 d;

    public gx1(ix1 ix1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, eg2 eg2Var) {
        this.d = ix1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = eg2Var;
    }

    @Override // n13
    public final fi7 B() {
        return this.c.getMessageObject();
    }

    @Override // n13
    public final boolean D() {
        return false;
    }

    @Override // n13
    public final boolean F() {
        return false;
    }

    @Override // n13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final String I(boolean z) {
        return null;
    }

    @Override // n13
    public final boolean M() {
        return false;
    }

    @Override // n13
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // n13
    public final boolean Q() {
        return false;
    }

    @Override // n13
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        eqa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        eg2 eg2Var = this.c;
        sendMessagesHelper.v0(eg2Var.getMessageObject(), arrayList, null);
        eg2Var.X(true);
    }

    @Override // n13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        yx1 yx1Var = this.d.a;
        if (inputStickerSet == null || yx1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        iob iobVar = new iob(yx1Var.getParentActivity(), yx1Var, tL_inputStickerSetID, null, yx1Var.e0, yx1Var.Ma);
        boolean c8 = yx1Var.c8();
        iobVar.j0 = c8;
        iobVar.h = c8;
        iobVar.b2 = z;
        yx1Var.showDialog(iobVar);
    }

    @Override // n13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // n13
    public final boolean Y() {
        return true;
    }

    @Override // n13
    public final long a() {
        return this.d.a.p6;
    }

    @Override // n13
    public final boolean b() {
        return false;
    }

    @Override // n13
    public final boolean d() {
        return this.d.a.k4 == 1;
    }

    @Override // n13
    public final TLRPC.TL_messageMediaPoll e() {
        return this.a;
    }

    @Override // n13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final boolean h() {
        return false;
    }

    @Override // n13
    public final TLRPC.PollAnswer j() {
        return this.b;
    }

    @Override // n13
    public final boolean l() {
        return true;
    }

    @Override // n13
    public final boolean n() {
        return false;
    }

    @Override // n13
    public final boolean o(int i) {
        return false;
    }

    @Override // n13
    public final boolean s() {
        return false;
    }

    @Override // n13
    public final void u() {
        eqa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        eg2 eg2Var = this.c;
        sendMessagesHelper.v0(eg2Var.getMessageObject(), null, null);
        eg2Var.X(true);
    }

    @Override // n13
    public final boolean y() {
        return true;
    }

    @Override // n13
    public final void S() {
    }

    @Override // n13
    public final void v() {
    }

    @Override // n13
    public final void A(String str) {
    }

    @Override // n13
    public final void E(TLRPC.Document document) {
    }

    @Override // n13
    public final void H(TLRPC.Document document) {
    }

    @Override // n13
    public final void K(TLRPC.Document document) {
    }

    @Override // n13
    public final void O(xpa xpaVar) {
    }

    @Override // n13
    public final void V(String str) {
    }

    @Override // n13
    public final void q(String str) {
    }

    @Override // n13
    public final void r(TLRPC.Document document) {
    }

    @Override // n13
    public final void t(TLRPC.Document document) {
    }

    @Override // n13
    public final void w(TLRPC.Document document) {
    }

    @Override // n13
    public final void P(Object obj, Object obj2) {
    }

    @Override // n13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // n13
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    @Override // n13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
