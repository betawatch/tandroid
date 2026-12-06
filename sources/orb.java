// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class orb {
    public final eb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public orb(eb4[] eb4VarArr, boolean z, int i) {
        this.a = eb4VarArr;
        boolean z2 = false;
        if (eb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static nrb b() {
        nrb nrbVar = new nrb();
        nrbVar.b = true;
        nrbVar.d = (char) 0;
        return nrbVar;
    }

    public abstract void c(c45 c45Var, TaskCompletionSource taskCompletionSource);
}
