// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q9f {
    public static final da9 n;
    public final Context a;
    public String b;
    public o9f c;
    public final da9 d;
    public final boolean e;
    public final short f;
    public m96 g;
    public final asi h;
    public final ae3 i;
    public final va3 j;
    public final ya3 k;
    public Looper l;
    public final m13 m;

    static {
        Integer valueOf = Integer.valueOf(jq7.J2);
        Integer valueOf2 = Integer.valueOf(jq7.s4);
        sn4 sn4Var = xp5.b;
        Object[] objArr = {0, 90, valueOf, valueOf2};
        s5i.a(4, objArr);
        n = xp5.o(4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
    public q9f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = s9f.u;
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        this.h = new asi((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new va3(new n41(applicationContext));
        this.k = new ya3((byte) 1);
        Looper B = ojf.B();
        this.l = B;
        this.g = new m96(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new m13(context, false);
        }
        this.d = n;
    }

    public final s9f a() {
        wr a;
        o9f o9fVar = this.c;
        if (o9fVar == null) {
            a = new wr();
            a.a = -1;
        } else {
            a = o9fVar.a();
        }
        String str = this.b;
        if (str != null) {
            a.u(str);
        }
        o9f e = a.e();
        this.c = e;
        String str2 = e.b;
        ya3 ya3Var = this.k;
        if (str2 != null) {
            d7i.s(((oq5) ya3Var.b).a(ch7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            d7i.s(((oq5) ya3Var.b).a(ch7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new s9f(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ya3Var, this.l, this.m);
    }
}
