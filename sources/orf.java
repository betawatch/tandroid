// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class orf {
    public static uqd k;
    public static final mrd l;
    public final String a;
    public final String b;
    public final jrf c;
    public final hqa d;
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
        l = new mrd(objArr);
    }

    public orf(Context context, hqa hqaVar, jrf jrfVar) {
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = hqaVar;
        this.c = jrfVar;
        yrf.T();
        this.g = "subject-segmentation";
        ng9.H0();
        this.e = ng9.N0(new jl7(this, (byte) 9));
        ng9.H0();
        hqaVar.getClass();
        this.f = ng9.N0(new faf(hqaVar, (byte) 4));
        mrd mrdVar = l;
        this.h = mrdVar.containsKey("subject-segmentation") ? zu3.d(context, (String) mrdVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(mrf mrfVar, mif mifVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(mifVar, elapsedRealtime)) {
            this.i.put(mifVar, Long.valueOf(elapsedRealtime));
            wub.c(1, new ee1(this, mrfVar.zza(), mifVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return c76.c.a(this.g);
    }

    public final boolean d(mif mifVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(mifVar) == null || j - ((Long) hashMap.get(mifVar)).longValue() > 30000;
    }
}
