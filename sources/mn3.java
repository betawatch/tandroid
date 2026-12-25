// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ eq3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ mn3(eq3 eq3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = eq3Var;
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

    public /* synthetic */ mn3(eq3 eq3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = eq3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
