// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class jsb {
    public final ib4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public jsb(ib4[] ib4VarArr, boolean z, int i) {
        this.a = ib4VarArr;
        boolean z2 = false;
        if (ib4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static isb b() {
        isb isbVar = new isb();
        isbVar.b = true;
        isbVar.d = (char) 0;
        return isbVar;
    }

    public abstract void c(h55 h55Var, TaskCompletionSource taskCompletionSource);
}
