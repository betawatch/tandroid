// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class om2 {
    public static final bp j = new bp("ClearcutLogger.API", new g36(10), new zo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final hxe f;
    public final di4 g;
    public final ipf h;
    public final oxf i;

    public om2(Context context) {
        di4 di4Var = new di4(context, j, null, new en2((byte) 14));
        ipf ipfVar = ipf.c;
        oxf oxfVar = new oxf(context);
        this.e = -1;
        hxe hxeVar = hxe.b;
        this.f = hxeVar;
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
        this.g = di4Var;
        this.h = ipfVar;
        this.f = hxeVar;
        this.i = oxfVar;
    }
}
