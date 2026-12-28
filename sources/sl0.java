// default package

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sl0 implements dt6, b2g {
    public Context a;

    public /* synthetic */ sl0(Context context, boolean z) {
        this.a = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(dt4 dt4Var) {
        String str = dt4Var.t;
        if (str == null || !sm7.k(str)) {
            return g59.b(0, 0, 0, 0);
        }
        String str2 = dt4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return g59.b(4, 0, 0, 0);
        }
        return g59.b(1, 0, 0, 0);
    }

    @Override // f2g
    public final Object a() {
        return this.a;
    }

    @Override // dt6
    public final et6 b(qq qqVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            Context context = this.a;
            byte b = 28;
            if (context == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")) {
                return new k1i(b).b(qqVar);
            }
        }
        int h = sm7.h(((dt4) qqVar.c).t);
        cdg.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(t7f.M(h)));
        cz czVar = new cz(new bz(h, (byte) 0), new bz(h, (byte) 1));
        czVar.b = true;
        return czVar.b(qqVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final u73 c() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        u73 u73Var = new u73();
        u73Var.a = ft3.a(zbg.a);
        t9 t9Var = new t9(context);
        u73Var.b = t9Var;
        u73Var.c = ft3.a(new dy3((Object) t9Var, (Object) new w33(t9Var, (byte) 0), (byte) 19));
        t9 t9Var2 = u73Var.b;
        u73Var.d = new w33(t9Var2, (byte) 1);
        m59 a = ft3.a(new ck9(u73Var.d, ft3.a(new bf3((Object) t9Var2, (byte) 4)), 0 == true ? 1 : 0, (byte) 2));
        u73Var.e = a;
        egi egiVar = new egi((byte) 26);
        t9 t9Var3 = u73Var.b;
        wa7 wa7Var = new wa7((Object) t9Var3, (Object) a, (Object) egiVar, (byte) 13);
        m59 m59Var = u73Var.a;
        m59 m59Var2 = u73Var.c;
        u73Var.f = ft3.a(new wa7((Object) new un2(m59Var, m59Var2, wa7Var, a, a, (byte) 4), (Object) new ts2(t9Var3, m59Var2, a, wa7Var, m59Var, a, a), (Object) new fha(m59Var, a, wa7Var, a, (byte) 23), (byte) 21));
        return u73Var;
    }
}
