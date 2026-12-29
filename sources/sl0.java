// default package

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sl0 implements ku6, v5g {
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
    public static int d(et4 et4Var) {
        String str = et4Var.t;
        if (str == null || !xn7.k(str)) {
            return y69.b(0, 0, 0, 0);
        }
        String str2 = et4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return y69.b(4, 0, 0, 0);
        }
        return y69.b(1, 0, 0, 0);
    }

    @Override // z5g
    public final Object a() {
        return this.a;
    }

    @Override // ku6
    public final lu6 b(qq qqVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            Context context = this.a;
            byte b = 28;
            if (context == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")) {
                return new d5i(b).b(qqVar);
            }
        }
        int h = xn7.h(((et4) qqVar.c).t);
        tgg.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(lbf.M(h)));
        cz czVar = new cz(new bz(h, (byte) 0), new bz(h, (byte) 1));
        czVar.b = true;
        return czVar.b(qqVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v73 c() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        v73 v73Var = new v73();
        v73Var.a = gt3.a(kfg.a);
        t9 t9Var = new t9(context);
        v73Var.b = t9Var;
        v73Var.c = gt3.a(new ey3((Object) t9Var, (Object) new x33(t9Var, (byte) 0), (byte) 19));
        t9 t9Var2 = v73Var.b;
        v73Var.d = new x33(t9Var2, (byte) 1);
        e79 a = gt3.a(new ul9(v73Var.d, gt3.a(new cf3((Object) t9Var2, (byte) 4)), 0 == true ? 1 : 0, (byte) 2));
        v73Var.e = a;
        yji yjiVar = new yji((byte) 26);
        t9 t9Var3 = v73Var.b;
        cc7 cc7Var = new cc7((Object) t9Var3, (Object) a, (Object) yjiVar, (byte) 13);
        e79 e79Var = v73Var.a;
        e79 e79Var2 = v73Var.c;
        v73Var.f = gt3.a(new cc7((Object) new vn2(e79Var, e79Var2, cc7Var, a, a, (byte) 4), (Object) new us2(t9Var3, e79Var2, a, cc7Var, e79Var, a, a), (Object) new zia(e79Var, a, cc7Var, a, (byte) 23), (byte) 21));
        return v73Var;
    }
}
