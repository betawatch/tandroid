// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o5e {
    public static final up9 n;
    public final Context a;
    public String b;
    public m5e c;
    public final up9 d;
    public final boolean e;
    public final short f;
    public cl6 g;
    public final tfh h;
    public final oj3 i;
    public final kg3 j;
    public final jb5 k;
    public Looper l;
    public final pa3 m;

    static {
        Integer valueOf = Integer.valueOf(q28.J2);
        Integer valueOf2 = Integer.valueOf(q28.s4);
        uv4 uv4Var = r06.b;
        Object[] objArr = {0, 90, valueOf, valueOf2};
        g1h.a(4, objArr);
        n = r06.o(4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
    public o5e(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = q5e.u;
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        this.h = new tfh((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new kg3(new g61(applicationContext));
        this.k = new jb5((byte) 25);
        Looper B = ufe.B();
        this.l = B;
        this.g = new cl6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new pa3(context);
        }
        this.d = n;
    }

    public final q5e a() {
        hs a;
        m5e m5eVar = this.c;
        if (m5eVar == null) {
            a = new hs();
            a.a = -1;
        } else {
            a = m5eVar.a();
        }
        String str = this.b;
        if (str != null) {
            a.t(str);
        }
        m5e e = a.e();
        this.c = e;
        String str2 = e.b;
        jb5 jb5Var = this.k;
        if (str2 != null) {
            v2h.s(((i16) jb5Var.a).a(ht7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            v2h.s(((i16) jb5Var.a).a(ht7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new q5e(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, jb5Var, this.l, this.m);
    }
}
