// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gna implements tx2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ yc2 c;
    public final /* synthetic */ lna d;

    public gna(lna lnaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, yc2 yc2Var) {
        this.d = lnaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = yc2Var;
    }

    @Override // tx2
    public final boolean A() {
        return false;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final hx5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // tx2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        oca.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        lna lnaVar = this.d;
        nna nnaVar = lnaVar.c;
        if (inputStickerSet == null || nnaVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        u9b u9bVar = new u9b(nnaVar.s.getContext(), nnaVar.s.y1, tL_inputStickerSetID, null, null, lnaVar.b);
        u9bVar.g0 = true;
        u9bVar.h = true;
        u9bVar.Y1 = z;
        u9bVar.show();
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // tx2
    public final long a() {
        return this.d.c.s.m1;
    }

    @Override // tx2
    public final boolean b() {
        return false;
    }

    @Override // tx2
    public final boolean c() {
        return false;
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // tx2
    public final boolean h() {
        return true;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        return false;
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void p() {
        oca.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final z77 x() {
        return this.c.getMessageObject();
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(hca hcaVar) {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
