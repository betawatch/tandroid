// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hu1 implements xw2 {
    public final /* synthetic */ hgc a;
    public final /* synthetic */ toc b;
    public final /* synthetic */ hc2 c;
    public final /* synthetic */ iu1 d;

    public hu1(iu1 iu1Var, hgc hgcVar, toc tocVar, hc2 hc2Var) {
        this.d = iu1Var;
        this.a = hgcVar;
        this.b = tocVar;
        this.c = hc2Var;
    }

    @Override // xw2
    public final void C1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        hba sendMessagesHelper = this.d.a.getSendMessagesHelper();
        hc2 hc2Var = this.c;
        sendMessagesHelper.v0(hc2Var.getMessageObject(), arrayList, null);
        hc2Var.Y(true);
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
        hba sendMessagesHelper = this.d.a.getSendMessagesHelper();
        hc2 hc2Var = this.c;
        sendMessagesHelper.v0(hc2Var.getMessageObject(), null, null);
        hc2Var.Y(true);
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
        return this.d.a.q6;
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
        return this.d.a.k4 == 1;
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
        wu1 wu1Var = this.d.a;
        if (q6cVar == null || wu1Var.getParentActivity() == null) {
            return;
        }
        a7c a7cVar = new a7c();
        a7cVar.access_hash = q6cVar.access_hash;
        a7cVar.id = q6cVar.id;
        l7b l7bVar = new l7b(wu1Var.getParentActivity(), wu1Var, a7cVar, null, wu1Var.e0, wu1Var.Na);
        boolean g8 = wu1Var.g8();
        l7bVar.j0 = g8;
        l7bVar.h = g8;
        l7bVar.b2 = z;
        wu1Var.showDialog(l7bVar);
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
