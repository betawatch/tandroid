// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class grf {
    public static k5g j;
    public static final a8g k;
    public final String a;
    public final String b;
    public final xqf c;
    public final r0b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new a8g(objArr);
    }

    public grf(Context context, r0b r0bVar, xqf xqfVar) {
        this.a = context.getPackageName();
        this.b = xq2.a(context);
        this.d = r0bVar;
        this.c = xqfVar;
        jsf.g2();
        this.g = "vision-common";
        uu6.c0();
        this.e = uu6.h0(new ct7(this, (byte) 6));
        uu6.c0();
        r0bVar.getClass();
        this.f = uu6.h0(new inf(r0bVar, (byte) 1));
        a8g a8gVar = k;
        this.h = a8gVar.containsKey("vision-common") ? jy3.d(context, (String) a8gVar.get("vision-common"), false) : -1;
    }
}
