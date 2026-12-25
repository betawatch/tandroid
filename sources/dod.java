// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dod implements kv2, oz3 {
    public /* synthetic */ dod(Context context) {
    }

    @Override // oz3
    public final lf0 a(Context context, String str, nz3 nz3Var) {
        lf0 lf0Var = new lf0();
        int a = nz3Var.a(context, str, true);
        lf0Var.b = a;
        if (a != 0) {
            lf0Var.c = 1;
            return lf0Var;
        }
        int b = nz3Var.b(context, str);
        lf0Var.a = b;
        if (b != 0) {
            lf0Var.c = -1;
        }
        return lf0Var;
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        return new qc4(pq2Var.c(tt7.class));
    }
}
