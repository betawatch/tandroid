// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gy4 implements m3b {
    public final TaskCompletionSource a;

    public gy4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // m3b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // m3b
    public final boolean b(fc0 fc0Var) {
        int i = fc0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(fc0Var.a);
        return true;
    }
}
