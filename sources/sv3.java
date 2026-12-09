// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((uv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((sv3) obj2).a(i, z);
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
                ozc ozcVar = (ozc) obj;
                fsa fsaVar = ozcVar.w;
                if ((i == 1 || i == 3) && (zaVar = ozcVar.a) != null) {
                    ozcVar.s = z;
                    zaVar.removeCallbacks(fsaVar);
                    fsaVar.run();
                    break;
                }
                break;
        }
    }
}
