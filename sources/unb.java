// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class unb {
    public final l94[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public unb(l94[] l94VarArr, boolean z, int i) {
        this.a = l94VarArr;
        boolean z2 = false;
        if (l94VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static tnb b() {
        tnb tnbVar = new tnb();
        tnbVar.b = true;
        tnbVar.d = (char) 0;
        return tnbVar;
    }

    public abstract void c(v15 v15Var, TaskCompletionSource taskCompletionSource);
}
