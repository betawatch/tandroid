// default package

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f63 implements nq6 {
    public Context a;

    @Override // nq6
    public final oq6 a(sq sqVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            Context context = this.a;
            byte b = 28;
            if (context == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")) {
                return new wii(b).a(sqVar);
            }
        }
        int h = rj7.h(((qq4) sqVar.c).t);
        log.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(pjf.M(h)));
        yy yyVar = new yy(new xy(h, (byte) 0), new xy(h, (byte) 1));
        yyVar.b = true;
        return yyVar.a(sqVar);
    }

    public final g63 b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        g63 g63Var = new g63();
        g63Var.a = qr3.a(zmg.a);
        xt5 xt5Var = new xt5(context);
        g63Var.b = xt5Var;
        g63Var.c = qr3.a(new oj3(xt5Var, new j23(xt5Var, (byte) 0), false, (byte) 21));
        xt5 xt5Var2 = g63Var.b;
        g63Var.d = new j23(xt5Var2, (byte) 1);
        w19 a = qr3.a(new k49(g63Var.d, qr3.a(new bn3((Object) xt5Var2, (byte) 2)), (byte) 5));
        g63Var.e = a;
        hsi hsiVar = new hsi((byte) 26);
        xt5 xt5Var3 = g63Var.b;
        c27 c27Var = new c27(xt5Var3, a, hsiVar, false, (byte) 16);
        w19 w19Var = g63Var.a;
        w19 w19Var2 = g63Var.c;
        g63Var.f = qr3.a(new c27(new hm2(w19Var, w19Var2, c27Var, a, a, (byte) 4), new er2(xt5Var3, w19Var2, a, c27Var, w19Var, a, a), new r7g(w19Var, a, c27Var, a, false), false, (byte) 25));
        return g63Var;
    }
}
