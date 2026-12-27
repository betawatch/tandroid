// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v3e implements ve {
    public final /* synthetic */ x3e a;

    public /* synthetic */ v3e(x3e x3eVar) {
        this.a = x3eVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        a4e a4eVar = this.a.a;
        Iterator it = a4eVar.e.iterator();
        while (it.hasNext()) {
            a4eVar.h0(((Integer) it.next()).intValue());
        }
        a4eVar.e.clear();
        a4eVar.i0();
    }
}
