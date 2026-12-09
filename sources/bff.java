// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bff {
    public static ftf j;
    public static final wvf k;
    public final String a;
    public final String b;
    public final sef c;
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
        k = new wvf(objArr);
    }

    public bff(Context context, qra qraVar, sef sefVar) {
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = qraVar;
        this.c = sefVar;
        egf.L3();
        this.g = "vision-common";
        oo6.A0();
        this.e = oo6.G0(new vm7(this, (byte) 6));
        oo6.A0();
        qraVar.getClass();
        this.f = oo6.G0(new ebf(qraVar, (byte) 1));
        wvf wvfVar = k;
        this.h = wvfVar.containsKey("vision-common") ? hv3.d(context, (String) wvfVar.get("vision-common"), false) : -1;
    }
}
