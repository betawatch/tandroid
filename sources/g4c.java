// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class g4c {
    public final pg4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public g4c(pg4[] pg4VarArr, boolean z, int i) {
        this.a = pg4VarArr;
        boolean z2 = false;
        if (pg4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static f4c b() {
        f4c f4cVar = new f4c();
        f4cVar.b = true;
        f4cVar.d = (char) 0;
        return f4cVar;
    }

    public abstract void c(yb5 yb5Var, TaskCompletionSource taskCompletionSource);
}
