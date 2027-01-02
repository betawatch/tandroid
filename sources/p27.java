// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p27 implements Comparator {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Cloneable c;

    public p27(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    public final int a(t27 t27Var) {
        dsb dsbVar = t27Var.a;
        ArrayList arrayList = (ArrayList) this.c;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                for (int i2 = 0; i2 < Math.min(20, arrayList.size()); i2++) {
                    if (((dsb) arrayList.get(i2)).id == dsbVar.id) {
                        return (arrayList.size() - i2) + 1000000;
                    }
                }
                return -1;
            }
            if (((dsb) arrayList2.get(i)).id == dsbVar.id) {
                return i + 2000000;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r0 == r7) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        if (r7 != (-1)) goto L29;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                t27 t27Var = (t27) obj;
                t27 t27Var2 = (t27) obj2;
                boolean W2 = n57.W2(t27Var.a, true);
                if (W2 == n57.W2(t27Var2.a, true)) {
                    int a = a(t27Var);
                    int a2 = a(t27Var2);
                    if (a > a2) {
                        return -1;
                    }
                    if (a >= a2) {
                        return 0;
                    }
                } else if (W2) {
                    return -1;
                }
                return 1;
            default:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                long j = tLObject instanceof w8d ? ((w8d) tLObject).id : -((jlb) tLObject).id;
                long j2 = tLObject2 instanceof w8d ? ((w8d) tLObject2).id : -((jlb) tLObject2).id;
                xj6 xj6Var = (xj6) this.c;
                if (xj6Var.h(j) < 0 || xj6Var.h(j2) < 0) {
                    if (xj6Var.h(j) >= 0) {
                        return -1;
                    }
                    if (xj6Var.h(j2) < 0) {
                        Long valueOf = Long.valueOf(j);
                        ArrayList arrayList = this.b;
                        int indexOf = arrayList.indexOf(valueOf);
                        int indexOf2 = arrayList.indexOf(Long.valueOf(j2));
                        if (indexOf != -1) {
                            if (indexOf2 != -1) {
                                if (indexOf < indexOf2) {
                                    return -1;
                                }
                            } else if (indexOf2 == -1) {
                                return -1;
                            }
                        }
                    }
                    return 1;
                }
                return 0;
        }
    }

    public p27(xj6 xj6Var, ArrayList arrayList) {
        this.c = xj6Var;
        this.b = arrayList;
    }
}
