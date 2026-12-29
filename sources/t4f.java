// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t4f implements keb {
    public final /* synthetic */ oac a;
    public final /* synthetic */ y4f b;

    public t4f(y4f y4fVar, oac oacVar) {
        this.b = y4fVar;
        this.a = oacVar;
    }

    @Override // keb
    public final void a() {
        y4f y4fVar = this.b;
        gh9 adapter = y4fVar.n.getAdapter();
        x4f x4fVar = y4fVar.s;
        oac oacVar = this.a;
        int i = 0;
        if (adapter == x4fVar) {
            while (i < x4fVar.e.size()) {
                juc jucVar = (juc) x4fVar.e.get(i);
                if (jucVar.set.id == oacVar.id) {
                    x4fVar.F(jucVar, null);
                    return;
                }
                i++;
            }
            return;
        }
        seb sebVar = y4fVar.w;
        ArrayList arrayList = sebVar.I;
        while (i < arrayList.size()) {
            juc jucVar2 = (juc) arrayList.get(i);
            if (jucVar2.set.id == oacVar.id) {
                sebVar.F(jucVar2, null);
                return;
            }
            i++;
        }
    }
}
