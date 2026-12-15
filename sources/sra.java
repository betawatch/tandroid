// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sra implements gz2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ yd2 c;
    public final /* synthetic */ xra d;

    public sra(xra xraVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, yd2 yd2Var) {
        this.d = xraVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = yd2Var;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final s06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final void M() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        qga.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        xra xraVar = this.d;
        zra zraVar = xraVar.c;
        if (inputStickerSet == null || zraVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        peb pebVar = new peb(zraVar.s.getContext(), zraVar.s.y1, tL_inputStickerSetID, null, null, xraVar.b);
        pebVar.g0 = true;
        pebVar.h = true;
        pebVar.Y1 = z;
        pebVar.show();
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // gz2
    public final boolean T() {
        return true;
    }

    @Override // gz2
    public final long a() {
        return this.d.c.s.m1;
    }

    @Override // gz2
    public final boolean b() {
        return false;
    }

    @Override // gz2
    public final boolean c() {
        return false;
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final boolean f() {
        return false;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        return false;
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void q() {
        qga.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final ab7 x() {
        return this.c.getMessageObject();
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(jga jgaVar) {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void m(String str) {
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
