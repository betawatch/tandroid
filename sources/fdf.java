// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fdf {
    public static nod k;
    public static final mpd l;
    public final String a;
    public final String b;
    public final ucf c;
    public final ena d;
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
        l = new mpd(objArr);
    }

    public fdf(Context context, ena enaVar, ucf ucfVar) {
        this.a = context.getPackageName();
        this.b = sn2.a(context);
        this.d = enaVar;
        this.c = ucfVar;
        uef.D0();
        this.g = "play-services-mlkit-image-labeling";
        al6.u();
        this.e = al6.F(new ej7(this, (byte) 7));
        al6.u();
        enaVar.getClass();
        this.f = al6.F(new o6f(enaVar, (byte) 2));
        mpd mpdVar = l;
        this.h = mpdVar.containsKey("play-services-mlkit-image-labeling") ? jt3.d(context, (String) mpdVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : a56.c.a(this.g);
    }

    public final boolean c(l2f l2fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(l2fVar) == null || j - ((Long) hashMap.get(l2fVar)).longValue() > 30000;
    }
}
