// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class em4 implements ft3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ s23 b;

    public em4(s23 s23Var, ArrayList arrayList) {
        this.b = s23Var;
        this.a = arrayList;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
        ArrayList arrayList = eoaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(eoaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
