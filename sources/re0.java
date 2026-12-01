// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysb b;
    public final /* synthetic */ Context c;

    public /* synthetic */ re0(ql3 ql3Var, ysb ysbVar, Context context) {
        this.a = (byte) 1;
        this.b = ysbVar;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ysb ysbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new c4b(context, ysbVar).show();
                break;
            case 1:
                hd[] hdVarArr = new hd[1];
                SpannableStringBuilder R2 = gl.R2(gl.I2(ve6.M0(2131754160, null), ysbVar, new hi0(hdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new tk(hdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                String M0 = ve6.M0(2131754159, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = R2;
                alertDialog$Builder.j(ve6.M0(2131754161, null), null);
                hdVarArr[0] = alertDialog$Builder.o();
                break;
            default:
                cwc.M0(context, ysbVar);
                break;
        }
    }

    public /* synthetic */ re0(Context context, ysb ysbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = ysbVar;
    }
}
