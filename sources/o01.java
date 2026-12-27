// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class o01 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public o J;
    public ou0 K;
    public boolean L;
    public o6f a;
    public cy0 b;
    public m c;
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
    public jr w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            cy0 cy0Var = this.b;
            if (cy0Var != null) {
                cy0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? qo6.M0(2131742272, null) : this.E;
        }
        o6f o6fVar = this.a;
        return o6fVar == null ? "" : o6fVar.g == 6 ? o6fVar.e : zfe.r(kq7.w1(o6fVar.a).b2(Long.valueOf(this.a.c)));
    }
}
