// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new by5(10), new yo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final zme f;
    public final qe4 g;
    public final wle h;
    public final gnf i;

    public ll2(Context context) {
        qe4 qe4Var = new qe4(context, j, null, new wtf((byte) 13));
        wle wleVar = wle.a;
        gnf gnfVar = new gnf(context);
        this.e = -1;
        zme zmeVar = zme.b;
        this.f = zmeVar;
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
        this.g = qe4Var;
        this.h = wleVar;
        this.f = zmeVar;
        this.i = gnfVar;
    }
}
