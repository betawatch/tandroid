// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ge1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie1 b;

    public /* synthetic */ ge1(ie1 ie1Var, byte b) {
        this.a = b;
        this.b = ie1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        ie1 ie1Var = this.b;
        switch (b) {
            case 0:
                rk4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                ie1Var.a(sb.toString());
                break;
            default:
                rk4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                ie1Var.a(sb2.toString());
                break;
        }
    }
}
