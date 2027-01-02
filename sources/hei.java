// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hei {
    public static isi j;
    public static final yui k;
    public final String a;
    public final String b;
    public final ydi c;
    public final dha d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new yui(objArr);
    }

    public hei(Context context, dha dhaVar, ydi ydiVar) {
        this.a = context.getPackageName();
        this.b = um2.a(context);
        this.d = dhaVar;
        this.c = ydiVar;
        kfi.l();
        this.g = "vision-common";
        pk6.u();
        this.e = pk6.C(new rh7(this, (byte) 6));
        pk6.u();
        dhaVar.getClass();
        this.f = pk6.C(new kai(dhaVar, (byte) 1));
        yui yuiVar = k;
        this.h = yuiVar.containsKey("vision-common") ? lt3.d(context, (String) yuiVar.get("vision-common"), false) : -1;
    }
}
