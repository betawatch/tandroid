// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((kv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((iv3) obj2).a(i, z);
                }
                break;
            case 1:
                e25 e25Var = (e25) obj;
                e25Var.h++;
                e25Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                ywc ywcVar = (ywc) obj;
                ppa ppaVar = ywcVar.w;
                if ((i == 1 || i == 3) && (waVar = ywcVar.a) != null) {
                    ywcVar.s = z;
                    waVar.removeCallbacks(ppaVar);
                    ppaVar.run();
                    break;
                }
                break;
        }
    }
}
