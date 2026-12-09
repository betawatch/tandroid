// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iwb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ pf0(tm3 tm3Var, iwb iwbVar, Context context) {
        this.a = (byte) 1;
        this.b = iwbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iwb iwbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new o7b(context, iwbVar).show();
                break;
            case 1:
                de[] deVarArr = new de[1];
                SpannableStringBuilder T2 = bm.T2(bm.K2(kh6.M0(2131754160, null), iwbVar, new fj0(deVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new ol(deVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                String M0 = kh6.M0(2131754159, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = T2;
                alertDialog$Builder.j(kh6.M0(2131754161, null), null);
                deVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                ozc.N0(context, iwbVar);
                break;
        }
    }

    public /* synthetic */ pf0(Context context, iwb iwbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = iwbVar;
    }
}
