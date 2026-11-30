// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ku1 implements yw2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ ec2 c;
    public final /* synthetic */ mu1 d;

    public ku1(mu1 mu1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, ec2 ec2Var) {
        this.d = mu1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = ec2Var;
    }

    @Override // yw2
    public final boolean A() {
        return false;
    }

    @Override // yw2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final String E(boolean z) {
        return null;
    }

    @Override // yw2
    public final boolean H() {
        return false;
    }

    @Override // yw2
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // yw2
    public final boolean M() {
        return false;
    }

    @Override // yw2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        eaa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        ec2 ec2Var = this.c;
        sendMessagesHelper.v0(ec2Var.getMessageObject(), arrayList, null);
        ec2Var.b0(true);
    }

    @Override // yw2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        cv1 cv1Var = this.d.a;
        if (inputStickerSet == null || cv1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        i7b i7bVar = new i7b(cv1Var.getParentActivity(), cv1Var, tL_inputStickerSetID, null, cv1Var.a0, cv1Var.Ca);
        boolean X7 = cv1Var.X7();
        i7bVar.i0 = X7;
        i7bVar.n = X7;
        i7bVar.c2 = z;
        cv1Var.showDialog(i7bVar);
    }

    @Override // yw2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // yw2
    public final boolean T() {
        return true;
    }

    @Override // yw2
    public final long a() {
        return this.d.a.l6;
    }

    @Override // yw2
    public final boolean b() {
        return false;
    }

    @Override // yw2
    public final boolean c() {
        return this.d.a.g4 == 1;
    }

    @Override // yw2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // yw2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final boolean f() {
        return false;
    }

    @Override // yw2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // yw2
    public final boolean h() {
        return true;
    }

    @Override // yw2
    public final boolean i() {
        return false;
    }

    @Override // yw2
    public final boolean j(int i) {
        return false;
    }

    @Override // yw2
    public final boolean n() {
        return false;
    }

    @Override // yw2
    public final void p() {
        eaa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        ec2 ec2Var = this.c;
        sendMessagesHelper.v0(ec2Var.getMessageObject(), null, null);
        ec2Var.b0(true);
    }

    @Override // yw2
    public final boolean u() {
        return true;
    }

    @Override // yw2
    public final y57 x() {
        return this.c.getMessageObject();
    }

    @Override // yw2
    public final boolean y() {
        return false;
    }

    @Override // yw2
    public final void O() {
    }

    @Override // yw2
    public final void r() {
    }

    @Override // yw2
    public final void D(TLRPC.Document document) {
    }

    @Override // yw2
    public final void G(TLRPC.Document document) {
    }

    @Override // yw2
    public final void K(w9a w9aVar) {
    }

    @Override // yw2
    public final void R(String str) {
    }

    @Override // yw2
    public final void l(String str) {
    }

    @Override // yw2
    public final void m(TLRPC.Document document) {
    }

    @Override // yw2
    public final void o(TLRPC.Document document) {
    }

    @Override // yw2
    public final void s(TLRPC.Document document) {
    }

    @Override // yw2
    public final void w(String str) {
    }

    @Override // yw2
    public final void z(TLRPC.Document document) {
    }

    @Override // yw2
    public final void L(Object obj, Object obj2) {
    }

    @Override // yw2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // yw2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // yw2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yw2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
