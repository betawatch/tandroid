// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
