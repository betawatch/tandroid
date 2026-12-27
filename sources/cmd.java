// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cmd {
    public final hg4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public cmd(hg4[] hg4VarArr, boolean z, int i) {
        this.a = hg4VarArr;
        boolean z2 = false;
        if (hg4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static bmd b() {
        bmd bmdVar = new bmd();
        bmdVar.b = true;
        bmdVar.d = (char) 0;
        return bmdVar;
    }

    public abstract void c(rb5 rb5Var, TaskCompletionSource taskCompletionSource);
}
