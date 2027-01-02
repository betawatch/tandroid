// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qri {
    public static crg k;
    public static final urg l;
    public final String a;
    public final String b;
    public final lri c;
    public final dha d;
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
        l = new urg(objArr);
    }

    public qri(Context context, dha dhaVar, lri lriVar) {
        this.a = context.getPackageName();
        this.b = um2.a(context);
        this.d = dhaVar;
        this.c = lriVar;
        asi.q0();
        this.g = "subject-segmentation";
        pk6.u();
        this.e = pk6.C(new rh7(this, (byte) 9));
        pk6.u();
        dhaVar.getClass();
        this.f = pk6.C(new kai(dhaVar, (byte) 4));
        urg urgVar = l;
        this.h = urgVar.containsKey("subject-segmentation") ? lt3.d(context, (String) urgVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(ori oriVar, rii riiVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(riiVar, elapsedRealtime)) {
            this.i.put(riiVar, Long.valueOf(elapsedRealtime));
            zlg.a(1, new zd1(this, oriVar.zza(), riiVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return e46.c.a(this.g);
    }

    public final boolean d(rii riiVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(riiVar) == null || j - ((Long) hashMap.get(riiVar)).longValue() > 30000;
    }
}
