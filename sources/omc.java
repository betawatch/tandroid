// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class omc {
    public static final zp9 n;
    public final Context a;
    public String b;
    public mmc c;
    public final zp9 d;
    public final boolean e;
    public final short f;
    public il6 g;
    public final twf h;
    public final wj3 i;
    public final rg3 j;
    public final ci3 k;
    public Looper l;
    public final zl0 m;

    static {
        Integer valueOf = Integer.valueOf(v28.J2);
        Integer valueOf2 = Integer.valueOf(v28.s4);
        zv4 zv4Var = x06.b;
        Object[] objArr = {0, 90, valueOf, valueOf2};
        fif.a(4, objArr);
        n = x06.o(4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
    public omc(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = qmc.u;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.h = new twf((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new rg3(new l61(applicationContext));
        this.k = new ci3((byte) 0);
        Looper B = swc.B();
        this.l = B;
        this.g = new il6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new zl0(context, false);
        }
        this.d = n;
    }

    public final qmc a() {
        js a;
        mmc mmcVar = this.c;
        if (mmcVar == null) {
            a = new js();
            a.a = -1;
        } else {
            a = mmcVar.a();
        }
        String str = this.b;
        if (str != null) {
            a.t(str);
        }
        mmc e = a.e();
        this.c = e;
        String str2 = e.b;
        ci3 ci3Var = this.k;
        if (str2 != null) {
            tjf.s(((o16) ci3Var.a).a(lt7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            tjf.s(((o16) ci3Var.a).a(lt7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new qmc(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ci3Var, this.l, this.m);
    }
}
