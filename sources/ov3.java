// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ov3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        ya yaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((qv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((ov3) obj2).a(i, z);
                }
                break;
            case 1:
                t25 t25Var = (t25) obj;
                t25Var.h++;
                t25Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                wyc wycVar = (wyc) obj;
                jra jraVar = wycVar.w;
                if ((i == 1 || i == 3) && (yaVar = wycVar.a) != null) {
                    wycVar.s = z;
                    yaVar.removeCallbacks(jraVar);
                    jraVar.run();
                    break;
                }
                break;
        }
    }
}
