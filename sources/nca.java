// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nca implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qca b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ nca(qca qcaVar, boolean z, byte b) {
        this.a = b;
        this.b = qcaVar;
        this.c = z;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = qcaVar.a2;
                if (z) {
                    qcaVar.b2.addAll(list);
                }
                if (qcaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    qcaVar.e1(true, true);
                    qcaVar.a1(true);
                    break;
                }
                break;
            default:
                qcaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
