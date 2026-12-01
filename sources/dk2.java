// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class dk2 {
    public static final yn j = new yn("ClearcutLogger.API", new ru5(10), new wn());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final qhe f;
    public final nc4 g;
    public final nge h;
    public final xhf i;

    public dk2(Context context) {
        nc4 nc4Var = new nc4(context, j, null, new mof((byte) 13));
        nge ngeVar = nge.a;
        xhf xhfVar = new xhf(context);
        this.e = -1;
        qhe qheVar = qhe.b;
        this.f = qheVar;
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
        this.g = nc4Var;
        this.h = ngeVar;
        this.f = qheVar;
        this.i = xhfVar;
    }
}
