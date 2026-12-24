// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class rn2 {
    public static final bq j = new bq("ClearcutLogger.API", new n46(10), new zp());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final vze f;
    public final hj4 g;
    public final vrf h;
    public final b0g i;

    public rn2(Context context) {
        hj4 hj4Var = new hj4(context, j, null, new ho2((byte) 14));
        vrf vrfVar = vrf.c;
        b0g b0gVar = new b0g(context);
        this.e = -1;
        vze vzeVar = vze.b;
        this.f = vzeVar;
        this.a = context;
        this.b = context.getPackageName();
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("ClearcutLogger", "This can't happen.", e);
        }
        this.c = i;
        this.e = -1;
        this.d = "VISION";
        this.g = hj4Var;
        this.h = vrfVar;
        this.f = vzeVar;
        this.i = b0gVar;
    }
}
