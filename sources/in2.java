// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class in2 {
    public static final zp j = new zp("ClearcutLogger.API", new d46(10), new xp());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final mhg f;
    public final zi4 g;
    public final m9h h;
    public final shh i;

    public in2(Context context) {
        zi4 zi4Var = new zi4(context, j, null, new yn2((byte) 14));
        m9h m9hVar = m9h.c;
        shh shhVar = new shh(context);
        this.e = -1;
        mhg mhgVar = mhg.b;
        this.f = mhgVar;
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
        this.g = zi4Var;
        this.h = m9hVar;
        this.f = mhgVar;
        this.i = shhVar;
    }
}
