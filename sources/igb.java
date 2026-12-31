// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class igb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ be1 b;
    public final /* synthetic */ f88 c;
    public final /* synthetic */ je8 d;

    public igb(je8 je8Var, String str, be1 be1Var, f88 f88Var) {
        this.d = je8Var;
        this.a = str;
        this.b = be1Var;
        this.c = f88Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        je8 je8Var = this.d;
        try {
            c27 c = lgb.c(vai.a(this.b), new je8(this.a, (byte) 10));
            Object obj = je8Var.b;
            return new jgb(c, null);
        } catch (mgb e) {
            Object obj2 = je8Var.b;
            return new jgb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        jgb jgbVar = (jgb) obj;
        Object obj2 = this.d.b;
        c27 c27Var = jgbVar.a;
        f88 f88Var = this.c;
        if (c27Var != null) {
            m mVar = f88Var.a;
            if (mVar.U0) {
                return;
            }
            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) c27Var.c, (String) c27Var.b);
            pm.h3(new sr7(f88Var, (byte) 20));
            return;
        }
        mgb mgbVar = jgbVar.b;
        if (mgbVar != null) {
            f88Var.a(mgbVar);
        } else {
            f88Var.a(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
