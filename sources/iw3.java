// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((kw3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((iw3) obj2).a(i, z);
                }
                break;
            case 1:
                x45 x45Var = (x45) obj;
                x45Var.h++;
                x45Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                s4d s4dVar = (s4d) obj;
                uva uvaVar = s4dVar.w;
                if ((i == 1 || i == 3) && (zaVar = s4dVar.a) != null) {
                    s4dVar.s = z;
                    zaVar.removeCallbacks(uvaVar);
                    uvaVar.run();
                    break;
                }
                break;
        }
    }
}
