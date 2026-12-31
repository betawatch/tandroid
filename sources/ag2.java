// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ag2 implements gg5 {
    public final /* synthetic */ mg5 a;
    public final /* synthetic */ ig2 b;

    public ag2(ig2 ig2Var, mg5 mg5Var) {
        this.b = ig2Var;
        this.a = mg5Var;
    }

    @Override // gg5
    public final void e(s8d s8dVar) {
        this.b.E0(s8dVar.id, null, null, null, "", true, 0, false);
    }

    @Override // gg5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ig2 ig2Var = this.b;
        ig2Var.getMessagesController().l(ig2Var.n, ig2Var, arrayList, i, new lx(this, (byte) 6), new y42((byte) 1), null);
    }
}
