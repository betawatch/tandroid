// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic1 b;

    public /* synthetic */ gc1(ic1 ic1Var, byte b) {
        this.a = b;
        this.b = ic1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        ic1 ic1Var = this.b;
        switch (b) {
            case 0:
                fd4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                ic1Var.a(sb.toString());
                break;
            default:
                fd4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                ic1Var.a(sb2.toString());
                break;
        }
    }
}
