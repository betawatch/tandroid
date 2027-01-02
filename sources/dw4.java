// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dw4 implements nya {
    public final bkf a;
    public final TaskCompletionSource b;

    public dw4(bkf bkfVar, TaskCompletionSource taskCompletionSource) {
        this.a = bkfVar;
        this.b = taskCompletionSource;
    }

    @Override // nya
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // nya
    public final boolean b(ec0 ec0Var) {
        if (ec0Var.b == 4 && !this.a.a(ec0Var)) {
            String str = ec0Var.c;
            if (str != null) {
                this.b.setResult(new vb0(ec0Var.e, ec0Var.f, str));
                return true;
            }
            tag.j("Null token");
        }
        return false;
    }
}
