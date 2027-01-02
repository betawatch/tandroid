// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz4 b;

    public /* synthetic */ dz4(mz4 mz4Var, byte b) {
        this.a = b;
        this.b = mz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mz4 mz4Var = this.b;
        switch (b) {
            case 0:
                String str = mz4Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    t5e t5eVar = new t5e();
                    t5eVar.q = str;
                    t5eVar.limit = 50;
                    mz4Var.k2 = ConnectionsManager.getInstance(mz4Var.a).sendRequest(t5eVar, new fx3(mz4Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                e eVar = mz4Var.q1;
                if (eVar != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), th0Var);
                    break;
                }
                break;
            case 2:
                mz4Var.dismiss();
                break;
            default:
                mz4Var.h2.O(false);
                break;
        }
    }
}
