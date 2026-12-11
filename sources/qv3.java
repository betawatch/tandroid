// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        ya yaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((sv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((qv3) obj2).a(i, z);
                }
                break;
            case 1:
                y35 y35Var = (y35) obj;
                y35Var.h++;
                y35Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                hzc hzcVar = (hzc) obj;
                osa osaVar = hzcVar.w;
                if ((i == 1 || i == 3) && (yaVar = hzcVar.a) != null) {
                    hzcVar.s = z;
                    yaVar.removeCallbacks(osaVar);
                    osaVar.run();
                    break;
                }
                break;
        }
    }
}
