// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kqb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ he0(wk3 wk3Var, kqb kqbVar, Context context) {
        this.a = (byte) 1;
        this.b = kqbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kqb kqbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new s1b(context, kqbVar).show();
                break;
            case 1:
                hd[] hdVarArr = new hd[1];
                SpannableStringBuilder R2 = gl.R2(gl.I2(sc6.M0(2131754160, null), kqbVar, new xh0(hdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new tk(hdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                String M0 = sc6.M0(2131754159, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = R2;
                alertDialog$Builder.j(sc6.M0(2131754161, null), null);
                hdVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                otc.J0(context, kqbVar);
                break;
        }
    }

    public /* synthetic */ he0(Context context, kqb kqbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = kqbVar;
    }
}
