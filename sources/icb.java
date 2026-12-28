// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class icb implements ky2 {
    public final /* synthetic */ tcb a;

    public icb(tcb tcbVar) {
        this.a = tcbVar;
    }

    @Override // ky2
    public final boolean A0() {
        return false;
    }

    @Override // ky2
    public final boolean C1() {
        return false;
    }

    @Override // ky2
    public final boolean F0() {
        return true;
    }

    @Override // ky2
    public final void G(TLRPC.Document document) {
        tcb tcbVar = this.a;
        tcb.C0(tcbVar.E1, tcbVar.L1, document);
    }

    @Override // ky2
    public final boolean I() {
        return false;
    }

    @Override // ky2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override // ky2
    public final void X0(TLRPC.Document document) {
        tcb tcbVar = this.a;
        tcbVar.L1.documents.remove(document);
        boolean isEmpty = tcbVar.L1.documents.isEmpty();
        if (isEmpty) {
            tcbVar.dismiss();
        }
        tcbVar.m1.f();
        ze zeVar = new ze(3, tcbVar.K0, tcbVar.getContext());
        zeVar.r(350L);
        v9e v9eVar = new v9e();
        v9eVar.sticker = sy6.d0(document, "").document;
        ConnectionsManager.getInstance(tcbVar.a).sendRequest(v9eVar, new lk1((Object) this, isEmpty, (Object) zeVar, (byte) 16));
    }

    @Override // ky2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // ky2
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).a();
        }
        return 0L;
    }

    @Override // ky2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // ky2
    public final boolean b() {
        qcb qcbVar = this.a.U1;
        return qcbVar != null && qcbVar.b();
    }

    @Override // ky2
    public final boolean e() {
        qcb qcbVar = this.a.U1;
        return qcbVar != null && qcbVar.e();
    }

    @Override // ky2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // ky2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // ky2
    public final boolean i1() {
        return true;
    }

    @Override // ky2
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override // ky2
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // ky2
    public final boolean m() {
        return this.a.Q1 != null;
    }

    @Override // ky2
    public final boolean m2() {
        return false;
    }

    @Override // ky2
    public final boolean n0() {
        return true;
    }

    @Override // ky2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // ky2
    public final boolean q() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // ky2
    public final void q1(ofa ofaVar) {
        this.a.I0(ofaVar);
    }

    @Override // ky2
    public final boolean s() {
        return false;
    }

    @Override // ky2
    public final boolean v(int i) {
        return this.a.U1 != null;
    }

    @Override // ky2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        tcb tcbVar = this.a;
        qcb qcbVar = tcbVar.U1;
        if (qcbVar == null) {
            return;
        }
        qcbVar.d(document, str, obj, null, tcbVar.b2, z, i, 0);
        tcbVar.dismiss();
    }

    @Override // ky2
    public final xa7 z0() {
        return null;
    }

    @Override // ky2
    public final void H1() {
    }

    @Override // ky2
    public final void S() {
    }

    @Override // ky2
    public final void T1() {
    }

    @Override // ky2
    public final void V() {
    }

    @Override // ky2
    public final void B(String str) {
    }

    @Override // ky2
    public final void E0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void M(TLRPC.Document document) {
    }

    @Override // ky2
    public final void c2(String str) {
    }

    @Override // ky2
    public final void g0(TLRPC.Document document) {
    }

    @Override // ky2
    public final void h1(TLRPC.Document document) {
    }

    @Override // ky2
    public final void u0(String str) {
    }

    @Override // ky2
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ky2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // ky2
    public final void y(x7c x7cVar, boolean z) {
    }

    @Override // ky2
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    @Override // ky2
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
