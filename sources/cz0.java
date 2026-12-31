// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class cz0 {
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
    public ft0 K;
    public boolean L;
    public m8g a;
    public sw0 b;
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
    public yq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            sw0 sw0Var = this.b;
            if (sw0Var != null) {
                sw0Var.destroy();
                this.b = null;
            }
            l lVar = this.J;
            if (lVar != null) {
                lVar.p();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            return TextUtils.isEmpty(this.E) ? rf6.M0(2131742235, null) : this.E;
        }
        m8g m8gVar = this.a;
        return m8gVar == null ? "" : m8gVar.g == 6 ? m8gVar.e : iif.r(gg7.w1(m8gVar.a).b2(Long.valueOf(this.a.c)));
    }
}
