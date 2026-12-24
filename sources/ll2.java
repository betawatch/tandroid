// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new oy5(10), new yo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final jqe f;
    public final ne4 g;
    public final gpe h;
    public final qqf i;

    public ll2(Context context) {
        ne4 ne4Var = new ne4(context, j, null, new gxf((byte) 13));
        gpe gpeVar = gpe.a;
        qqf qqfVar = new qqf(context);
        this.e = -1;
        jqe jqeVar = jqe.b;
        this.f = jqeVar;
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
        this.g = ne4Var;
        this.h = gpeVar;
        this.f = jqeVar;
        this.i = qqfVar;
    }
}
