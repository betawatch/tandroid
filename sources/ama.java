// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ama implements ax2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ fc2 c;
    public final /* synthetic */ fma d;

    public ama(fma fmaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, fc2 fc2Var) {
        this.d = fmaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = fc2Var;
    }

    @Override // ax2
    public final boolean A() {
        return false;
    }

    @Override // ax2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final String E(boolean z) {
        return null;
    }

    @Override // ax2
    public final boolean H() {
        return false;
    }

    @Override // ax2
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ax2
    public final boolean M() {
        return false;
    }

    @Override // ax2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        kba.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // ax2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        fma fmaVar = this.d;
        hma hmaVar = fmaVar.c;
        if (inputStickerSet == null || hmaVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        p8b p8bVar = new p8b(hmaVar.s.getContext(), hmaVar.s.y1, tL_inputStickerSetID, null, null, fmaVar.b);
        p8bVar.i0 = true;
        p8bVar.n = true;
        p8bVar.c2 = z;
        p8bVar.show();
    }

    @Override // ax2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ax2
    public final boolean U() {
        return true;
    }

    @Override // ax2
    public final long a() {
        return this.d.c.s.m1;
    }

    @Override // ax2
    public final boolean b() {
        return false;
    }

    @Override // ax2
    public final boolean c() {
        return false;
    }

    @Override // ax2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // ax2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final boolean f() {
        return false;
    }

    @Override // ax2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // ax2
    public final boolean h() {
        return true;
    }

    @Override // ax2
    public final boolean i() {
        return false;
    }

    @Override // ax2
    public final boolean j(int i) {
        return false;
    }

    @Override // ax2
    public final boolean n() {
        return false;
    }

    @Override // ax2
    public final void p() {
        kba.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // ax2
    public final boolean u() {
        return true;
    }

    @Override // ax2
    public final a77 x() {
        return this.c.getMessageObject();
    }

    @Override // ax2
    public final boolean y() {
        return false;
    }

    @Override // ax2
    public final void D(TLRPC.Document document) {
    }

    @Override // ax2
    public final void G(TLRPC.Document document) {
    }

    @Override // ax2
    public final void K(dba dbaVar) {
    }

    @Override // ax2
    public final void O() {
    }

    @Override // ax2
    public final void S(String str) {
    }

    @Override // ax2
    public final void l(String str) {
    }

    @Override // ax2
    public final void m(TLRPC.Document document) {
    }

    @Override // ax2
    public final void o(TLRPC.Document document) {
    }

    @Override // ax2
    public final void q() {
    }

    @Override // ax2
    public final void r(TLRPC.Document document) {
    }

    @Override // ax2
    public final void w(String str) {
    }

    @Override // ax2
    public final void z(TLRPC.Document document) {
    }

    @Override // ax2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ax2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ax2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // ax2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ax2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
