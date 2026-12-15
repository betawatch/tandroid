// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lgf {
    public static quf j;
    public static final gxf k;
    public final String a;
    public final String b;
    public final cgf c;
    public final ssa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new gxf(objArr);
    }

    public lgf(Context context, ssa ssaVar, cgf cgfVar) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ssaVar;
        this.c = cgfVar;
        ohf.M3();
        this.g = "vision-common";
        ui9.O();
        this.e = ui9.T(new fn7(this, (byte) 6));
        ui9.O();
        ssaVar.getClass();
        this.f = ui9.T(new ocf(ssaVar, (byte) 1));
        gxf gxfVar = k;
        this.h = gxfVar.containsKey("vision-common") ? tv3.d(context, (String) gxfVar.get("vision-common"), false) : -1;
    }
}
