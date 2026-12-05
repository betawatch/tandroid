// default package

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e43 implements f43, OnCompleteListener {
    public final /* synthetic */ wb1 a;

    public /* synthetic */ e43(wb1 wb1Var) {
        this.a = wb1Var;
    }

    @Override // f43
    public final void a(Object obj) {
        s23 s23Var = (s23) obj;
        s23Var.getClass();
        wb1 wb1Var = this.a;
        if (wb1Var.r() instanceof at7) {
            wb1Var.resumeWith(new xk9(s23Var));
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Exception exception = task.getException();
        wb1 wb1Var = this.a;
        if (exception != null) {
            wb1Var.resumeWith(new xk9(exception));
        } else if (task.isCanceled()) {
            wb1Var.m(null);
        } else {
            wb1Var.resumeWith(task.getResult());
        }
    }

    @Override // f43
    public final void onResult(Object obj) {
        a33 a33Var = (a33) obj;
        a33Var.getClass();
        wb1 wb1Var = this.a;
        if (wb1Var.r() instanceof at7) {
            wb1Var.resumeWith(a33Var);
        }
    }
}
