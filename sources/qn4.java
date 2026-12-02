// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
