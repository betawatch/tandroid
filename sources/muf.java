// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class muf {
    public static qtd k;
    public static final iud l;
    public final String a;
    public final String b;
    public final huf c;
    public final ysa d;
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
        l = new iud(objArr);
    }

    public muf(Context context, ysa ysaVar, huf hufVar) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ysaVar;
        this.c = hufVar;
        wuf.S();
        this.g = "subject-segmentation";
        aj9.O();
        this.e = aj9.T(new ln7(this, (byte) 9));
        aj9.O();
        ysaVar.getClass();
        this.f = aj9.T(new cdf(ysaVar, (byte) 4));
        iud iudVar = l;
        this.h = iudVar.containsKey("subject-segmentation") ? wv3.d(context, (String) iudVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(kuf kufVar, jlf jlfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(jlfVar, elapsedRealtime)) {
            this.i.put(jlfVar, Long.valueOf(elapsedRealtime));
            n4c.c(1, new re1(this, kufVar.zza(), jlfVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return n96.c.a(this.g);
    }

    public final boolean d(jlf jlfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(jlfVar) == null || j - ((Long) hashMap.get(jlfVar)).longValue() > 30000;
    }
}
