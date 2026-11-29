// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bl3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ ii3(bl3 bl3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = bl3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Y3(this.d, this.c, this.e, this.f);
                break;
            default:
                this.b.K4(this.c, this.d, false, this.e, this.f);
                break;
        }
    }

    public /* synthetic */ ii3(bl3 bl3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = bl3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
