// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gqf {
    public static eag j;
    public static final zyd k;
    public final String a;
    public final String b;
    public final mpf c;
    public final f2b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new zyd(objArr);
    }

    public gqf(Context context, f2b f2bVar, mpf mpfVar, String str) {
        this.a = context.getPackageName();
        this.b = as2.a(context);
        this.d = f2bVar;
        this.c = mpfVar;
        vrf.A4();
        this.g = str;
        ew6.b0();
        this.e = ew6.g0(new ou7(this, (byte) 5));
        ew6.b0();
        f2bVar.getClass();
        this.f = ew6.g0(new vpf(f2bVar, (byte) 0));
        zyd zydVar = k;
        this.h = zydVar.containsKey(str) ? rz3.d(context, (String) zydVar.get(str), false) : -1;
    }
}
