// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class ij2 {
    public static final op j = new op("ClearcutLogger.API", new iv5(10), new mp());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final rkh f;
    public final fd4 g;
    public final qci h;
    public final vki i;

    public ij2(Context context) {
        fd4 fd4Var = new fd4(context, j, null, new yj2((byte) 14));
        qci qciVar = qci.c;
        vki vkiVar = new vki(context);
        this.e = -1;
        rkh rkhVar = rkh.b;
        this.f = rkhVar;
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
        this.g = fd4Var;
        this.h = qciVar;
        this.f = rkhVar;
        this.i = vkiVar;
    }
}
