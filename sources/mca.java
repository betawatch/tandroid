// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mca implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qca b;

    public /* synthetic */ mca(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = qcaVar.a2;
                oca ocaVar = qcaVar.p2;
                qcaVar.h2 = str;
                byte b2 = qcaVar.l2;
                if (b2 == 1) {
                    nm.r(ocaVar);
                    nm.i3(ocaVar, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        nm.r(ocaVar);
                        nm.i3(ocaVar, 350L);
                        break;
                    } else {
                        nm.r(ocaVar);
                        arrayList.clear();
                        arrayList.addAll(mp0.f(qcaVar.k2.id));
                        qcaVar.d1(false, true);
                        qcaVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    qcaVar.d1(false, true);
                    qcaVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = qcaVar.a2;
                if (!TextUtils.isEmpty(qcaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    qcaVar.e1(true, true);
                    qcaVar.a1(true);
                    break;
                }
                break;
        }
    }
}
