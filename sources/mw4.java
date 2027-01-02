// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mw4 implements nya {
    public final TaskCompletionSource a;

    public mw4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // nya
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // nya
    public final boolean b(ec0 ec0Var) {
        int i = ec0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(ec0Var.a);
        return true;
    }
}
