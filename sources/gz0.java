// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
    public e8d a;
    public uw0 b;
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
            uw0 uw0Var = this.b;
            if (uw0Var != null) {
                uw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? jh6.M0(2131742403, null) : this.E;
        }
        e8d e8dVar = this.a;
        return e8dVar == null ? "" : e8dVar.g == 6 ? e8dVar.e : rjc.r(li7.s1(e8dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
