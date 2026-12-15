// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yxb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ qf0(fn3 fn3Var, yxb yxbVar, Context context) {
        this.a = (byte) 1;
        this.b = yxbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new z8b(context, yxbVar).show();
                break;
            case 1:
                de[] deVarArr = new de[1];
                SpannableStringBuilder T2 = bm.T2(bm.K2(hi6.M0(2131754160, null), yxbVar, new gj0(deVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new ol(deVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
                String M0 = hi6.M0(2131754159, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = T2;
                alertDialog$Builder.j(hi6.M0(2131754161, null), null);
                deVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                i1d.O0(context, yxbVar);
                break;
        }
    }

    public /* synthetic */ qf0(Context context, yxb yxbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = yxbVar;
    }
}
