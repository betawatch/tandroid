// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ov1 implements gz2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ yd2 c;
    public final /* synthetic */ qv1 d;

    public ov1(qv1 qv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, yd2 yd2Var) {
        this.d = qv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = yd2Var;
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
    public final v06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final void M() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        tga sendMessagesHelper = this.d.a.getSendMessagesHelper();
        yd2 yd2Var = this.c;
        sendMessagesHelper.v0(yd2Var.getMessageObject(), arrayList, null);
        yd2Var.Z(true);
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        gw1 gw1Var = this.d.a;
        if (inputStickerSet == null || gw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        seb sebVar = new seb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Ga);
        boolean U7 = gw1Var.U7();
        sebVar.g0 = U7;
        sebVar.h = U7;
        sebVar.Y1 = z;
        gw1Var.showDialog(sebVar);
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
        return this.d.a.l6;
    }

    @Override // gz2
    public final boolean b() {
        return false;
    }

    @Override // gz2
    public final boolean c() {
        return this.d.a.g4 == 1;
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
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
        return this.b;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        return false;
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void q() {
        tga sendMessagesHelper = this.d.a.getSendMessagesHelper();
        yd2 yd2Var = this.c;
        sendMessagesHelper.v0(yd2Var.getMessageObject(), null, null);
        yd2Var.Z(true);
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final db7 x() {
        return this.c.getMessageObject();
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
    public final void J(mga mgaVar) {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void m(String str) {
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
