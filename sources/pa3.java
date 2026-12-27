// default package

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pa3 implements nz6 {
    public Context a;

    public final qa3 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        qa3 qa3Var = new qa3();
        qa3Var.a = gw3.a(ckf.a);
        v9 v9Var = new v9(context);
        qa3Var.b = v9Var;
        qa3Var.c = gw3.a(new si4(v9Var, new t63(v9Var, (byte) 0), (byte) 14));
        v9 v9Var2 = qa3Var.b;
        qa3Var.d = new t63(v9Var2, (byte) 2);
        byte b = 26;
        jd9 a = gw3.a(new si4(qa3Var.d, gw3.a(new t63(v9Var2, (byte) 1)), b));
        qa3Var.e = a;
        m9h m9hVar = new m9h(b);
        v9 v9Var3 = qa3Var.b;
        sg8 sg8Var = new sg8(v9Var3, a, m9hVar, false, (byte) 9);
        jd9 jd9Var = qa3Var.a;
        jd9 jd9Var2 = qa3Var.c;
        qa3Var.f = gw3.a(new sg8(new iq2(jd9Var, jd9Var2, sg8Var, a, a, (byte) 4), new hv2(v9Var3, jd9Var2, a, sg8Var, jd9Var, a, a), new e4f(jd9Var, a, sg8Var, a, (byte) 21), false, (byte) 17));
        return qa3Var;
    }

    @Override // nz6
    public final oz6 b(dr drVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new qr5().b(drVar);
        }
        int h = ht7.h(((bx4) drVar.c).t);
        flf.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ufe.M(h)));
        rz rzVar = new rz(new qz(h, (byte) 0), new qz(h, (byte) 1));
        rzVar.b = true;
        return rzVar.b(drVar);
    }
}
