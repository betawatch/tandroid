// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bla implements xw2 {
    public final /* synthetic */ hgc a;
    public final /* synthetic */ toc b;
    public final /* synthetic */ hc2 c;
    public final /* synthetic */ dla d;

    public bla(dla dlaVar, hgc hgcVar, toc tocVar, hc2 hc2Var) {
        this.d = dlaVar;
        this.a = hgcVar;
        this.b = tocVar;
        this.c = hc2Var;
    }

    @Override // xw2
    public final void C1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        hba.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // xw2
    public final boolean D0() {
        return false;
    }

    @Override // xw2
    public final boolean H0(TLRPC.Document document) {
        return false;
    }

    @Override // xw2
    public final boolean I() {
        return false;
    }

    @Override // xw2
    public final void Q() {
        hba.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // xw2
    public final String V0(boolean z) {
        return null;
    }

    @Override // xw2
    public final boolean V1(TLRPC.Document document) {
        return false;
    }

    @Override // xw2
    public final long a() {
        return this.d.c.s.c1;
    }

    @Override // xw2
    public final boolean b() {
        return false;
    }

    @Override // xw2
    public final Boolean b2(TLRPC.Document document) {
        return null;
    }

    @Override // xw2
    public final boolean c1() {
        return false;
    }

    @Override // xw2
    public final boolean e() {
        return false;
    }

    @Override // xw2
    public final boolean e2() {
        return true;
    }

    @Override // xw2
    public final hgc f() {
        return this.a;
    }

    @Override // xw2
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override // xw2
    public final boolean h0() {
        return true;
    }

    @Override // xw2
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override // xw2
    public final boolean l() {
        return false;
    }

    @Override // xw2
    public final toc n() {
        return this.b;
    }

    @Override // xw2
    public final boolean p() {
        return true;
    }

    @Override // xw2
    public final boolean p1() {
        return false;
    }

    @Override // xw2
    public final boolean r() {
        return false;
    }

    @Override // xw2
    public final boolean v(int i) {
        return false;
    }

    @Override // xw2
    public final z77 y0() {
        return this.c.getMessageObject();
    }

    @Override // xw2
    public final void z(q6c q6cVar, boolean z) {
        dla dlaVar = this.d;
        ela elaVar = dlaVar.c;
        if (q6cVar == null || elaVar.s.getContext() == null) {
            return;
        }
        a7c a7cVar = new a7c();
        a7cVar.access_hash = q6cVar.access_hash;
        a7cVar.id = q6cVar.id;
        l7b l7bVar = new l7b(elaVar.s.getContext(), elaVar.s.k1, a7cVar, null, null, dlaVar.b);
        l7bVar.j0 = true;
        l7bVar.h = true;
        l7bVar.b2 = z;
        l7bVar.show();
    }

    @Override // xw2
    public final boolean z0() {
        return false;
    }

    @Override // xw2
    public final void O1() {
    }

    @Override // xw2
    public final void T() {
    }

    @Override // xw2
    public final void C0(TLRPC.Document document) {
    }

    @Override // xw2
    public final void E(String str) {
    }

    @Override // xw2
    public final void F(TLRPC.Document document) {
    }

    @Override // xw2
    public final void L(TLRPC.Document document) {
    }

    @Override // xw2
    public final void T0(TLRPC.Document document) {
    }

    @Override // xw2
    public final void W1(String str) {
    }

    @Override // xw2
    public final void b1(TLRPC.Document document) {
    }

    @Override // xw2
    public final void g0(TLRPC.Document document) {
    }

    @Override // xw2
    public final void k1(bba bbaVar) {
    }

    @Override // xw2
    public final void t0(String str) {
    }

    @Override // xw2
    public final void J0(rzc rzcVar, String str) {
    }

    @Override // xw2
    public final void o1(Object obj, Object obj2) {
    }

    @Override // xw2
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    @Override // xw2
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // xw2
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
