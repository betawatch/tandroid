// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sgi {
    public static yfg k;
    public static final rgg l;
    public final String a;
    public final String b;
    public final ngi c;
    public final zqa d;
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
        l = new rgg(objArr);
    }

    public sgi(Context context, zqa zqaVar, ngi ngiVar) {
        this.a = context.getPackageName();
        this.b = dp2.a(context);
        this.d = zqaVar;
        this.c = ngiVar;
        chi.A2();
        this.g = "subject-segmentation";
        pp6.w();
        this.e = pp6.F(new hn7(this, (byte) 9));
        pp6.w();
        zqaVar.getClass();
        this.f = pp6.F(new kzh(zqaVar, (byte) 4));
        rgg rggVar = l;
        this.h = rggVar.containsKey("subject-segmentation") ? kw3.d(context, (String) rggVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(qgi qgiVar, r7i r7iVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(r7iVar, elapsedRealtime)) {
            this.i.put(r7iVar, Long.valueOf(elapsedRealtime));
            fhg.a(1, new te1(this, qgiVar.zza(), r7iVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return q96.c.a(this.g);
    }

    public final boolean d(r7i r7iVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(r7iVar) == null || j - ((Long) hashMap.get(r7iVar)).longValue() > 30000;
    }
}
