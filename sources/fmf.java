// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fmf {
    public static ild k;
    public static final amd l;
    public final String a;
    public final String b;
    public final amf c;
    public final xla d;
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
        l = new amd(objArr);
    }

    public fmf(Context context, xla xlaVar, amf amfVar) {
        this.a = context.getPackageName();
        this.b = rn2.a(context);
        this.d = xlaVar;
        this.c = amfVar;
        pmf.S();
        this.g = "subject-segmentation";
        wj6.v();
        this.e = wj6.G(new bi7(this, (byte) 9));
        wj6.v();
        xlaVar.getClass();
        this.f = wj6.G(new w4f(xlaVar, (byte) 4));
        amd amdVar = l;
        this.h = amdVar.containsKey("subject-segmentation") ? ft3.d(context, (String) amdVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(dmf dmfVar, ddf ddfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(ddfVar, elapsedRealtime)) {
            this.i.put(ddfVar, Long.valueOf(elapsedRealtime));
            mqb.c(1, new fd1(this, dmfVar.zza(), ddfVar, c(), (byte) 4));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return x36.c.a(this.g);
    }

    public final boolean d(ddf ddfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(ddfVar) == null || j - ((Long) hashMap.get(ddfVar)).longValue() > 30000;
    }
}
