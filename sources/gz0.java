// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class gz0 {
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
    public ft0 K;
    public boolean L;
    public n8d a;
    public vw0 b;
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
    public jq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            vw0 vw0Var = this.b;
            if (vw0Var != null) {
                vw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? kh6.M0(2131742417, null) : this.E;
        }
        n8d n8dVar = this.a;
        return n8dVar == null ? "" : n8dVar.g == 6 ? n8dVar.e : bkc.r(xi7.s1(n8dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
