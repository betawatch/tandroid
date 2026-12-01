// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hef {
    public static rpd k;
    public static final pqd l;
    public final String a;
    public final String b;
    public final wdf c;
    public final koa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new pqd(objArr);
    }

    public hef(Context context, koa koaVar, wdf wdfVar) {
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = koaVar;
        this.c = wdfVar;
        wff.B0();
        this.g = "play-services-mlkit-image-labeling";
        yl6.I0();
        this.e = yl6.O0(new fk7(this, (byte) 7));
        yl6.I0();
        koaVar.getClass();
        this.f = yl6.O0(new q7f(koaVar, (byte) 2));
        pqd pqdVar = l;
        this.h = pqdVar.containsKey("play-services-mlkit-image-labeling") ? eu3.d(context, (String) pqdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : y56.c.a(this.g);
    }

    public final boolean c(n3f n3fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(n3fVar) == null || j - ((Long) hashMap.get(n3fVar)).longValue() > 30000;
    }
}
