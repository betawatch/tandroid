// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yk3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ fi3(yk3 yk3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = yk3Var;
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

    public /* synthetic */ fi3(yk3 yk3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = yk3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
