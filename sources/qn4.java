// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class qn4 implements xt3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ s43 b;

    public qn4(s43 s43Var, ArrayList arrayList) {
        this.b = s43Var;
        this.a = arrayList;
    }

    @Override // xt3
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        ArrayList arrayList = uuaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(uuaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
