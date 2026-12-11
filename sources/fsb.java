// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class fsb {
    public final hb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public fsb(hb4[] hb4VarArr, boolean z, int i) {
        this.a = hb4VarArr;
        boolean z2 = false;
        if (hb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static esb b() {
        esb esbVar = new esb();
        esbVar.b = true;
        esbVar.d = (char) 0;
        return esbVar;
    }

    public abstract void c(h55 h55Var, TaskCompletionSource taskCompletionSource);
}
