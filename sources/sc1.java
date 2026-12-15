// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                cg4.e("CaptchaController: getTasksClient failure", exc);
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
                cg4.e("CaptchaController: executeTask failure", exc);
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
