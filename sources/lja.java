// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lja implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nja b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ lja(nja njaVar, boolean z, byte b) {
        this.a = b;
        this.b = njaVar;
        this.c = z;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = njaVar.a2;
                if (z) {
                    njaVar.b2.addAll(list);
                }
                if (njaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    njaVar.d1(true, true);
                    njaVar.Z0(true);
                    break;
                }
                break;
            default:
                njaVar.U0(z, (Pair) obj);
                break;
        }
    }
}
