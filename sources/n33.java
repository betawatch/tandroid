// default package

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class n33 implements o33, OnCompleteListener {
    public final /* synthetic */ xb1 a;

    public /* synthetic */ n33(xb1 xb1Var) {
        this.a = xb1Var;
    }

    @Override // o33
    public final void a(Object obj) {
        b23 b23Var = (b23) obj;
        b23Var.getClass();
        xb1 xb1Var = this.a;
        if (xb1Var.r() instanceof xo7) {
            xb1Var.resumeWith(new ah9(b23Var));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Exception exception = task.getException();
        xb1 xb1Var = this.a;
        if (exception != null) {
            xb1Var.resumeWith(new ah9(exception));
        } else if (task.isCanceled()) {
            xb1Var.m(null);
        } else {
            xb1Var.resumeWith(task.getResult());
        }
    }

    @Override // o33
    public final void onResult(Object obj) {
        j23 j23Var = (j23) obj;
        j23Var.getClass();
        xb1 xb1Var = this.a;
        if (xb1Var.r() instanceof xo7) {
            xb1Var.resumeWith(j23Var);
        }
    }
}
