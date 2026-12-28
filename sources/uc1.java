// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class uc1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc1 b;

    public /* synthetic */ uc1(wc1 wc1Var, byte b) {
        this.a = b;
        this.b = wc1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        wc1 wc1Var = this.b;
        switch (b) {
            case 0:
                tg4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                wc1Var.a(sb.toString());
                break;
            default:
                tg4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                wc1Var.a(sb2.toString());
                break;
        }
    }
}
