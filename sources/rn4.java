// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rn4 implements yt3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ s43 b;

    public rn4(s43 s43Var, ArrayList arrayList) {
        this.b = s43Var;
        this.a = arrayList;
    }

    @Override // yt3
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        ArrayList arrayList = tuaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(tuaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
