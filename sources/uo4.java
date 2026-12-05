// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uo4 implements tu3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ l53 b;

    public uo4(l53 l53Var, ArrayList arrayList) {
        this.b = l53Var;
        this.a = arrayList;
    }

    @Override // tu3
    public final void a(axa axaVar, boolean z, float f, float f2) {
        ArrayList arrayList = axaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(axaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
