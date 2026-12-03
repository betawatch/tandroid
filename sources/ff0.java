// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ff0(km3 km3Var, stb stbVar, Context context) {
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
                qd[] qdVarArr = new qd[1];
                SpannableStringBuilder S2 = pl.S2(pl.J2(qf6.M0(2131754160, null), stbVar, new vi0(qdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(S2);
                while (matcher.find()) {
                    S2.setSpan(new cl(qdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M0 = qf6.M0(2131754159, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = S2;
                alertDialog$Builder.j(qf6.M0(2131754161, null), null);
                qdVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                ywc.N0(context, stbVar);
                break;
        }
    }

    public /* synthetic */ ff0(Context context, stb stbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = stbVar;
    }
}
