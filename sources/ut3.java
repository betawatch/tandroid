// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ut3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ut3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((wt3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((ut3) obj2).a(i, z);
                }
                break;
            case 1:
                n05 n05Var = (n05) obj;
                n05Var.h++;
                n05Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                zuc zucVar = (zuc) obj;
                mqa mqaVar = zucVar.w;
                if ((i == 1 || i == 3) && (waVar = zucVar.a) != null) {
                    zucVar.s = z;
                    waVar.removeCallbacks(mqaVar);
                    mqaVar.run();
                    break;
                }
                break;
        }
    }
}
