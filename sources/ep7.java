// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp7 b;
    public final /* synthetic */ a9c c;

    public /* synthetic */ ep7(jp7 jp7Var, a9c a9cVar, byte b) {
        this.a = b;
        this.b = jp7Var;
        this.c = a9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a9c a9cVar = this.c;
        jp7 jp7Var = this.b;
        switch (b) {
            case 0:
                if (!jp7Var.e(a9cVar, jp7.l(jp7Var.a))) {
                    jp7Var.b(a9cVar, new ep7(jp7Var, a9cVar, (byte) 2));
                    break;
                } else {
                    jp7Var.b.a(a9cVar);
                    break;
                }
            case 1:
                jp7Var.getClass();
                jp7Var.b(a9cVar, new ep7(jp7Var, a9cVar, (byte) 3));
                break;
            case 2:
                jp7Var.b.a(a9cVar);
                break;
            default:
                ArrayList arrayList = jp7Var.i;
                HashSet hashSet = jp7Var.e;
                fn7 fn7Var = jp7Var.b;
                String l = jp7.l(jp7Var.a);
                if (!jp7Var.e(a9cVar, l)) {
                    String a = jp7.a(a9cVar, l);
                    if (jp7Var.m((String) jp7Var.c.get(jp7.g(a9cVar)), l) && !jp7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(a9cVar);
                        fn7Var.a(a9cVar);
                        jp7Var.k = a9cVar.message.length() + jp7Var.k;
                        if (arrayList.size() < 20 && jp7Var.k < 32000) {
                            if (jp7Var.j == null) {
                                ht6 ht6Var = new ht6(jp7Var, (byte) 29);
                                jp7Var.j = ht6Var;
                                pm.i3(ht6Var, 80L);
                                break;
                            }
                        } else {
                            ht6 ht6Var2 = jp7Var.j;
                            if (ht6Var2 != null) {
                                pm.r(ht6Var2);
                            }
                            jp7Var.c();
                            break;
                        }
                    }
                } else {
                    fn7Var.a(a9cVar);
                    break;
                }
                break;
        }
    }
}
