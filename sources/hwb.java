// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hwb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ xf1 b;
    public final /* synthetic */ jc5 c;
    public final /* synthetic */ d79 d;

    public hwb(d79 d79Var, String str, xf1 xf1Var, jc5 jc5Var) {
        this.d = d79Var;
        this.a = str;
        this.b = xf1Var;
        this.c = jc5Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        d79 d79Var = this.d;
        try {
            sg8 c = kwb.c(z5h.a(this.b), new cy2(this.a, (byte) 2));
            Object obj = d79Var.b;
            return new iwb(c, null);
        } catch (lwb e) {
            Object obj2 = d79Var.b;
            return new iwb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        iwb iwbVar = (iwb) obj;
        Object obj2 = this.d.b;
        sg8 sg8Var = iwbVar.a;
        jc5 jc5Var = this.c;
        if (sg8Var != null) {
            p pVar = (p) jc5Var.b;
            if (pVar.U0) {
                return;
            }
            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) sg8Var.c, (String) sg8Var.b);
            an.h3(new e28(jc5Var, (byte) 19));
            return;
        }
        lwb lwbVar = iwbVar.b;
        if (lwbVar != null) {
            jc5Var.a1(lwbVar);
        } else {
            jc5Var.a1(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
