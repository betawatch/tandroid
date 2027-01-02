// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class mi2 {
    public static final op j = new op("ClearcutLogger.API", new jt5(10), new mp());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final kkh f;
    public final mb4 g;
    public final kci h;
    public final pki i;

    public mi2(Context context) {
        mb4 mb4Var = new mb4(context, j, null, new cj2((byte) 14));
        kci kciVar = kci.c;
        pki pkiVar = new pki(context);
        this.e = -1;
        kkh kkhVar = kkh.b;
        this.f = kkhVar;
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
        this.h = kciVar;
        this.f = kkhVar;
        this.i = pkiVar;
    }
}
