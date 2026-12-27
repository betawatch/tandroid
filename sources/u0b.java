// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u0b implements f13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ wf2 c;
    public final /* synthetic */ z0b d;

    public u0b(z0b z0bVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, wf2 wf2Var) {
        this.d = z0bVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = wf2Var;
    }

    @Override // f13
    public final vh7 D() {
        return this.c.getMessageObject();
    }

    @Override // f13
    public final boolean E() {
        return false;
    }

    @Override // f13
    public final boolean G() {
        return false;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final String J(boolean z) {
        return null;
    }

    @Override // f13
    public final boolean L() {
        return false;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final boolean Q() {
        return false;
    }

    @Override // f13
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        wpa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        z0b z0bVar = this.d;
        b1b b1bVar = z0bVar.c;
        if (inputStickerSet == null || b1bVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        bob bobVar = new bob(b1bVar.s.getContext(), b1bVar.s.k1, tL_inputStickerSetID, null, null, z0bVar.b);
        bobVar.j0 = true;
        bobVar.h = true;
        bobVar.b2 = z;
        bobVar.show();
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // f13
    public final boolean Z() {
        return true;
    }

    @Override // f13
    public final long a() {
        return this.d.c.s.c1;
    }

    @Override // f13
    public final boolean b() {
        return false;
    }

    @Override // f13
    public final boolean d() {
        return false;
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return this.a;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final boolean g() {
        return false;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return this.b;
    }

    @Override // f13
    public final boolean k() {
        return true;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        return false;
    }

    @Override // f13
    public final boolean s() {
        return false;
    }

    @Override // f13
    public final void v() {
        wpa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // f13
    public final boolean z() {
        return true;
    }

    @Override // f13
    public final void T() {
    }

    @Override // f13
    public final void w() {
    }

    @Override // f13
    public final void B(String str) {
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
    }

    @Override // f13
    public final void O(ppa ppaVar) {
    }

    @Override // f13
    public final void W(String str) {
    }

    @Override // f13
    public final void p(String str) {
    }

    @Override // f13
    public final void r(TLRPC.Document document) {
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
