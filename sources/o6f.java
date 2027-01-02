// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6f implements te {
    public final /* synthetic */ kf1 a;

    public /* synthetic */ o6f(kf1 kf1Var) {
        this.a = kf1Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        q6f q6fVar = (q6f) this.a.b;
        Iterator it = q6fVar.e.iterator();
        while (it.hasNext()) {
            q6fVar.e0(((Integer) it.next()).intValue());
        }
        q6fVar.e.clear();
        q6fVar.g0();
    }
}
