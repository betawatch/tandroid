// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ trb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ he0(yk3 yk3Var, trb trbVar, Context context) {
        this.a = (byte) 1;
        this.b = trbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        trb trbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new y2b(context, trbVar).show();
                break;
            case 1:
                id[] idVarArr = new id[1];
                SpannableStringBuilder R2 = hl.R2(hl.I2(xd6.M0(2131754160, null), trbVar, new xh0(idVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new uk(idVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                String M0 = xd6.M0(2131754159, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = R2;
                alertDialog$Builder.j(xd6.M0(2131754161, null), null);
                idVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                zuc.M0(context, trbVar);
                break;
        }
    }

    public /* synthetic */ he0(Context context, trb trbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = trbVar;
    }
}
