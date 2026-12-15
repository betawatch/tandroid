// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class bub {
    public final yb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public bub(yb4[] yb4VarArr, boolean z, int i) {
        this.a = yb4VarArr;
        boolean z2 = false;
        if (yb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static aub b() {
        aub aubVar = new aub();
        aubVar.b = true;
        aubVar.d = (char) 0;
        return aubVar;
    }

    public abstract void c(z55 z55Var, TaskCompletionSource taskCompletionSource);
}
