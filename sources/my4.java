// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class my4 implements e6b {
    public final TaskCompletionSource a;

    public my4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // e6b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // e6b
    public final boolean b(fb0 fb0Var) {
        int i = fb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(fb0Var.a);
        return true;
    }
}
