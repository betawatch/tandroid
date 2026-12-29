// default package

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ms1 implements my2 {
    public final /* synthetic */ yv1 a;

    public ms1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // my2
    public final boolean F0() {
        return false;
    }

    @Override // my2
    public final boolean G() {
        return false;
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // my2
    public final long a() {
        return this.a.q6;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean b() {
        return this.a.T4();
    }

    @Override // my2
    public final boolean e() {
        return this.a.k4 == 1;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // my2
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean i1() {
        return false;
    }

    @Override // my2
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override // my2
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean m() {
        return false;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // my2
    public final boolean m2() {
        return true;
    }

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // my2
    public final boolean q() {
        return true;
    }

    @Override // my2
    public final boolean s() {
        return false;
    }

    @Override // my2
    public final boolean v(int i) {
        return true;
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.e0.d(document, str, obj, null, true, z, i, i2);
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
        if (oacVar != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null) {
                wac wacVar = new wac();
                wacVar.access_hash = oacVar.access_hash;
                wacVar.id = oacVar.id;
                meb mebVar = new meb(yv1Var.getParentActivity(), yv1Var, wacVar, null, yv1Var.e0, yv1Var.Na);
                boolean g8 = yv1Var.g8();
                mebVar.j0 = g8;
                mebVar.h = g8;
                mebVar.b2 = z;
                yv1Var.showDialog(mebVar);
            }
        }
    }

    @Override // my2
    public final dc7 z0() {
        return null;
    }

    @Override // my2
    public final void I1() {
    }

    @Override // my2
    public final void M() {
    }

    @Override // my2
    public final void U() {
    }

    @Override // my2
    public final void U1() {
    }

    @Override // my2
    public final void B(String str) {
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void E0(TLRPC.Document document) {
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
    }

    @Override // my2
    public final void X0(TLRPC.Document document) {
    }

    @Override // my2
    public final void c2(String str) {
    }

    @Override // my2
    public final void f0(TLRPC.Document document) {
    }

    @Override // my2
    public final void h1(TLRPC.Document document) {
    }

    @Override // my2
    public final void q1(hha hhaVar) {
    }

    @Override // my2
    public final void t0(String str) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
