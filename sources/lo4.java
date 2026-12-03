// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class lo4 implements ru3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ l53 b;

    public lo4(l53 l53Var, ArrayList arrayList) {
        this.b = l53Var;
        this.a = arrayList;
    }

    @Override // ru3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        ArrayList arrayList = nvaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(nvaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
