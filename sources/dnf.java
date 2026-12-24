// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dnf {
    public static myd k;
    public static final lzd l;
    public final String a;
    public final String b;
    public final rmf c;
    public final pua d;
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
        l = new lzd(objArr);
    }

    public dnf(Context context, pua puaVar, rmf rmfVar) {
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = rmfVar;
        rof.C0();
        this.g = "play-services-mlkit-image-labeling";
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 7));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new lgf(puaVar, (byte) 2));
        lzd lzdVar = l;
        this.h = lzdVar.containsKey("play-services-mlkit-image-labeling") ? xv3.d(context, (String) lzdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : z96.c.a(this.g);
    }

    public final boolean c(hcf hcfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(hcfVar) == null || j - ((Long) hashMap.get(hcfVar)).longValue() > 30000;
    }
}
