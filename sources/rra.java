// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rra implements my2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ pd2 c;
    public final /* synthetic */ wra d;

    public rra(wra wraVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, pd2 pd2Var) {
        this.d = wraVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = pd2Var;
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
    public final void I1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        oha.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final void M() {
        oha.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // my2
    public final String Z0(boolean z) {
        return null;
    }

    @Override // my2
    public final long a() {
        return this.d.c.s.c1;
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean e() {
        return false;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return this.a;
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
        return this.b;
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
        return false;
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
        wra wraVar = this.d;
        xra xraVar = wraVar.c;
        if (oacVar == null || xraVar.s.getContext() == null) {
            return;
        }
        wac wacVar = new wac();
        wacVar.access_hash = oacVar.access_hash;
        wacVar.id = oacVar.id;
        meb mebVar = new meb(xraVar.s.getContext(), xraVar.s.k1, wacVar, null, null, wraVar.b);
        mebVar.j0 = true;
        mebVar.h = true;
        mebVar.b2 = z;
        mebVar.show();
    }

    @Override // my2
    public final dc7 z0() {
        return this.c.getMessageObject();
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

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
