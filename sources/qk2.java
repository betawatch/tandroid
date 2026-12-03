// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class qk2 {
    public static final mo j = new mo("ClearcutLogger.API", new lv5(10), new ko());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final oie f;
    public final id4 g;
    public final khe h;
    public final wif i;

    public qk2(Context context) {
        id4 id4Var = new id4(context, j, null, new lpf((byte) 13));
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
        this.g = id4Var;
        this.h = kheVar;
        this.f = oieVar;
        this.i = wifVar;
    }
}
