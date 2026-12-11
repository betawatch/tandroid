// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ pf0(sm3 sm3Var, ewb ewbVar, Context context) {
        this.a = (byte) 1;
        this.b = ewbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ewb ewbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new j7b(context, ewbVar).show();
                break;
            case 1:
                ce[] ceVarArr = new ce[1];
                SpannableStringBuilder T2 = am.T2(am.K2(jh6.M0(2131754160, null), ewbVar, new gj0(ceVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new nl(ceVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                String M0 = jh6.M0(2131754159, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = T2;
                alertDialog$Builder.j(jh6.M0(2131754161, null), null);
                ceVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                hzc.O0(context, ewbVar);
                break;
        }
    }

    public /* synthetic */ pf0(Context context, ewb ewbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = ewbVar;
    }
}
