// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kbh {
    public static oph j;
    public static final esh k;
    public final String a;
    public final String b;
    public final bbh c;
    public final y0b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new esh(objArr);
    }

    public kbh(Context context, y0b y0bVar, bbh bbhVar) {
        this.a = context.getPackageName();
        this.b = rr2.a(context);
        this.d = y0bVar;
        this.c = bbhVar;
        nch.H1();
        this.g = "vision-common";
        vv6.G();
        this.e = vv6.K(new wt7(this, (byte) 6));
        vv6.G();
        y0bVar.getClass();
        this.f = vv6.K(new m7h(y0bVar, (byte) 1));
        esh eshVar = k;
        this.h = eshVar.containsKey("vision-common") ? kz3.d(context, (String) eshVar.get("vision-common"), false) : -1;
    }
}
