// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t8f {
    public static xmf j;
    public static final npf k;
    public final String a;
    public final String b;
    public final k8f c;
    public final xla d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new npf(objArr);
    }

    public t8f(Context context, xla xlaVar, k8f k8fVar) {
        this.a = context.getPackageName();
        this.b = rn2.a(context);
        this.d = xlaVar;
        this.c = k8fVar;
        w9f.O3();
        this.g = "vision-common";
        wj6.v();
        this.e = wj6.G(new bi7(this, (byte) 6));
        wj6.v();
        xlaVar.getClass();
        this.f = wj6.G(new w4f(xlaVar, (byte) 1));
        npf npfVar = k;
        this.h = npfVar.containsKey("vision-common") ? ft3.d(context, (String) npfVar.get("vision-common"), false) : -1;
    }
}
