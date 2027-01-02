// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ff2 implements ke5 {
    public final /* synthetic */ qe5 a;
    public final /* synthetic */ nf2 b;

    public ff2(nf2 nf2Var, qe5 qe5Var) {
        this.b = nf2Var;
        this.a = qe5Var;
    }

    @Override // ke5
    public final void g(w8d w8dVar) {
        this.b.F0(w8dVar.id, null, null, null, "", true, 0, false);
    }

    @Override // ke5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        nf2 nf2Var = this.b;
        nf2Var.getMessagesController().l(nf2Var.n, nf2Var, arrayList, i, new lx(this, (byte) 6), new l42((byte) 1), null);
    }
}
