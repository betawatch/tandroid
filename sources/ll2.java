// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class ll2 {
    public static final ap j = new ap("ClearcutLogger.API", new dy5(10), new yo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final bne f;
    public final qe4 g;
    public final yle h;
    public final inf i;

    public ll2(Context context) {
        qe4 qe4Var = new qe4(context, j, null, new ytf((byte) 13));
        yle yleVar = yle.a;
        inf infVar = new inf(context);
        this.e = -1;
        bne bneVar = bne.b;
        this.f = bneVar;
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
        this.h = yleVar;
        this.f = bneVar;
        this.i = infVar;
    }
}
