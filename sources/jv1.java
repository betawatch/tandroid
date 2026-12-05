// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jv1 implements my2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ ld2 c;
    public final /* synthetic */ lv1 d;

    public jv1(lv1 lv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, ld2 ld2Var) {
        this.d = lv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = ld2Var;
    }

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final String E(boolean z) {
        return null;
    }

    @Override // my2
    public final boolean I() {
        return false;
    }

    @Override // my2
    public final ny5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // my2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        kea sendMessagesHelper = this.d.a.getSendMessagesHelper();
        ld2 ld2Var = this.c;
        sendMessagesHelper.v0(ld2Var.getMessageObject(), arrayList, null);
        ld2Var.a0(true);
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        bw1 bw1Var = this.d.a;
        if (inputStickerSet == null || bw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        zbb zbbVar = new zbb(bw1Var.getParentActivity(), bw1Var, tL_inputStickerSetID, null, bw1Var.a0, bw1Var.Da);
        boolean X7 = bw1Var.X7();
        zbbVar.g0 = X7;
        zbbVar.h = X7;
        zbbVar.Y1 = z;
        bw1Var.showDialog(zbbVar);
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // my2
    public final long a() {
        return this.d.a.l6;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean c() {
        return this.d.a.g4 == 1;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean f() {
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // my2
    public final boolean h() {
        return true;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        return false;
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void p() {
        kea sendMessagesHelper = this.d.a.getSendMessagesHelper();
        ld2 ld2Var = this.c;
        sendMessagesHelper.v0(ld2Var.getMessageObject(), null, null);
        ld2Var.a0(true);
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final e97 x() {
        return this.c.getMessageObject();
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void D(TLRPC.Document document) {
    }

    @Override // my2
    public final void H(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(dea deaVar) {
    }

    @Override // my2
    public final void P() {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
    }

    @Override // my2
    public final void w(String str) {
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
