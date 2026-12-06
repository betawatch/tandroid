// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class urf {
    public static yqd k;
    public static final rrd l;
    public final String a;
    public final String b;
    public final prf c;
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
        l = new rrd(objArr);
    }

    public urf(Context context, uqa uqaVar, prf prfVar) {
        this.a = context.getPackageName();
        this.b = cp2.a(context);
        this.d = uqaVar;
        this.c = prfVar;
        esf.T();
        this.g = "subject-segmentation";
        in6.u0();
        this.e = in6.G0(new pl7(this, (byte) 9));
        in6.u0();
        uqaVar.getClass();
        this.f = in6.G0(new laf(uqaVar, (byte) 4));
        rrd rrdVar = l;
        this.h = rrdVar.containsKey("subject-segmentation") ? dv3.d(context, (String) rrdVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(srf srfVar, sif sifVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(sifVar, elapsedRealtime)) {
            this.i.put(sifVar, Long.valueOf(elapsedRealtime));
            pvb.c(1, new je1(this, srfVar.zza(), sifVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return h76.c.a(this.g);
    }

    public final boolean d(sif sifVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(sifVar) == null || j - ((Long) hashMap.get(sifVar)).longValue() > 30000;
    }
}
