// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class da5 {
    public static ua5 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public z95 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public v22 p;
    public hs q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final v95 b = new v95(this);
    public final ArrayList c = new ArrayList();
    public final pa5 d = new pa5(oa5.c, new oa5(true, 48.0f));
    public final RectF e = new RectF();
    public final cp9 n = new cp9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final na5 D = new na5();
    public final na5 E = new na5();
    public final na5 F = new na5();
    public final ArrayList G = new ArrayList();

    public static ua5 f() {
        boolean e = gl6.e(256);
        boolean e2 = gl6.e(262144);
        ua5 ua5Var = H;
        if (ua5Var != null && ua5Var.a == e && ua5Var.b == e2) {
            return ua5Var;
        }
        ua5 ua5Var2 = new ua5(e, e2);
        H = ua5Var2;
        I++;
        return ua5Var2;
    }

    public final void a(jx3 jx3Var) {
        this.o.add(jx3Var);
    }

    public final void b(pn9 pn9Var) {
        if (pn9Var == null) {
            return;
        }
        this.n.add(pn9Var);
        byte b = 1;
        pn9Var.H2.b.add(new vz3(this, b));
        pn9Var.j(new v82(this, b));
        pn9Var.l(new ss2(this, (byte) 17));
    }

    public final void c(qne qneVar) {
        if (qneVar != null) {
            u95 u95Var = new u95(this);
            ArrayList arrayList = qneVar.V;
            if (arrayList.contains(u95Var)) {
                return;
            }
            arrayList.add(u95Var);
        }
    }

    public final ab5 d(aa5 aa5Var) {
        ab5 ab5Var = new ab5();
        this.G.add(new ba5(ab5Var, aa5Var));
        ab5Var.a(aa5Var.h());
        return ab5Var;
    }

    public final na5 e() {
        na5 na5Var = this.F;
        na5 na5Var2 = this.E;
        if (na5Var == na5Var2) {
            na5Var.getClass();
            return na5Var;
        }
        na5Var.b = 0;
        int i = na5Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) na5Var2.a.get(i2);
            na5Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return na5Var;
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
        pme a;
        rme rmeVar;
        View view2 = this.m;
        if (view2 != view) {
            v95 v95Var = this.b;
            if (view2 != null && (rmeVar = (rme) view2.getTag(R.id.tag_view_on_post_draw_state)) != null) {
                ArrayList arrayList = rmeVar.a;
                if (arrayList.remove(v95Var)) {
                    pme pmeVar = rmeVar.b;
                    if (pmeVar != null) {
                        ((cp9) pmeVar.a.c).remove(v95Var);
                    }
                    if (arrayList.isEmpty()) {
                        rmeVar.b = null;
                        view2.removeOnAttachStateChangeListener(rmeVar.c);
                        view2.setTag(R.id.tag_view_on_post_draw_state, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    no6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                rme rmeVar2 = (rme) view.getTag(R.id.tag_view_on_post_draw_state);
                if (rmeVar2 == null) {
                    rmeVar2 = new rme();
                    view.setTag(R.id.tag_view_on_post_draw_state, rmeVar2);
                    view.addOnAttachStateChangeListener(rmeVar2.c);
                }
                ArrayList arrayList2 = rmeVar2.a;
                if (!arrayList2.contains(v95Var)) {
                    arrayList2.add(v95Var);
                    if (view.isAttachedToWindow() && (a = j9h.a(view, rmeVar2)) != null) {
                        ((cp9) a.a.c).add(v95Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
