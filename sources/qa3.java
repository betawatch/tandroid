// default package

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qa3 implements b07 {
    public Context a;

    public final ra3 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        ra3 ra3Var = new ra3();
        ra3Var.a = hw3.a(ilf.a);
        v9 v9Var = new v9(context);
        ra3Var.b = v9Var;
        ra3Var.c = hw3.a(new ti4(v9Var, new u63(v9Var, (byte) 0), (byte) 14));
        v9 v9Var2 = ra3Var.b;
        ra3Var.d = new u63(v9Var2, (byte) 2);
        byte b = 26;
        je9 a = hw3.a(new ti4(ra3Var.d, hw3.a(new u63(v9Var2, (byte) 1)), b));
        ra3Var.e = a;
        bbh bbhVar = new bbh(b);
        v9 v9Var3 = ra3Var.b;
        sh8 sh8Var = new sh8(v9Var3, a, bbhVar, false, (byte) 9);
        je9 je9Var = ra3Var.a;
        je9 je9Var2 = ra3Var.c;
        ra3Var.f = hw3.a(new sh8(new jq2(je9Var, je9Var2, sh8Var, a, a, (byte) 4), new iv2(v9Var3, je9Var2, a, sh8Var, je9Var, a, a), new t5f(je9Var, a, sh8Var, a, (byte) 21), false, (byte) 17));
        return ra3Var;
    }

    @Override // b07
    public final c07 b(dr drVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new sr5().b(drVar);
        }
        int h = vt7.h(((cx4) drVar.c).t);
        rmf.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ghe.M(h)));
        rz rzVar = new rz(new qz(h, (byte) 0), new qz(h, (byte) 1));
        rzVar.b = true;
        return rzVar.b(drVar);
    }
}
