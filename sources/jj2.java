// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class jj2 {
    public static final yn j = new yn("ClearcutLogger.API", new rs5(10), new wn());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final uee f;
    public final mb4 g;
    public final pde h;
    public final cff i;

    public jj2(Context context) {
        mb4 mb4Var = new mb4(context, j, null, new rlf((byte) 13));
        pde pdeVar = pde.a;
        cff cffVar = new cff(context);
        this.e = -1;
        uee ueeVar = uee.b;
        this.f = ueeVar;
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
        this.g = mb4Var;
        this.h = pdeVar;
        this.f = ueeVar;
        this.i = cffVar;
    }
}
