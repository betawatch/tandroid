// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ex1 implements l13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ dg2 c;
    public final /* synthetic */ gx1 d;

    public ex1(gx1 gx1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, dg2 dg2Var) {
        this.d = gx1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = dg2Var;
    }

    @Override // l13
    public final qh7 B() {
        return this.c.getMessageObject();
    }

    @Override // l13
    public final boolean D() {
        return false;
    }

    @Override // l13
    public final boolean F() {
        return false;
    }

    @Override // l13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final String I(boolean z) {
        return null;
    }

    @Override // l13
    public final boolean M() {
        return false;
    }

    @Override // l13
    public final d76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l13
    public final boolean Q() {
        return false;
    }

    @Override // l13
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        epa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        dg2 dg2Var = this.c;
        sendMessagesHelper.v0(dg2Var.getMessageObject(), arrayList, null);
        dg2Var.X(true);
    }

    @Override // l13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        wx1 wx1Var = this.d.a;
        if (inputStickerSet == null || wx1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        jnb jnbVar = new jnb(wx1Var.getParentActivity(), wx1Var, tL_inputStickerSetID, null, wx1Var.e0, wx1Var.Ma);
        boolean d8 = wx1Var.d8();
        jnbVar.j0 = d8;
        jnbVar.h = d8;
        jnbVar.b2 = z;
        wx1Var.showDialog(jnbVar);
    }

    @Override // l13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // l13
    public final boolean Z() {
        return true;
    }

    @Override // l13
    public final long a() {
        return this.d.a.p6;
    }

    @Override // l13
    public final boolean b() {
        return false;
    }

    @Override // l13
    public final boolean d() {
        return this.d.a.k4 == 1;
    }

    @Override // l13
    public final TLRPC.TL_messageMediaPoll e() {
        return this.a;
    }

    @Override // l13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final boolean h() {
        return false;
    }

    @Override // l13
    public final TLRPC.PollAnswer j() {
        return this.b;
    }

    @Override // l13
    public final boolean l() {
        return true;
    }

    @Override // l13
    public final boolean n() {
        return false;
    }

    @Override // l13
    public final boolean o(int i) {
        return false;
    }

    @Override // l13
    public final boolean s() {
        return false;
    }

    @Override // l13
    public final void u() {
        epa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        dg2 dg2Var = this.c;
        sendMessagesHelper.v0(dg2Var.getMessageObject(), null, null);
        dg2Var.X(true);
    }

    @Override // l13
    public final boolean y() {
        return true;
    }

    @Override // l13
    public final void S() {
    }

    @Override // l13
    public final void v() {
    }

    @Override // l13
    public final void A(String str) {
    }

    @Override // l13
    public final void E(TLRPC.Document document) {
    }

    @Override // l13
    public final void H(TLRPC.Document document) {
    }

    @Override // l13
    public final void K(TLRPC.Document document) {
    }

    @Override // l13
    public final void O(xoa xoaVar) {
    }

    @Override // l13
    public final void V(String str) {
    }

    @Override // l13
    public final void q(String str) {
    }

    @Override // l13
    public final void r(TLRPC.Document document) {
    }

    @Override // l13
    public final void t(TLRPC.Document document) {
    }

    @Override // l13
    public final void w(TLRPC.Document document) {
    }

    @Override // l13
    public final void P(Object obj, Object obj2) {
    }

    @Override // l13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l13
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }

    @Override // l13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // l13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
