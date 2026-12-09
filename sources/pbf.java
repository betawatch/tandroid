// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pbf {
    public static ovf j;
    public static final akd k;
    public final String a;
    public final String b;
    public final vaf c;
    public final qra d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new akd(objArr);
    }

    public pbf(Context context, qra qraVar, vaf vafVar, String str) {
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = qraVar;
        this.c = vafVar;
        edf.o();
        this.g = str;
        oo6.A0();
        this.e = oo6.G0(new vm7(this, (byte) 5));
        oo6.A0();
        qraVar.getClass();
        this.f = oo6.G0(new ebf(qraVar, (byte) 0));
        akd akdVar = k;
        this.h = akdVar.containsKey(str) ? hv3.d(context, (String) akdVar.get(str), false) : -1;
    }
}
