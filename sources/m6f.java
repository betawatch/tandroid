// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m6f implements te {
    public final /* synthetic */ qf1 a;

    public /* synthetic */ m6f(qf1 qf1Var) {
        this.a = qf1Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        o6f o6fVar = (o6f) this.a.b;
        Iterator it = o6fVar.e.iterator();
        while (it.hasNext()) {
            o6fVar.e0(((Integer) it.next()).intValue());
        }
        o6fVar.e.clear();
        o6fVar.f0();
    }
}
