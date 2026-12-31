// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ jl3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ ti3(jl3 jl3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = jl3Var;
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

    public /* synthetic */ ti3(jl3 jl3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = jl3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
