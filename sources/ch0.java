// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h8c b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ch0(yq3 yq3Var, h8c h8cVar, Context context) {
        this.a = (byte) 1;
        this.b = h8cVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h8c h8cVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new tib(context, h8cVar).show();
                break;
            case 1:
                ef[] efVarArr = new ef[1];
                SpannableStringBuilder U2 = cn.U2(cn.L2(xo6.M0(2131754128, null), h8cVar, new sk0(efVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(U2);
                while (matcher.find()) {
                    U2.setSpan(new pm(efVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                String M0 = xo6.M0(2131754127, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = U2;
                alertDialog$Builder.j(xo6.M0(2131754129, null), null);
                efVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                ied.V0(context, h8cVar);
                break;
        }
    }

    public /* synthetic */ ch0(Context context, h8c h8cVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = h8cVar;
    }
}
