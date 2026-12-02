// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class obf {
    public static spf j;
    public static final isf k;
    public final String a;
    public final String b;
    public final fbf c;
    public final loa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new isf(objArr);
    }

    public obf(Context context, loa loaVar, fbf fbfVar) {
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = loaVar;
        this.c = fbfVar;
        rcf.O3();
        this.g = "vision-common";
        xl6.I0();
        this.e = xl6.O0(new fk7(this, (byte) 6));
        xl6.I0();
        loaVar.getClass();
        this.f = xl6.O0(new r7f(loaVar, (byte) 1));
        isf isfVar = k;
        this.h = isfVar.containsKey("vision-common") ? du3.d(context, (String) isfVar.get("vision-common"), false) : -1;
    }
}
