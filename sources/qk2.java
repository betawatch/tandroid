// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class qk2 {
    public static final mo j = new mo("ClearcutLogger.API", new mv5(10), new ko());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final pie f;
    public final jd4 g;
    public final lhe h;
    public final xif i;

    public qk2(Context context) {
        jd4 jd4Var = new jd4(context, j, null, new mpf((byte) 13));
        lhe lheVar = lhe.a;
        xif xifVar = new xif(context);
        this.e = -1;
        pie pieVar = pie.b;
        this.f = pieVar;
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
        this.h = lheVar;
        this.f = pieVar;
        this.i = xifVar;
    }
}
