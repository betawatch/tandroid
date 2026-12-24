// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class lwb {
    public final vb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public lwb(vb4[] vb4VarArr, boolean z, int i) {
        this.a = vb4VarArr;
        boolean z2 = false;
        if (vb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static kwb b() {
        kwb kwbVar = new kwb();
        kwbVar.b = true;
        kwbVar.d = (char) 0;
        return kwbVar;
    }

    public abstract void c(k65 k65Var, TaskCompletionSource taskCompletionSource);
}
