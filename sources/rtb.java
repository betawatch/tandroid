// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rtb {
    public final vb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public rtb(vb4[] vb4VarArr, boolean z, int i) {
        this.a = vb4VarArr;
        boolean z2 = false;
        if (vb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static qtb b() {
        qtb qtbVar = new qtb();
        qtbVar.b = true;
        qtbVar.d = (char) 0;
        return qtbVar;
    }

    public abstract void c(w55 w55Var, TaskCompletionSource taskCompletionSource);
}
