// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cye {
    public static final oh9 n;
    public final Context a;
    public String b;
    public aye c;
    public final oh9 d;
    public final boolean e;
    public final short f;
    public ze6 g;
    public final chi h;
    public final ug3 i;
    public final od3 j;
    public final bf3 k;
    public Looper l;
    public final cl0 m;

    static {
        Integer valueOf = Integer.valueOf(yv7.J2);
        Integer valueOf2 = Integer.valueOf(yv7.s4);
        xr4 xr4Var = dv5.b;
        Object[] objArr = {0, 90, valueOf, valueOf2};
        oth.a(4, objArr);
        n = dv5.o(4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
    public cye(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = eye.u;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.h = new chi((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new od3(new e51(applicationContext));
        this.k = new bf3((byte) 0);
        Looper B = t7f.B();
        this.l = B;
        this.g = new ze6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new cl0(context, false);
        }
        this.d = n;
    }

    public final eye a() {
        ur a;
        aye ayeVar = this.c;
        if (ayeVar == null) {
            a = new ur();
            a.a = -1;
        } else {
            a = ayeVar.a();
        }
        String str = this.b;
        if (str != null) {
            a.t(str);
        }
        aye e = a.e();
        this.c = e;
        String str2 = e.b;
        bf3 bf3Var = this.k;
        if (str2 != null) {
            evh.s(((uv5) bf3Var.b).a(sm7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            evh.s(((uv5) bf3Var.b).a(sm7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new eye(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, bf3Var, this.l, this.m);
    }
}
