// default package

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ngb extends AsyncTask {
    public final /* synthetic */ String a;
    public final /* synthetic */ ae1 b;
    public final /* synthetic */ a54 c;
    public final /* synthetic */ et8 d;

    public ngb(et8 et8Var, String str, ae1 ae1Var, a54 a54Var) {
        this.d = et8Var;
        this.a = str;
        this.b = ae1Var;
        this.c = a54Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        et8 et8Var = this.d;
        try {
            gq9 c = qgb.c(u2f.a(this.b), new ae3(this.a));
            Object obj = et8Var.b;
            return new ogb(c, null);
        } catch (rgb e) {
            Object obj2 = et8Var.b;
            return new ogb(null, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        ogb ogbVar = (ogb) obj;
        Object obj2 = this.d.b;
        gq9 gq9Var = ogbVar.a;
        a54 a54Var = this.c;
        if (gq9Var != null) {
            p pVar = (p) a54Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) gq9Var.c, (String) gq9Var.b);
            hm.c3(new z48(a54Var, (byte) 0));
            return;
        }
        rgb rgbVar = ogbVar.b;
        if (rgbVar != null) {
            a54Var.P(rgbVar);
        } else {
            a54Var.P(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
