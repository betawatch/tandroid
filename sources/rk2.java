// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class rk2 {
    public static final no j = new no("ClearcutLogger.API", new nv5(10), new lo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final oie f;
    public final jd4 g;
    public final khe h;
    public final wif i;

    public rk2(Context context) {
        jd4 jd4Var = new jd4(context, j, null, new lpf((byte) 13));
        khe kheVar = khe.a;
        wif wifVar = new wif(context);
        this.e = -1;
        oie oieVar = oie.b;
        this.f = oieVar;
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
        this.g = jd4Var;
        this.h = kheVar;
        this.f = oieVar;
        this.i = wifVar;
    }
}
