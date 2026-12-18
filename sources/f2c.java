// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class f2c {
    public final lf4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public f2c(lf4[] lf4VarArr, boolean z, int i) {
        this.a = lf4VarArr;
        boolean z2 = false;
        if (lf4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static e2c b() {
        e2c e2cVar = new e2c();
        e2cVar.b = true;
        e2cVar.d = (char) 0;
        return e2cVar;
    }

    public abstract void c(oa5 oa5Var, TaskCompletionSource taskCompletionSource);
}
