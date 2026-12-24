// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mta implements dz2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ yd2 c;
    public final /* synthetic */ rta d;

    public mta(rta rtaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, yd2 yd2Var) {
        this.d = rtaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = yd2Var;
    }

    @Override // dz2
    public final boolean B() {
        return false;
    }

    @Override // dz2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final String E(boolean z) {
        return null;
    }

    @Override // dz2
    public final boolean H() {
        return false;
    }

    @Override // dz2
    public final g16 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // dz2
    public final boolean M() {
        return false;
    }

    @Override // dz2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        pia.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // dz2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        rta rtaVar = this.d;
        tta ttaVar = rtaVar.c;
        if (inputStickerSet == null || ttaVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        ngb ngbVar = new ngb(ttaVar.s.getContext(), ttaVar.s.h1, tL_inputStickerSetID, null, null, rtaVar.b);
        ngbVar.g0 = true;
        ngbVar.h = true;
        ngbVar.Y1 = z;
        ngbVar.show();
    }

    @Override // dz2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // dz2
    public final boolean U() {
        return true;
    }

    @Override // dz2
    public final long a() {
        return this.d.c.s.Z0;
    }

    @Override // dz2
    public final boolean b() {
        return false;
    }

    @Override // dz2
    public final boolean c() {
        return false;
    }

    @Override // dz2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // dz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final boolean f() {
        return false;
    }

    @Override // dz2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // dz2
    public final boolean h() {
        return true;
    }

    @Override // dz2
    public final boolean j() {
        return false;
    }

    @Override // dz2
    public final boolean k(int i) {
        return false;
    }

    @Override // dz2
    public final boolean o() {
        return false;
    }

    @Override // dz2
    public final void q() {
        pia.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // dz2
    public final boolean u() {
        return true;
    }

    @Override // dz2
    public final fc7 y() {
        return this.c.getMessageObject();
    }

    @Override // dz2
    public final boolean z() {
        return false;
    }

    @Override // dz2
    public final void P() {
    }

    @Override // dz2
    public final void r() {
    }

    @Override // dz2
    public final void A(TLRPC.Document document) {
    }

    @Override // dz2
    public final void D(TLRPC.Document document) {
    }

    @Override // dz2
    public final void G(TLRPC.Document document) {
    }

    @Override // dz2
    public final void K(iia iiaVar) {
    }

    @Override // dz2
    public final void S(String str) {
    }

    @Override // dz2
    public final void m(String str) {
    }

    @Override // dz2
    public final void n(TLRPC.Document document) {
    }

    @Override // dz2
    public final void p(TLRPC.Document document) {
    }

    @Override // dz2
    public final void s(TLRPC.Document document) {
    }

    @Override // dz2
    public final void w(String str) {
    }

    @Override // dz2
    public final void L(Object obj, Object obj2) {
    }

    @Override // dz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // dz2
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    @Override // dz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // dz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
