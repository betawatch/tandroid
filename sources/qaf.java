// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qaf {
    public static puf j;
    public static final bjd k;
    public final String a;
    public final String b;
    public final w9f c;
    public final hqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new bjd(objArr);
    }

    public qaf(Context context, hqa hqaVar, w9f w9fVar, String str) {
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = hqaVar;
        this.c = w9fVar;
        fcf.n();
        this.g = str;
        ng9.H0();
        this.e = ng9.N0(new jl7(this, (byte) 5));
        ng9.H0();
        hqaVar.getClass();
        this.f = ng9.N0(new faf(hqaVar, (byte) 0));
        bjd bjdVar = k;
        this.h = bjdVar.containsKey(str) ? zu3.d(context, (String) bjdVar.get(str), false) : -1;
    }
}
