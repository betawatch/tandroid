// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci3 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ u87 e;

    public /* synthetic */ s87(u87 u87Var, ci3 ci3Var, z77 z77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = u87Var;
        this.b = ci3Var;
        this.c = z77Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        z77 z77Var = this.c;
        u87 u87Var = this.e;
        ci3 ci3Var = this.b;
        switch (b) {
            case 0:
                ci3Var.N0(u87Var, z77Var, arrayList);
                break;
            default:
                ci3Var.N0(u87Var, z77Var, arrayList);
                break;
        }
    }
}
