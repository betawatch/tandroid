// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ief {
    public static spd k;
    public static final qqd l;
    public final String a;
    public final String b;
    public final xdf c;
    public final loa d;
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
        l = new qqd(objArr);
    }

    public ief(Context context, loa loaVar, xdf xdfVar) {
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = loaVar;
        this.c = xdfVar;
        xff.B0();
        this.g = "play-services-mlkit-image-labeling";
        xl6.I0();
        this.e = xl6.O0(new fk7(this, (byte) 7));
        xl6.I0();
        loaVar.getClass();
        this.f = xl6.O0(new r7f(loaVar, (byte) 2));
        qqd qqdVar = l;
        this.h = qqdVar.containsKey("play-services-mlkit-image-labeling") ? du3.d(context, (String) qqdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : x56.c.a(this.g);
    }

    public final boolean c(o3f o3fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(o3fVar) == null || j - ((Long) hashMap.get(o3fVar)).longValue() > 30000;
    }
}
