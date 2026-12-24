// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hkf {
    public static myf j;
    public static final c1g k;
    public final String a;
    public final String b;
    public final yjf c;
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

    public hkf(Context context, pua puaVar, yjf yjfVar) {
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = yjfVar;
        klf.M3();
        this.g = "vision-common";
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 6));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new kgf(puaVar, (byte) 1));
        c1g c1gVar = k;
        this.h = c1gVar.containsKey("vision-common") ? xv3.d(context, (String) c1gVar.get("vision-common"), false) : -1;
    }
}
