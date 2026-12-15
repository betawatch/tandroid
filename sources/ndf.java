// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ndf {
    public static mxf j;
    public static final zld k;
    public final String a;
    public final String b;
    public final tcf c;
    public final ysa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new zld(objArr);
    }

    public ndf(Context context, ysa ysaVar, tcf tcfVar, String str) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ysaVar;
        this.c = tcfVar;
        cff.l();
        this.g = str;
        aj9.O();
        this.e = aj9.T(new ln7(this, (byte) 5));
        aj9.O();
        ysaVar.getClass();
        this.f = aj9.T(new cdf(ysaVar, (byte) 0));
        zld zldVar = k;
        this.h = zldVar.containsKey(str) ? wv3.d(context, (String) zldVar.get(str), false) : -1;
    }
}
