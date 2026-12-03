// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jjb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ ae1 b;
    public final /* synthetic */ ap3 c;
    public final /* synthetic */ yc9 d;

    public jjb(yc9 yc9Var, String str, ae1 ae1Var, ap3 ap3Var) {
        this.d = yc9Var;
        this.a = str;
        this.b = ae1Var;
        this.c = ap3Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        yc9 yc9Var = this.d;
        try {
            ys9 c = mjb.c(d6f.a(this.b), new lz7(this.a));
            Object obj = yc9Var.b;
            return new kjb(c, null);
        } catch (njb e) {
            Object obj2 = yc9Var.b;
            return new kjb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        kjb kjbVar = (kjb) obj;
        Object obj2 = this.d.b;
        ys9 ys9Var = kjbVar.a;
        ap3 ap3Var = this.c;
        if (ys9Var != null) {
            p pVar = (p) ap3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) ys9Var.c, (String) ys9Var.b);
            pl.e3(new v58(ap3Var, (byte) 2));
            return;
        }
        njb njbVar = kjbVar.b;
        if (njbVar != null) {
            ap3Var.L(njbVar);
        } else {
            ap3Var.L(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
