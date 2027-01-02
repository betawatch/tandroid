// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ bf d;

    public /* synthetic */ gx9(jx9 jx9Var, Activity activity, bf bfVar, byte b) {
        this.a = b;
        this.b = jx9Var;
        this.c = activity;
        this.d = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.d;
        Activity activity = this.c;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                jx9Var.n = false;
                if (!activity.isFinishing()) {
                    try {
                        bfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    jx9Var.n = false;
                    try {
                        bfVar.dismiss();
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = md6.M0(R.string.AppName, null);
                    bf bfVar2 = alertDialog$Builder.a;
                    bfVar2.V = M0;
                    bfVar2.X = md6.M0(2131751673, null);
                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
