// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ an3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ kk3(an3 an3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = an3Var;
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

    public /* synthetic */ kk3(an3 an3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = an3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
