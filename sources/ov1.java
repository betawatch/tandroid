// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ov1 implements ry2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ qd2 c;
    public final /* synthetic */ qv1 d;

    public ov1(qv1 qv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, qd2 qd2Var) {
        this.d = qv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = qd2Var;
    }

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final String D(boolean z) {
        return null;
    }

    @Override // ry2
    public final boolean H() {
        return false;
    }

    @Override // ry2
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ry2
    public final boolean M() {
        return false;
    }

    @Override // ry2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        vea sendMessagesHelper = this.d.a.getSendMessagesHelper();
        qd2 qd2Var = this.c;
        sendMessagesHelper.v0(qd2Var.getMessageObject(), arrayList, null);
        qd2Var.b0(true);
    }

    @Override // ry2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        gw1 gw1Var = this.d.a;
        if (inputStickerSet == null || gw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        icb icbVar = new icb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Da);
        boolean X7 = gw1Var.X7();
        icbVar.g0 = X7;
        icbVar.h = X7;
        icbVar.Y1 = z;
        gw1Var.showDialog(icbVar);
    }

    @Override // ry2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ry2
    public final boolean U() {
        return true;
    }

    @Override // ry2
    public final long a() {
        return this.d.a.l6;
    }

    @Override // ry2
    public final boolean b() {
        return false;
    }

    @Override // ry2
    public final boolean c() {
        return this.d.a.g4 == 1;
    }

    @Override // ry2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // ry2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final boolean f() {
        return false;
    }

    @Override // ry2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // ry2
    public final boolean h() {
        return true;
    }

    @Override // ry2
    public final boolean i() {
        return false;
    }

    @Override // ry2
    public final boolean j(int i) {
        return false;
    }

    @Override // ry2
    public final boolean n() {
        return false;
    }

    @Override // ry2
    public final void p() {
        vea sendMessagesHelper = this.d.a.getSendMessagesHelper();
        qd2 qd2Var = this.c;
        sendMessagesHelper.v0(qd2Var.getMessageObject(), null, null);
        qd2Var.b0(true);
    }

    @Override // ry2
    public final boolean t() {
        return true;
    }

    @Override // ry2
    public final k97 w() {
        return this.c.getMessageObject();
    }

    @Override // ry2
    public final boolean x() {
        return false;
    }

    @Override // ry2
    public final boolean z() {
        return false;
    }

    @Override // ry2
    public final void B(TLRPC.Document document) {
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
    }

    @Override // ry2
    public final void J(oea oeaVar) {
    }

    @Override // ry2
    public final void P() {
    }

    @Override // ry2
    public final void S(String str) {
    }

    @Override // ry2
    public final void l(String str) {
    }

    @Override // ry2
    public final void m(TLRPC.Document document) {
    }

    @Override // ry2
    public final void o(TLRPC.Document document) {
    }

    @Override // ry2
    public final void q() {
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
    }

    @Override // ry2
    public final void v(String str) {
    }

    @Override // ry2
    public final void y(TLRPC.Document document) {
    }

    @Override // ry2
    public final void K(Object obj, Object obj2) {
    }

    @Override // ry2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ry2
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    @Override // ry2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ry2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
