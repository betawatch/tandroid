// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a7e {
    public static final tq9 n;
    public final Context a;
    public String b;
    public y6e c;
    public final tq9 d;
    public final boolean e;
    public final short f;
    public el6 g;
    public final ihh h;
    public final pj3 i;
    public final lg3 j;
    public final kb5 k;
    public Looper l;
    public final qa3 m;

    static {
        Integer valueOf = Integer.valueOf(e38.J2);
        Integer valueOf2 = Integer.valueOf(e38.s4);
        vv4 vv4Var = t06.b;
        Object[] objArr = {0, 90, valueOf, valueOf2};
        u2h.a(4, objArr);
        n = t06.o(4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
    public a7e(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = c7e.u;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.h = new ihh((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new lg3(new h61(applicationContext));
        this.k = new kb5((byte) 25);
        Looper B = ghe.B();
        this.l = B;
        this.g = new el6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new qa3(context);
        }
        this.d = n;
    }

    public final c7e a() {
        hs a;
        y6e y6eVar = this.c;
        if (y6eVar == null) {
            a = new hs();
            a.a = -1;
        } else {
            a = y6eVar.a();
        }
        String str = this.b;
        if (str != null) {
            a.t(str);
        }
        y6e e = a.e();
        this.c = e;
        String str2 = e.b;
        kb5 kb5Var = this.k;
        if (str2 != null) {
            i4h.s(((k16) kb5Var.a).a(vt7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            i4h.s(((k16) kb5Var.a).a(vt7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new c7e(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, kb5Var, this.l, this.m);
    }
}
