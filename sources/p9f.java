// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p9f {
    public static final wd9 n;
    public final Context a;
    public String b;
    public n9f c;
    public final wd9 d;
    public final boolean e;
    public final short f;
    public pb6 g;
    public final hsi h;
    public final ef3 i;
    public final ac3 j;
    public final dig k;
    public Looper l;
    public final ml0 m;

    static {
        Integer valueOf = Integer.valueOf(ws7.J2);
        Integer valueOf2 = Integer.valueOf(ws7.s4);
        mp4 mp4Var = vr5.b;
        Object[] objArr = {0, 90, valueOf, valueOf2};
        q5i.a(4, objArr);
        n = vr5.o(4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
    public p9f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = r9f.u;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.h = new hsi((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new ac3(new t41(applicationContext));
        this.k = new dig((byte) 28);
        Looper B = pjf.B();
        this.l = B;
        this.g = new pb6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new ml0(context, false);
        }
        this.d = n;
    }

    public final r9f a() {
        wr a;
        n9f n9fVar = this.c;
        if (n9fVar == null) {
            a = new wr();
            a.a = -1;
        } else {
            a = n9fVar.a();
        }
        String str = this.b;
        if (str != null) {
            a.t(str);
        }
        n9f e = a.e();
        this.c = e;
        String str2 = e.b;
        dig digVar = this.k;
        if (str2 != null) {
            a7i.s(((ms5) digVar.a).a(rj7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            a7i.s(((ms5) digVar.a).a(rj7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new r9f(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, digVar, this.l, this.m);
    }
}
