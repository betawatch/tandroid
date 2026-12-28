// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jq4 implements ew3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ j53 b;

    public jq4(j53 j53Var, ArrayList arrayList) {
        this.b = j53Var;
        this.a = arrayList;
    }

    @Override // ew3
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        ArrayList arrayList = xxaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(xxaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
