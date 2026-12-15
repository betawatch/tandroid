// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class iuf {
    public static mtd k;
    public static final eud l;
    public final String a;
    public final String b;
    public final duf c;
    public final vsa d;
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
        l = new eud(objArr);
    }

    public iuf(Context context, vsa vsaVar, duf dufVar) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = vsaVar;
        this.c = dufVar;
        suf.S();
        this.g = "subject-segmentation";
        xi9.O();
        this.e = xi9.T(new in7(this, (byte) 9));
        xi9.O();
        vsaVar.getClass();
        this.f = xi9.T(new ycf(vsaVar, (byte) 4));
        eud eudVar = l;
        this.h = eudVar.containsKey("subject-segmentation") ? vv3.d(context, (String) eudVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(guf gufVar, flf flfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(flfVar, elapsedRealtime)) {
            this.i.put(flfVar, Long.valueOf(elapsedRealtime));
            j4c.c(1, new re1(this, gufVar.zza(), flfVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return k96.c.a(this.g);
    }

    public final boolean d(flf flfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(flfVar) == null || j - ((Long) hashMap.get(flfVar)).longValue() > 30000;
    }
}
