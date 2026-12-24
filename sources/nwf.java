// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nwf {
    public static y7e k;
    public static final x8e l;
    public final String a;
    public final String b;
    public final bwf c;
    public final f2b d;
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
        l = new x8e(objArr);
    }

    public nwf(Context context, f2b f2bVar, bwf bwfVar) {
        this.a = context.getPackageName();
        this.b = as2.a(context);
        this.d = f2bVar;
        this.c = bwfVar;
        cyf.V3();
        this.g = "play-services-mlkit-image-labeling";
        ew6.b0();
        this.e = ew6.g0(new ou7(this, (byte) 7));
        ew6.b0();
        f2bVar.getClass();
        this.f = ew6.g0(new vpf(f2bVar, (byte) 2));
        x8e x8eVar = l;
        this.h = x8eVar.containsKey("play-services-mlkit-image-labeling") ? rz3.d(context, (String) x8eVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : ag6.c.a(this.g);
    }

    public final boolean c(slf slfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(slfVar) == null || j - ((Long) hashMap.get(slfVar)).longValue() > 30000;
    }
}
