// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ief {
    public static msf j;
    public static final dvf k;
    public final String a;
    public final String b;
    public final zdf c;
    public final uqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new dvf(objArr);
    }

    public ief(Context context, uqa uqaVar, zdf zdfVar) {
        this.a = context.getPackageName();
        this.b = cp2.a(context);
        this.d = uqaVar;
        this.c = zdfVar;
        lff.L3();
        this.g = "vision-common";
        in6.u0();
        this.e = in6.G0(new pl7(this, (byte) 6));
        in6.u0();
        uqaVar.getClass();
        this.f = in6.G0(new laf(uqaVar, (byte) 1));
        dvf dvfVar = k;
        this.h = dvfVar.containsKey("vision-common") ? dv3.d(context, (String) dvfVar.get("vision-common"), false) : -1;
    }
}
