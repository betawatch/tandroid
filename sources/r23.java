// default package

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r23 implements s23, OnCompleteListener {
    public final /* synthetic */ xa1 a;

    public /* synthetic */ r23(xa1 xa1Var) {
        this.a = xa1Var;
    }

    @Override // s23
    public final void a(Object obj) {
        g13 g13Var = (g13) obj;
        g13Var.getClass();
        xa1 xa1Var = this.a;
        if (xa1Var.r() instanceof up7) {
            xa1Var.resumeWith(new xh9(g13Var));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Exception exception = task.getException();
        xa1 xa1Var = this.a;
        if (exception != null) {
            xa1Var.resumeWith(new xh9(exception));
        } else if (task.isCanceled()) {
            xa1Var.m(null);
        } else {
            xa1Var.resumeWith(task.getResult());
        }
    }

    @Override // s23
    public final void onResult(Object obj) {
        n13 n13Var = (n13) obj;
        n13Var.getClass();
        xa1 xa1Var = this.a;
        if (xa1Var.r() instanceof up7) {
            xa1Var.resumeWith(n13Var);
        }
    }
}
