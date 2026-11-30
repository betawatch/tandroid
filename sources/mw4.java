// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mw4 implements g4b {
    public final rgc a;
    public final TaskCompletionSource b;

    public mw4(rgc rgcVar, TaskCompletionSource taskCompletionSource) {
        this.a = rgcVar;
        this.b = taskCompletionSource;
    }

    @Override // g4b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // g4b
    public final boolean b(ia0 ia0Var) {
        if (ia0Var.b == 4 && !this.a.a(ia0Var)) {
            String str = ia0Var.c;
            if (str != null) {
                this.b.setResult(new z90(ia0Var.e, ia0Var.f, str));
                return true;
            }
            p4d.j("Null token");
        }
        return false;
    }
}
