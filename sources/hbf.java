// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hbf {
    public static gvf j;
    public static final sjd k;
    public final String a;
    public final String b;
    public final maf c;
    public final jra d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new sjd(objArr);
    }

    public hbf(Context context, jra jraVar, maf mafVar, String str) {
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = jraVar;
        this.c = mafVar;
        wcf.o();
        this.g = str;
        no6.P0();
        this.e = no6.U0(new im7(this, (byte) 5));
        no6.P0();
        jraVar.getClass();
        this.f = no6.U0(new waf(jraVar, (byte) 0));
        sjd sjdVar = k;
        this.h = sjdVar.containsKey(str) ? fv3.d(context, (String) sjdVar.get(str), false) : -1;
    }
}
