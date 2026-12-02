// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ef0(jm3 jm3Var, stb stbVar, Context context) {
        this.a = (byte) 1;
        this.b = stbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        stb stbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new w4b(context, stbVar).show();
                break;
            case 1:
                pd[] pdVarArr = new pd[1];
                SpannableStringBuilder R2 = ol.R2(ol.I2(pf6.M0(2131754160, null), stbVar, new ui0(pdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new bl(pdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M0 = pf6.M0(2131754159, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = R2;
                alertDialog$Builder.j(pf6.M0(2131754161, null), null);
                pdVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                ywc.N0(context, stbVar);
                break;
        }
    }

    public /* synthetic */ ef0(Context context, stb stbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = stbVar;
    }
}
