// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gk3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ mh3(gk3 gk3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = gk3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.X3(this.d, this.c, this.e, this.f);
                break;
            default:
                this.b.J4(this.c, this.d, false, this.e, this.f);
                break;
        }
    }

    public /* synthetic */ mh3(gk3 gk3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = gk3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
