// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class apb {
    public final ha4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public apb(ha4[] ha4VarArr, boolean z, int i) {
        this.a = ha4VarArr;
        boolean z2 = false;
        if (ha4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static zob b() {
        zob zobVar = new zob();
        zobVar.b = true;
        zobVar.d = (char) 0;
        return zobVar;
    }

    public abstract void c(t25 t25Var, TaskCompletionSource taskCompletionSource);
}
