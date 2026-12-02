// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class iff {
    public static sqd k;
    public static final qrd l;
    public final String a;
    public final String b;
    public final xef c;
    public final apa d;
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
        l = new qrd(objArr);
    }

    public iff(Context context, apa apaVar, xef xefVar) {
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = apaVar;
        this.c = xefVar;
        xgf.D0();
        this.g = "play-services-mlkit-image-labeling";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 7));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new r8f(apaVar, (byte) 2));
        qrd qrdVar = l;
        this.h = qrdVar.containsKey("play-services-mlkit-image-labeling") ? xu3.d(context, (String) qrdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : s66.c.a(this.g);
    }

    public final boolean c(m4f m4fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(m4fVar) == null || j - ((Long) hashMap.get(m4fVar)).longValue() > 30000;
    }
}
