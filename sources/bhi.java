// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bhi {
    public static psg k;
    public static final otg l;
    public final String a;
    public final String b;
    public final pgi c;
    public final dha d;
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
        l = new otg(objArr);
    }

    public bhi(Context context, dha dhaVar, pgi pgiVar) {
        this.a = context.getPackageName();
        this.b = um2.a(context);
        this.d = dhaVar;
        this.c = pgiVar;
        qii.o();
        this.g = "play-services-mlkit-image-labeling";
        pk6.u();
        this.e = pk6.C(new rh7(this, (byte) 7));
        pk6.u();
        dhaVar.getClass();
        this.f = pk6.C(new kai(dhaVar, (byte) 2));
        otg otgVar = l;
        this.h = otgVar.containsKey("play-services-mlkit-image-labeling") ? lt3.d(context, (String) otgVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : e46.c.a(this.g);
    }

    public final boolean c(f6i f6iVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(f6iVar) == null || j - ((Long) hashMap.get(f6iVar)).longValue() > 30000;
    }
}
