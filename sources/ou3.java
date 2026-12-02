// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ou3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        va vaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((qu3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((ou3) obj2).a(i, z);
                }
                break;
            case 1:
                j15 j15Var = (j15) obj;
                j15Var.h++;
                j15Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                dwc dwcVar = (dwc) obj;
                apa apaVar = dwcVar.w;
                if ((i == 1 || i == 3) && (vaVar = dwcVar.a) != null) {
                    dwcVar.s = z;
                    vaVar.removeCallbacks(apaVar);
                    apaVar.run();
                    break;
                }
                break;
        }
    }
}
