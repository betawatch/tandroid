// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ikf {
    public static myf j;
    public static final c1g k;
    public final String a;
    public final String b;
    public final zjf c;
    public final pua d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new c1g(objArr);
    }

    public ikf(Context context, pua puaVar, zjf zjfVar) {
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = zjfVar;
        llf.M3();
        this.g = "vision-common";
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 6));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new lgf(puaVar, (byte) 1));
        c1g c1gVar = k;
        this.h = c1gVar.containsKey("vision-common") ? xv3.d(context, (String) c1gVar.get("vision-common"), false) : -1;
    }
}
