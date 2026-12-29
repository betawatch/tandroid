// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a7i {
    public static eli j;
    public static final uni k;
    public final String a;
    public final String b;
    public final r6i c;
    public final ssa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new uni(objArr);
    }

    public a7i(Context context, ssa ssaVar, r6i r6iVar) {
        this.a = context.getPackageName();
        this.b = ep2.a(context);
        this.d = ssaVar;
        this.c = r6iVar;
        d8i.k();
        this.g = "vision-common";
        kq6.w();
        this.e = kq6.F(new mo7(this, (byte) 6));
        kq6.w();
        ssaVar.getClass();
        this.f = kq6.F(new d3i(ssaVar, (byte) 1));
        uni uniVar = k;
        this.h = uniVar.containsKey("vision-common") ? lw3.d(context, (String) uniVar.get("vision-common"), false) : -1;
    }
}
