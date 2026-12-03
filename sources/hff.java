// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hff {
    public static rqd k;
    public static final prd l;
    public final String a;
    public final String b;
    public final wef c;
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
        l = new prd(objArr);
    }

    public hff(Context context, apa apaVar, wef wefVar) {
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = apaVar;
        this.c = wefVar;
        wgf.D0();
        this.g = "play-services-mlkit-image-labeling";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 7));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new q8f(apaVar, (byte) 2));
        prd prdVar = l;
        this.h = prdVar.containsKey("play-services-mlkit-image-labeling") ? yu3.d(context, (String) prdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : t66.c.a(this.g);
    }

    public final boolean c(l4f l4fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(l4fVar) == null || j - ((Long) hashMap.get(l4fVar)).longValue() > 30000;
    }
}
