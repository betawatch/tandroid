// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kv1 implements ny2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ md2 c;
    public final /* synthetic */ mv1 d;

    public kv1(mv1 mv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, md2 md2Var) {
        this.d = mv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = md2Var;
    }

    @Override // ny2
    public final boolean A() {
        return false;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final String D(boolean z) {
        return null;
    }

    @Override // ny2
    public final boolean H() {
        return false;
    }

    @Override // ny2
    public final dy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ny2
    public final boolean M() {
        return false;
    }

    @Override // ny2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        dda sendMessagesHelper = this.d.a.getSendMessagesHelper();
        md2 md2Var = this.c;
        sendMessagesHelper.v0(md2Var.getMessageObject(), arrayList, null);
        md2Var.c0(true);
    }

    @Override // ny2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        cw1 cw1Var = this.d.a;
        if (inputStickerSet == null || cw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        nab nabVar = new nab(cw1Var.getParentActivity(), cw1Var, tL_inputStickerSetID, null, cw1Var.a0, cw1Var.Da);
        boolean X7 = cw1Var.X7();
        nabVar.g0 = X7;
        nabVar.h = X7;
        nabVar.Y1 = z;
        cw1Var.showDialog(nabVar);
    }

    @Override // ny2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ny2
    public final boolean U() {
        return true;
    }

    @Override // ny2
    public final long a() {
        return this.d.a.l6;
    }

    @Override // ny2
    public final boolean b() {
        return false;
    }

    @Override // ny2
    public final boolean c() {
        return this.d.a.g4 == 1;
    }

    @Override // ny2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // ny2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final boolean f() {
        return false;
    }

    @Override // ny2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // ny2
    public final boolean h() {
        return true;
    }

    @Override // ny2
    public final boolean i() {
        return false;
    }

    @Override // ny2
    public final boolean j(int i) {
        return false;
    }

    @Override // ny2
    public final boolean n() {
        return false;
    }

    @Override // ny2
    public final void p() {
        dda sendMessagesHelper = this.d.a.getSendMessagesHelper();
        md2 md2Var = this.c;
        sendMessagesHelper.v0(md2Var.getMessageObject(), null, null);
        md2Var.c0(true);
    }

    @Override // ny2
    public final boolean t() {
        return true;
    }

    @Override // ny2
    public final u87 x() {
        return this.c.getMessageObject();
    }

    @Override // ny2
    public final boolean y() {
        return false;
    }

    @Override // ny2
    public final void C(TLRPC.Document document) {
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
    }

    @Override // ny2
    public final void K(wca wcaVar) {
    }

    @Override // ny2
    public final void P() {
    }

    @Override // ny2
    public final void S(String str) {
    }

    @Override // ny2
    public final void l(String str) {
    }

    @Override // ny2
    public final void m(TLRPC.Document document) {
    }

    @Override // ny2
    public final void o(TLRPC.Document document) {
    }

    @Override // ny2
    public final void q() {
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
    }

    @Override // ny2
    public final void v(String str) {
    }

    @Override // ny2
    public final void z(TLRPC.Document document) {
    }

    @Override // ny2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ny2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ny2
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }

    @Override // ny2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ny2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
