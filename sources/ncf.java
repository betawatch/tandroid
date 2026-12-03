// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ncf {
    public static rqf j;
    public static final htf k;
    public final String a;
    public final String b;
    public final ecf c;
    public final zoa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new htf(objArr);
    }

    public ncf(Context context, zoa zoaVar, ecf ecfVar) {
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = zoaVar;
        this.c = ecfVar;
        qdf.O3();
        this.g = "vision-common";
        hf9.I0();
        this.e = hf9.O0(new xk7(this, (byte) 6));
        hf9.I0();
        zoaVar.getClass();
        this.f = hf9.O0(new q8f(zoaVar, (byte) 1));
        htf htfVar = k;
        this.h = htfVar.containsKey("vision-common") ? xu3.d(context, (String) htfVar.get("vision-common"), false) : -1;
    }
}
