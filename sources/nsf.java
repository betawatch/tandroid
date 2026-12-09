// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nsf {
    public static rrd k;
    public static final jsd l;
    public final String a;
    public final String b;
    public final isf c;
    public final qra d;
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
        l = new jsd(objArr);
    }

    public nsf(Context context, qra qraVar, isf isfVar) {
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = qraVar;
        this.c = isfVar;
        xsf.V();
        this.g = "subject-segmentation";
        oo6.A0();
        this.e = oo6.G0(new vm7(this, (byte) 9));
        oo6.A0();
        qraVar.getClass();
        this.f = oo6.G0(new ebf(qraVar, (byte) 4));
        jsd jsdVar = l;
        this.h = jsdVar.containsKey("subject-segmentation") ? hv3.d(context, (String) jsdVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(lsf lsfVar, ljf ljfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(ljfVar, elapsedRealtime)) {
            this.i.put(ljfVar, Long.valueOf(elapsedRealtime));
            kwb.c(1, new oe1(this, lsfVar.zza(), ljfVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return o86.c.a(this.g);
    }

    public final boolean d(ljf ljfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(ljfVar) == null || j - ((Long) hashMap.get(ljfVar)).longValue() > 30000;
    }
}
