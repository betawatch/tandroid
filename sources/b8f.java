// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class b8f {
    public static zrf j;
    public static final ngd k;
    public final String a;
    public final String b;
    public final h7f c;
    public final koa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new ngd(objArr);
    }

    public b8f(Context context, koa koaVar, h7f h7fVar, String str) {
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = koaVar;
        this.c = h7fVar;
        q9f.p();
        this.g = str;
        yl6.I0();
        this.e = yl6.O0(new fk7(this, (byte) 5));
        yl6.I0();
        koaVar.getClass();
        this.f = yl6.O0(new q7f(koaVar, (byte) 0));
        ngd ngdVar = k;
        this.h = ngdVar.containsKey(str) ? eu3.d(context, (String) ngdVar.get(str), false) : -1;
    }
}
