// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class qk2 {
    public static final no j = new no("ClearcutLogger.API", new vv5(10), new lo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final dke f;
    public final sd4 g;
    public final aje h;
    public final lkf i;

    public qk2(Context context) {
        sd4 sd4Var = new sd4(context, j, null, new arf((byte) 13));
        aje ajeVar = aje.a;
        lkf lkfVar = new lkf(context);
        this.e = -1;
        dke dkeVar = dke.b;
        this.f = dkeVar;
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
        this.g = sd4Var;
        this.h = ajeVar;
        this.f = dkeVar;
        this.i = lkfVar;
    }
}
