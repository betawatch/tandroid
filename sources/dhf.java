// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dhf {
    public static msd k;
    public static final ktd l;
    public final String a;
    public final String b;
    public final rgf c;
    public final uqa d;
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
        l = new ktd(objArr);
    }

    public dhf(Context context, uqa uqaVar, rgf rgfVar) {
        this.a = context.getPackageName();
        this.b = cp2.a(context);
        this.d = uqaVar;
        this.c = rgfVar;
        rif.C0();
        this.g = "play-services-mlkit-image-labeling";
        in6.u0();
        this.e = in6.G0(new pl7(this, (byte) 7));
        in6.u0();
        uqaVar.getClass();
        this.f = in6.G0(new laf(uqaVar, (byte) 2));
        ktd ktdVar = l;
        this.h = ktdVar.containsKey("play-services-mlkit-image-labeling") ? dv3.d(context, (String) ktdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : h76.c.a(this.g);
    }

    public final boolean c(g6f g6fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(g6fVar) == null || j - ((Long) hashMap.get(g6fVar)).longValue() > 30000;
    }
}
