// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class auf {
    public static j5e k;
    public static final i6e l;
    public final String a;
    public final String b;
    public final otf c;
    public final r0b d;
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
        l = new i6e(objArr);
    }

    public auf(Context context, r0b r0bVar, otf otfVar) {
        this.a = context.getPackageName();
        this.b = xq2.a(context);
        this.d = r0bVar;
        this.c = otfVar;
        pvf.a4();
        this.g = "play-services-mlkit-image-labeling";
        uu6.c0();
        this.e = uu6.h0(new ct7(this, (byte) 7));
        uu6.c0();
        r0bVar.getClass();
        this.f = uu6.h0(new inf(r0bVar, (byte) 2));
        i6e i6eVar = l;
        this.h = i6eVar.containsKey("play-services-mlkit-image-labeling") ? jy3.d(context, (String) i6eVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : re6.c.a(this.g);
    }

    public final boolean c(fjf fjfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(fjfVar) == null || j - ((Long) hashMap.get(fjfVar)).longValue() > 30000;
    }
}
