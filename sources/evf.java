// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class evf {
    public static p6e k;
    public static final o7e l;
    public final String a;
    public final String b;
    public final suf c;
    public final f1b d;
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
        l = new o7e(objArr);
    }

    public evf(Context context, f1b f1bVar, suf sufVar) {
        this.a = context.getPackageName();
        this.b = yr2.a(context);
        this.d = f1bVar;
        this.c = sufVar;
        twf.V3();
        this.g = "play-services-mlkit-image-labeling";
        bw6.b0();
        this.e = bw6.g0(new au7(this, (byte) 7));
        bw6.b0();
        f1bVar.getClass();
        this.f = bw6.g0(new mof(f1bVar, (byte) 2));
        o7e o7eVar = l;
        this.h = o7eVar.containsKey("play-services-mlkit-image-labeling") ? pz3.d(context, (String) o7eVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : xf6.c.a(this.g);
    }

    public final boolean c(jkf jkfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(jkfVar) == null || j - ((Long) hashMap.get(jkfVar)).longValue() > 30000;
    }
}
