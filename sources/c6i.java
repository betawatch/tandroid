// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c6i {
    public static nhg k;
    public static final mig l;
    public final String a;
    public final String b;
    public final q5i c;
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
        l = new mig(objArr);
    }

    public c6i(Context context, zqa zqaVar, q5i q5iVar) {
        this.a = context.getPackageName();
        this.b = dp2.a(context);
        this.d = zqaVar;
        this.c = q5iVar;
        q7i.H1();
        this.g = "play-services-mlkit-image-labeling";
        pp6.w();
        this.e = pp6.F(new hn7(this, (byte) 7));
        pp6.w();
        zqaVar.getClass();
        this.f = pp6.F(new kzh(zqaVar, (byte) 2));
        mig migVar = l;
        this.h = migVar.containsKey("play-services-mlkit-image-labeling") ? kw3.d(context, (String) migVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : q96.c.a(this.g);
    }

    public final boolean c(fvh fvhVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(fvhVar) == null || j - ((Long) hashMap.get(fvhVar)).longValue() > 30000;
    }
}
