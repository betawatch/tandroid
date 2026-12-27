// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yp3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ gn3(yp3 yp3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = yp3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.g4(this.d, this.c, this.e, this.f);
                break;
            default:
                this.b.S4(this.c, this.d, false, this.e, this.f);
                break;
        }
    }

    public /* synthetic */ gn3(yp3 yp3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = yp3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
