// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class beb implements my2 {
    public final /* synthetic */ meb a;

    public beb(meb mebVar) {
        this.a = mebVar;
    }

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
        meb mebVar = this.a;
        meb.C0(mebVar.E1, mebVar.L1, document);
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // my2
    public final boolean F0() {
        return true;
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
    public final void X0(TLRPC.Document document) {
        meb mebVar = this.a;
        mebVar.L1.documents.remove(document);
        boolean isEmpty = mebVar.L1.documents.isEmpty();
        if (isEmpty) {
            mebVar.dismiss();
        }
        mebVar.m1.f();
        ze zeVar = new ze(3, mebVar.K0, mebVar.getContext());
        zeVar.r(350L);
        sce sceVar = new sce();
        sceVar.sticker = zz6.d0(document, "").document;
        ConnectionsManager.getInstance(mebVar.a).sendRequest(sceVar, new mk1((Object) this, isEmpty, (Object) zeVar, (byte) 16));
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // my2
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).a();
        }
        return 0L;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean b() {
        jeb jebVar = this.a.U1;
        return jebVar != null && jebVar.b();
    }

    @Override // my2
    public final boolean e() {
        jeb jebVar = this.a.U1;
        return jebVar != null && jebVar.e();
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
        return true;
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
        return this.a.Q1 != null;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // my2
    public final boolean m2() {
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // my2
    public final boolean q() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // my2
    public final void q1(hha hhaVar) {
        this.a.I0(hhaVar);
    }

    @Override // my2
    public final boolean s() {
        return false;
    }

    @Override // my2
    public final boolean v(int i) {
        return this.a.U1 != null;
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        meb mebVar = this.a;
        jeb jebVar = mebVar.U1;
        if (jebVar == null) {
            return;
        }
        jebVar.d(document, str, obj, null, mebVar.b2, z, i, 0);
        mebVar.dismiss();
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
    public final void E0(TLRPC.Document document) {
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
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
    public final void t0(String str) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
