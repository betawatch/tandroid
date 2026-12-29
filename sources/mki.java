// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mki {
    public static sjg k;
    public static final lkg l;
    public final String a;
    public final String b;
    public final hki c;
    public final ssa d;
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
        l = new lkg(objArr);
    }

    public mki(Context context, ssa ssaVar, hki hkiVar) {
        this.a = context.getPackageName();
        this.b = ep2.a(context);
        this.d = ssaVar;
        this.c = hkiVar;
        wki.A2();
        this.g = "subject-segmentation";
        kq6.w();
        this.e = kq6.F(new mo7(this, (byte) 9));
        kq6.w();
        ssaVar.getClass();
        this.f = kq6.F(new d3i(ssaVar, (byte) 4));
        lkg lkgVar = l;
        this.h = lkgVar.containsKey("subject-segmentation") ? lw3.d(context, (String) lkgVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(kki kkiVar, kbi kbiVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(kbiVar, elapsedRealtime)) {
            this.i.put(kbiVar, Long.valueOf(elapsedRealtime));
            zkg.a(1, new ue1(this, kkiVar.zza(), kbiVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return u96.c.a(this.g);
    }

    public final boolean d(kbi kbiVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(kbiVar) == null || j - ((Long) hashMap.get(kbiVar)).longValue() > 30000;
    }
}
