// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc4 b;
    public final /* synthetic */ kc4 c;

    public /* synthetic */ ac4(jc4 jc4Var, kc4 kc4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
        this.c = kc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jc4 jc4Var = this.b;
                kc4 kc4Var = this.c;
                ArrayList arrayList = jc4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    jc4Var.m = arrayList;
                }
                if (kc4Var != null && !arrayList.contains(kc4Var)) {
                    jc4Var.m.add(kc4Var);
                }
                if (!jc4Var.m.isEmpty()) {
                    Utilities.d.a(jc4Var.f1);
                }
                if (kc4Var != null && jc4Var.Y != 1 && jc4Var.Y != 0) {
                    kc4Var.a();
                    break;
                }
                break;
            default:
                jc4 jc4Var2 = this.b;
                kc4 kc4Var2 = this.c;
                if (jc4Var2.m != null) {
                    ed4.d("FileLoadOperation " + jc4Var2.r + " removing stream listener " + kc4Var2);
                    jc4Var2.m.remove(kc4Var2);
                    break;
                }
                break;
        }
    }
}
