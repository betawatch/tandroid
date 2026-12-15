// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sc1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc1 b;

    public /* synthetic */ sc1(uc1 uc1Var, byte b) {
        this.a = b;
        this.b = uc1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                bg4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                uc1Var.a(sb.toString());
                break;
            default:
                bg4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                uc1Var.a(sb2.toString());
                break;
        }
    }
}
