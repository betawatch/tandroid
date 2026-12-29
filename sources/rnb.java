// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rnb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ qe1 b;
    public final /* synthetic */ vc8 c;
    public final /* synthetic */ hj8 d;

    public rnb(hj8 hj8Var, String str, qe1 qe1Var, vc8 vc8Var) {
        this.d = hj8Var;
        this.a = str;
        this.b = qe1Var;
        this.c = vc8Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        hj8 hj8Var = this.d;
        try {
            cc7 c = unb.c(u1i.a(this.b), new hx5(this.a, false));
            Object obj = hj8Var.b;
            return new snb(c, null);
        } catch (vnb e) {
            Object obj2 = hj8Var.b;
            return new snb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        snb snbVar = (snb) obj;
        Object obj2 = this.d.b;
        cc7 cc7Var = snbVar.a;
        vc8 vc8Var = this.c;
        if (cc7Var != null) {
            m mVar = vc8Var.a;
            if (mVar.U0) {
                return;
            }
            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) cc7Var.c, (String) cc7Var.b);
            nm.h3(new kv7(vc8Var, (byte) 23));
            return;
        }
        vnb vnbVar = snbVar.b;
        if (vnbVar != null) {
            vc8Var.a(vnbVar);
        } else {
            vc8Var.a(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
