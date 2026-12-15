// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jdf {
    public static ixf j;
    public static final vld k;
    public final String a;
    public final String b;
    public final pcf c;
    public final vsa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new vld(objArr);
    }

    public jdf(Context context, vsa vsaVar, pcf pcfVar, String str) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = vsaVar;
        this.c = pcfVar;
        yef.l();
        this.g = str;
        xi9.O();
        this.e = xi9.T(new in7(this, (byte) 5));
        xi9.O();
        vsaVar.getClass();
        this.f = xi9.T(new ycf(vsaVar, (byte) 0));
        vld vldVar = k;
        this.h = vldVar.containsKey(str) ? vv3.d(context, (String) vldVar.get(str), false) : -1;
    }
}
