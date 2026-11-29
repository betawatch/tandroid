// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bla implements vx2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ bd2 c;
    public final /* synthetic */ gla d;

    public bla(gla glaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, bd2 bd2Var) {
        this.d = glaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = bd2Var;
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
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        jaa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        gla glaVar = this.d;
        ila ilaVar = glaVar.c;
        if (inputStickerSet == null || ilaVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        p7b p7bVar = new p7b(ilaVar.s.getContext(), ilaVar.s.y1, tL_inputStickerSetID, null, null, glaVar.b);
        p7bVar.i0 = true;
        p7bVar.n = true;
        p7bVar.c2 = z;
        p7bVar.show();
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
        return this.d.c.s.m1;
    }

    @Override // vx2
    public final boolean b() {
        return false;
    }

    @Override // vx2
    public final boolean c() {
        return false;
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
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
        return this.b;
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
        return false;
    }

    @Override // vx2
    public final boolean o() {
        return false;
    }

    @Override // vx2
    public final void q() {
        jaa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final s67 y() {
        return this.c.getMessageObject();
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // vx2
    public final void P() {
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

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
