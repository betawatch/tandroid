// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sq4 implements rq4 {
    public final int a;
    public final /* synthetic */ uq4 b;

    public sq4(uq4 uq4Var, int i) {
        this.b = uq4Var;
        this.a = i;
    }

    @Override // rq4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        uq4 uq4Var = this.b;
        sp4 sp4Var = uq4Var.z;
        int i = this.a;
        if (sp4Var == null || i >= 0 || !sp4Var.l().T(-1, 0)) {
            return uq4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
