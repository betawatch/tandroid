// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ hf0(tl3 tl3Var, wqb wqbVar, Context context) {
        this.a = (byte) 1;
        this.b = wqbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wqb wqbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new y1b(context, wqbVar).show();
                break;
            case 1:
                ie[] ieVarArr = new ie[1];
                SpannableStringBuilder Q2 = hm.Q2(hm.H2(nd6.M0(2131754136, null), wqbVar, new xi0(ieVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(Q2);
                while (matcher.find()) {
                    Q2.setSpan(new ul(ieVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                String M0 = nd6.M0(2131754135, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = Q2;
                alertDialog$Builder.j(nd6.M0(2131754137, null), null);
                ieVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                ytc.K0(context, wqbVar);
                break;
        }
    }

    public /* synthetic */ hf0(Context context, wqb wqbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = wqbVar;
    }
}
