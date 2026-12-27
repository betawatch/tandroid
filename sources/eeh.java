// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eeh {
    public static qpf k;
    public static final pqf l;
    public final String a;
    public final String b;
    public final sdh c;
    public final y0b d;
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
        l = new pqf(objArr);
    }

    public eeh(Context context, y0b y0bVar, sdh sdhVar) {
        this.a = context.getPackageName();
        this.b = rr2.a(context);
        this.d = y0bVar;
        this.c = sdhVar;
        tfh.V3();
        this.g = "play-services-mlkit-image-labeling";
        vv6.G();
        this.e = vv6.K(new wt7(this, (byte) 7));
        vv6.G();
        y0bVar.getClass();
        this.f = vv6.K(new m7h(y0bVar, (byte) 2));
        pqf pqfVar = l;
        this.h = pqfVar.containsKey("play-services-mlkit-image-labeling") ? kz3.d(context, (String) pqfVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : qf6.c.a(this.g);
    }

    public final boolean c(j3h j3hVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(j3hVar) == null || j - ((Long) hashMap.get(j3hVar)).longValue() > 30000;
    }
}
