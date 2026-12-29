// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class d65 {
    public static u65 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public z55 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public c12 p;
    public ur q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final v55 b = new v55(this);
    public final ArrayList c = new ArrayList();
    public final p65 d = new p65(o65.c, new o65(true, 48.0f));
    public final RectF e = new RectF();
    public final oi9 n = new oi9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final n65 D = new n65();
    public final n65 E = new n65();
    public final n65 F = new n65();
    public final ArrayList G = new ArrayList();

    public static u65 f() {
        boolean e = tuh.e(256);
        boolean e2 = tuh.e(262144);
        u65 u65Var = H;
        if (u65Var != null && u65Var.a == e && u65Var.b == e2) {
            return u65Var;
        }
        u65 u65Var2 = new u65(e, e2);
        H = u65Var2;
        I++;
        return u65Var2;
    }

    public final void a(ju3 ju3Var) {
        this.o.add(ju3Var);
    }

    public final void b(ch9 ch9Var) {
        if (ch9Var == null) {
            return;
        }
        this.n.add(ch9Var);
        byte b = 1;
        ch9Var.H2.b.add(new ww3(this, b));
        ch9Var.j(new x62(this, b));
        ch9Var.l(new fq2(this, (byte) 17));
    }

    public final void c(qjf qjfVar) {
        if (qjfVar != null) {
            u55 u55Var = new u55(this);
            ArrayList arrayList = qjfVar.V;
            if (arrayList.contains(u55Var)) {
                return;
            }
            arrayList.add(u55Var);
        }
    }

    public final a75 d(a65 a65Var) {
        a75 a75Var = new a75();
        this.G.add(new b65(a75Var, a65Var));
        a75Var.a(a65Var.k());
        return a75Var;
    }

    public final n65 e() {
        n65 n65Var = this.F;
        n65 n65Var2 = this.E;
        if (n65Var == n65Var2) {
            n65Var.getClass();
            return n65Var;
        }
        n65Var.b = 0;
        int i = n65Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) n65Var2.a.get(i2);
            n65Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return n65Var;
    }

    public final void g() {
        this.i++;
    }

    public final void h(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.g++;
        this.k += i;
        this.l += i2;
    }

    public final void i(View view) {
        pif a;
        rif rifVar;
        View view2 = this.m;
        if (view2 != view) {
            v55 v55Var = this.b;
            if (view2 != null && (rifVar = (rif) view2.getTag(R.id.tag_view_on_post_draw_state)) != null) {
                ArrayList arrayList = rifVar.a;
                if (arrayList.remove(v55Var)) {
                    pif pifVar = rifVar.b;
                    if (pifVar != null) {
                        ((oi9) pifVar.a.c).remove(v55Var);
                    }
                    if (arrayList.isEmpty()) {
                        rifVar.b = null;
                        view2.removeOnAttachStateChangeListener(rifVar.c);
                        view2.setTag(R.id.tag_view_on_post_draw_state, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ej6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                rif rifVar2 = (rif) view.getTag(R.id.tag_view_on_post_draw_state);
                if (rifVar2 == null) {
                    rifVar2 = new rif();
                    view.setTag(R.id.tag_view_on_post_draw_state, rifVar2);
                    view.addOnAttachStateChangeListener(rifVar2.c);
                }
                ArrayList arrayList2 = rifVar2.a;
                if (!arrayList2.contains(v55Var)) {
                    arrayList2.add(v55Var);
                    if (view.isAttachedToWindow() && (a = m5i.a(view, rifVar2)) != null) {
                        ((oi9) a.a.c).add(v55Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
