// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class q87 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ q87(rd7 rd7Var, ArrayList arrayList, long j, vtd vtdVar, jlb jlbVar, xj6 xj6Var, int i, long j2) {
        this.b = rd7Var;
        this.f = arrayList;
        this.c = j;
        this.h = vtdVar;
        this.n = jlbVar;
        this.r = xj6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                rd7 rd7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                hg7 hg7Var = (hg7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                gd7 gd7Var = (gd7) this.r;
                if (!zArr[0]) {
                    pm.h3(new mg(rd7Var, zArr, hg7Var.R(j), r8, j2, i2, gd7Var, (byte) 3));
                    break;
                }
                break;
            default:
                rd7 rd7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                vtd vtdVar = (vtd) this.h;
                jlb jlbVar = (jlb) this.n;
                xj6 xj6Var = (xj6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        z4d z4dVar = (z4d) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] h2 = rd7Var2.getMessagesStorage().h2(z4dVar.random_id, -j3, null, z4dVar.id, 0, -1, 0);
                        if (h2 != null) {
                            sparseArray.put(z4dVar.id, h2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        pm.h3(new u97(rd7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new cb7(rd7Var2, vtdVar, j3, jlbVar, xj6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ q87(rd7 rd7Var, boolean[] zArr, hg7 hg7Var, long j, Runnable[] runnableArr, long j2, int i, gd7 gd7Var) {
        this.b = rd7Var;
        this.f = zArr;
        this.h = hg7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = gd7Var;
    }
}
