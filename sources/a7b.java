// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a7b implements xw2 {
    public final /* synthetic */ l7b a;

    public a7b(l7b l7bVar) {
        this.a = l7bVar;
    }

    @Override // xw2
    public final boolean D0() {
        return true;
    }

    @Override // xw2
    public final void F(TLRPC.Document document) {
        l7b l7bVar = this.a;
        l7b.B0(l7bVar.E1, l7bVar.L1, document);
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
    public final void T0(TLRPC.Document document) {
        l7b l7bVar = this.a;
        l7bVar.L1.documents.remove(document);
        boolean isEmpty = l7bVar.L1.documents.isEmpty();
        if (isEmpty) {
            l7bVar.dismiss();
        }
        l7bVar.m1.f();
        bf bfVar = new bf(3, l7bVar.K0, l7bVar.getContext());
        bfVar.r(350L);
        tle tleVar = new tle();
        tleVar.sticker = cw6.d0(document, "").document;
        ConnectionsManager.getInstance(l7bVar.a).sendRequest(tleVar, new vj1((Object) this, isEmpty, (Object) bfVar, (byte) 16));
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
        e eVar = this.a.E1;
        if (eVar instanceof wu1) {
            return ((wu1) eVar).a();
        }
        return 0L;
    }

    @Override // xw2
    public final boolean b() {
        i7b i7bVar = this.a.U1;
        return i7bVar != null && i7bVar.b();
    }

    @Override // xw2
    public final Boolean b2(TLRPC.Document document) {
        return null;
    }

    @Override // xw2
    public final boolean c1() {
        return true;
    }

    @Override // xw2
    public final boolean e() {
        i7b i7bVar = this.a.U1;
        return i7bVar != null && i7bVar.e();
    }

    @Override // xw2
    public final boolean e2() {
        return false;
    }

    @Override // xw2
    public final hgc f() {
        return null;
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
    public final void k1(bba bbaVar) {
        this.a.I0(bbaVar);
    }

    @Override // xw2
    public final boolean l() {
        return this.a.Q1 != null;
    }

    @Override // xw2
    public final toc n() {
        return null;
    }

    @Override // xw2
    public final boolean p() {
        rzc rzcVar;
        dpd dpdVar = this.a.L1;
        return dpdVar == null || (rzcVar = dpdVar.set) == null || !rzcVar.emojis;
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
        return this.a.U1 != null;
    }

    @Override // xw2
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        l7b l7bVar = this.a;
        i7b i7bVar = l7bVar.U1;
        if (i7bVar == null) {
            return;
        }
        i7bVar.d(document, str, obj, null, l7bVar.b2, z, i, 0);
        l7bVar.dismiss();
    }

    @Override // xw2
    public final z77 y0() {
        return null;
    }

    @Override // xw2
    public final boolean z0() {
        return false;
    }

    @Override // xw2
    public final void C1() {
    }

    @Override // xw2
    public final void O1() {
    }

    @Override // xw2
    public final void Q() {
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
    public final void L(TLRPC.Document document) {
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
    public final void t0(String str) {
    }

    @Override // xw2
    public final void J0(rzc rzcVar, String str) {
    }

    @Override // xw2
    public final void o1(Object obj, Object obj2) {
    }

    @Override // xw2
    public final void z(q6c q6cVar, boolean z) {
    }

    @Override // xw2
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    @Override // xw2
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
