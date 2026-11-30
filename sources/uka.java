// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uka implements yw2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ ec2 c;
    public final /* synthetic */ zka d;

    public uka(zka zkaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, ec2 ec2Var) {
        this.d = zkaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = ec2Var;
    }

    @Override // yw2
    public final boolean A() {
        return false;
    }

    @Override // yw2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final String E(boolean z) {
        return null;
    }

    @Override // yw2
    public final boolean H() {
        return false;
    }

    @Override // yw2
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // yw2
    public final boolean M() {
        return false;
    }

    @Override // yw2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        eaa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // yw2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        zka zkaVar = this.d;
        bla blaVar = zkaVar.c;
        if (inputStickerSet == null || blaVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        i7b i7bVar = new i7b(blaVar.s.getContext(), blaVar.s.y1, tL_inputStickerSetID, null, null, zkaVar.b);
        i7bVar.i0 = true;
        i7bVar.n = true;
        i7bVar.c2 = z;
        i7bVar.show();
    }

    @Override // yw2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // yw2
    public final boolean T() {
        return true;
    }

    @Override // yw2
    public final long a() {
        return this.d.c.s.m1;
    }

    @Override // yw2
    public final boolean b() {
        return false;
    }

    @Override // yw2
    public final boolean c() {
        return false;
    }

    @Override // yw2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // yw2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final boolean f() {
        return false;
    }

    @Override // yw2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // yw2
    public final boolean h() {
        return true;
    }

    @Override // yw2
    public final boolean i() {
        return false;
    }

    @Override // yw2
    public final boolean j(int i) {
        return false;
    }

    @Override // yw2
    public final boolean n() {
        return false;
    }

    @Override // yw2
    public final void p() {
        eaa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // yw2
    public final boolean u() {
        return true;
    }

    @Override // yw2
    public final y57 x() {
        return this.c.getMessageObject();
    }

    @Override // yw2
    public final boolean y() {
        return false;
    }

    @Override // yw2
    public final void O() {
    }

    @Override // yw2
    public final void r() {
    }

    @Override // yw2
    public final void D(TLRPC.Document document) {
    }

    @Override // yw2
    public final void G(TLRPC.Document document) {
    }

    @Override // yw2
    public final void K(w9a w9aVar) {
    }

    @Override // yw2
    public final void R(String str) {
    }

    @Override // yw2
    public final void l(String str) {
    }

    @Override // yw2
    public final void m(TLRPC.Document document) {
    }

    @Override // yw2
    public final void o(TLRPC.Document document) {
    }

    @Override // yw2
    public final void s(TLRPC.Document document) {
    }

    @Override // yw2
    public final void w(String str) {
    }

    @Override // yw2
    public final void z(TLRPC.Document document) {
    }

    @Override // yw2
    public final void L(Object obj, Object obj2) {
    }

    @Override // yw2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // yw2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // yw2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yw2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
