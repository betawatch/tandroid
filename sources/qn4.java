// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
