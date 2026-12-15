// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class eub {
    public final yb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public eub(yb4[] yb4VarArr, boolean z, int i) {
        this.a = yb4VarArr;
        boolean z2 = false;
        if (yb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static dub b() {
        dub dubVar = new dub();
        dubVar.b = true;
        dubVar.d = (char) 0;
        return dubVar;
    }

    public abstract void c(b65 b65Var, TaskCompletionSource taskCompletionSource);
}
