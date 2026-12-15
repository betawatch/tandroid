// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sjf {
    public static bvd k;
    public static final zvd l;
    public final String a;
    public final String b;
    public final gjf c;
    public final wsa d;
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
        l = new zvd(objArr);
    }

    public sjf(Context context, wsa wsaVar, gjf gjfVar) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = wsaVar;
        this.c = gjfVar;
        glf.p0();
        this.g = "play-services-mlkit-image-labeling";
        yi9.O();
        this.e = yi9.T(new jn7(this, (byte) 7));
        yi9.O();
        wsaVar.getClass();
        this.f = yi9.T(new adf(wsaVar, (byte) 2));
        zvd zvdVar = l;
        this.h = zvdVar.containsKey("play-services-mlkit-image-labeling") ? wv3.d(context, (String) zvdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : l96.c.a(this.g);
    }

    public final boolean c(w8f w8fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(w8fVar) == null || j - ((Long) hashMap.get(w8fVar)).longValue() > 30000;
    }
}
