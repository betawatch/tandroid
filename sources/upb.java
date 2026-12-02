// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class upb {
    public final bb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public upb(bb4[] bb4VarArr, boolean z, int i) {
        this.a = bb4VarArr;
        boolean z2 = false;
        if (bb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static tpb b() {
        tpb tpbVar = new tpb();
        tpbVar.b = true;
        tpbVar.d = (char) 0;
        return tpbVar;
    }

    public abstract void c(n35 n35Var, TaskCompletionSource taskCompletionSource);
}
