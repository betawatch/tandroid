// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class uk2 {
    public static final mp j = new mp("ClearcutLogger.API", new sy5(10), new kp());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final ddh f;
    public final if4 g;
    public final d5i h;
    public final idi i;

    public uk2(Context context) {
        if4 if4Var = new if4(context, j, null, new ll2((byte) 14));
        d5i d5iVar = d5i.c;
        idi idiVar = new idi(context);
        this.e = -1;
        ddh ddhVar = ddh.b;
        this.f = ddhVar;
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
        this.g = if4Var;
        this.h = d5iVar;
        this.f = ddhVar;
        this.i = idiVar;
    }
}
