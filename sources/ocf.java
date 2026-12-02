// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ocf {
    public static sqf j;
    public static final itf k;
    public final String a;
    public final String b;
    public final fcf c;
    public final apa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new itf(objArr);
    }

    public ocf(Context context, apa apaVar, fcf fcfVar) {
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = apaVar;
        this.c = fcfVar;
        rdf.O3();
        this.g = "vision-common";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 6));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new r8f(apaVar, (byte) 1));
        itf itfVar = k;
        this.h = itfVar.containsKey("vision-common") ? xu3.d(context, (String) itfVar.get("vision-common"), false) : -1;
    }
}
