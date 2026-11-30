// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ jh3(dk3 dk3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = dk3Var;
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

    public /* synthetic */ jh3(dk3 dk3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = dk3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
