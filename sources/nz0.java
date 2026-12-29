// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class nz0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public l J;
    public qt0 K;
    public boolean L;
    public t0g a;
    public dx0 b;
    public k c;
    public Object d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public float k = Float.MAX_VALUE;
    public boolean l = true;
    public Bitmap m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public wq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            dx0 dx0Var = this.b;
            if (dx0Var != null) {
                dx0Var.destroy();
                this.b = null;
            }
            l lVar = this.J;
            if (lVar != null) {
                lVar.p();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? fj6.M0(2131742237, null) : this.E;
        }
        t0g t0gVar = this.a;
        return t0gVar == null ? "" : t0gVar.g == 6 ? t0gVar.e : faf.r(mk7.w1(t0gVar.a).b2(Long.valueOf(this.a.c)));
    }
}
