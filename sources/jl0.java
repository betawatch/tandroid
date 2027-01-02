// default package

import android.content.Context;
import android.os.Build;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jl0 implements ho6, yx3 {
    public Context a;

    public jl0(Context context, byte b) {
        switch (b) {
            case 2:
                this.a = context;
                break;
            case 3:
                this.a = context.getApplicationContext();
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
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
    public static int d(wo4 wo4Var) {
        String str = wo4Var.t;
        if (str == null || !ch7.k(str)) {
            return s98.b(0, 0, 0, 0);
        }
        String str2 = wo4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return s98.b(4, 0, 0, 0);
        }
        return s98.b(1, 0, 0, 0);
    }

    @Override // ho6
    public final io6 a(sq sqVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            Context context = this.a;
            byte b = 28;
            if (context == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")) {
                return new qii(b).a(sqVar);
            }
        }
        int h = ch7.h(((wo4) sqVar.c).t);
        dog.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ojf.M(h)));
        xy xyVar = new xy(new wy(h, (byte) 0), new wy(h, (byte) 1));
        xyVar.b = true;
        return xyVar.a(sqVar);
    }

    @Override // yx3
    public final void b(vvh vvhVar) {
        cr2 cr2Var = new cr2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), cr2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new qu2(this, vvhVar, threadPoolExecutor, (byte) 20));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b53 c() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        b53 b53Var = new b53();
        b53Var.a = gq3.a(mmg.a);
        kg4 kg4Var = new kg4(context);
        b53Var.b = kg4Var;
        b53Var.c = gq3.a(new cu3(kg4Var, new f13(kg4Var, (byte) 0), 0 == true ? 1 : 0, (byte) 22));
        kg4 kg4Var2 = b53Var.b;
        b53Var.d = new mq6((Object) kg4Var2, (byte) 24);
        ny8 a = gq3.a(new u38(b53Var.d, gq3.a(new f13(kg4Var2, (byte) 1)), 0 == true ? 1 : 0, (byte) 13));
        b53Var.e = a;
        asi asiVar = new asi((byte) 26);
        kg4 kg4Var3 = b53Var.b;
        lu6 lu6Var = new lu6(kg4Var3, a, asiVar, false, (byte) 18);
        ny8 ny8Var = b53Var.a;
        ny8 ny8Var2 = b53Var.c;
        b53Var.f = gq3.a(new lu6(new ll2(ny8Var, ny8Var2, lu6Var, a, a, (byte) 4), new iq2(kg4Var3, ny8Var2, a, lu6Var, ny8Var, a, a), new f8a(ny8Var, a, lu6Var, a, false), false, (byte) 27));
        return b53Var;
    }
}
