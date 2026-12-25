// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c0b implements l13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ dg2 c;
    public final /* synthetic */ h0b d;

    public c0b(h0b h0bVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, dg2 dg2Var) {
        this.d = h0bVar;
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
        epa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // l13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        h0b h0bVar = this.d;
        j0b j0bVar = h0bVar.c;
        if (inputStickerSet == null || j0bVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        jnb jnbVar = new jnb(j0bVar.s.getContext(), j0bVar.s.k1, tL_inputStickerSetID, null, null, h0bVar.b);
        jnbVar.j0 = true;
        jnbVar.h = true;
        jnbVar.b2 = z;
        jnbVar.show();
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
        return this.d.c.s.c1;
    }

    @Override // l13
    public final boolean b() {
        return false;
    }

    @Override // l13
    public final boolean d() {
        return false;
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
        epa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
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
