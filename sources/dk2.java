// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class dk2 {
    public static final yn j = new yn("ClearcutLogger.API", new su5(10), new wn());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final phe f;
    public final oc4 g;
    public final mge h;
    public final whf i;

    public dk2(Context context) {
        oc4 oc4Var = new oc4(context, j, null, new lof((byte) 13));
        mge mgeVar = mge.a;
        whf whfVar = new whf(context);
        this.e = -1;
        phe pheVar = phe.b;
        this.f = pheVar;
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
        this.g = oc4Var;
        this.h = mgeVar;
        this.f = pheVar;
        this.i = whfVar;
    }
}
