// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((iv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((gv3) obj2).a(i, z);
                }
                break;
            case 1:
                j35 j35Var = (j35) obj;
                j35Var.h++;
                j35Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                wzf wzfVar = (wzf) obj;
                o6a o6aVar = wzfVar.w;
                if ((i == 1 || i == 3) && (zaVar = wzfVar.a) != null) {
                    wzfVar.s = z;
                    zaVar.removeCallbacks(o6aVar);
                    o6aVar.run();
                    break;
                }
                break;
        }
    }
}
