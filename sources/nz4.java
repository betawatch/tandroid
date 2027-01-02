// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz4 implements s84, k15, uj0 {
    public final /* synthetic */ h05 a;

    public /* synthetic */ nz4(h05 h05Var) {
        this.a = h05Var;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        sja sjaVar = this.a.u2;
        if (sjaVar != null) {
            sjaVar.setTitlesAlpha(f);
        }
    }

    @Override // uj0
    public final void d(yj0 yj0Var, List list) {
        int i;
        h05 h05Var = this.a;
        ArrayList arrayList = h05Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            wq8 wq8Var = (wq8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cz4 cz4Var = (cz4) obj;
                    if (cz4Var.h() != null && cz4Var.h().equals(wq8Var.c)) {
                        cz4Var.g = wq8Var;
                        if (cz4Var.f() > j) {
                            j = cz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((cz4) obj2).f = j;
        }
        pm.h3(new sh4(h05Var, (byte) 24));
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.V5, this.a.K0);
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
