// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pc1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc1 b;

    public /* synthetic */ pc1(rc1 rc1Var, byte b) {
        this.a = b;
        this.b = rc1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        rc1 rc1Var = this.b;
        switch (b) {
            case 0:
                lf4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                rc1Var.a(sb.toString());
                break;
            default:
                lf4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                rc1Var.a(sb2.toString());
                break;
        }
    }
}
