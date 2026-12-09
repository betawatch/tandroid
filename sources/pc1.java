// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                mf4.e("CaptchaController: getTasksClient failure", exc);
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
                mf4.e("CaptchaController: executeTask failure", exc);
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
