// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ks1 implements ky2 {
    public final /* synthetic */ yv1 a;

    public ks1(yv1 yv1Var) {
        this.a = yv1Var;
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
        return false;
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
    public final String Z0(boolean z) {
        return null;
    }

    @Override // ky2
    public final long a() {
        return this.a.q6;
    }

    @Override // ky2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // ky2
    public final boolean b() {
        return this.a.T4();
    }

    @Override // ky2
    public final boolean e() {
        return this.a.k4 == 1;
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
        return false;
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
        return false;
    }

    @Override // ky2
    public final boolean m2() {
        return true;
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
        return true;
    }

    @Override // ky2
    public final boolean s() {
        return false;
    }

    @Override // ky2
    public final boolean v(int i) {
        return true;
    }

    @Override // ky2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.e0.d(document, str, obj, null, true, z, i, i2);
    }

    @Override // ky2
    public final void y(x7c x7cVar, boolean z) {
        if (x7cVar != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null) {
                f8c f8cVar = new f8c();
                f8cVar.access_hash = x7cVar.access_hash;
                f8cVar.id = x7cVar.id;
                tcb tcbVar = new tcb(yv1Var.getParentActivity(), yv1Var, f8cVar, null, yv1Var.e0, yv1Var.Na);
                boolean g8 = yv1Var.g8();
                tcbVar.j0 = g8;
                tcbVar.h = g8;
                tcbVar.b2 = z;
                yv1Var.showDialog(tcbVar);
            }
        }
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
    public final void G(TLRPC.Document document) {
    }

    @Override // ky2
    public final void M(TLRPC.Document document) {
    }

    @Override // ky2
    public final void X0(TLRPC.Document document) {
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
    public final void q1(ofa ofaVar) {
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
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    @Override // ky2
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
