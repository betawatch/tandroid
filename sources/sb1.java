// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class sb1 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub1 b;

    public /* synthetic */ sb1(ub1 ub1Var, byte b) {
        this.a = b;
        this.b = ub1Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        ub1 ub1Var = this.b;
        switch (b) {
            case 0:
                zd4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                ub1Var.a(sb.toString());
                break;
            default:
                zd4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                ub1Var.a(sb2.toString());
                break;
        }
    }
}
