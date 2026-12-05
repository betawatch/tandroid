// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hrb {
    public final ab4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public hrb(ab4[] ab4VarArr, boolean z, int i) {
        this.a = ab4VarArr;
        boolean z2 = false;
        if (ab4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static grb b() {
        grb grbVar = new grb();
        grbVar.b = true;
        grbVar.d = (char) 0;
        return grbVar;
    }

    public abstract void c(w35 w35Var, TaskCompletionSource taskCompletionSource);
}
