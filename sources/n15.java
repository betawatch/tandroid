// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n15 {
    public static e25 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public j15 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public lz1 p;
    public wr q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final f15 b = new f15(this);
    public final ArrayList c = new ArrayList();
    public final z15 d = new z15(y15.c, new y15(true, 48.0f));
    public final RectF e = new RectF();
    public final l99 n = new l99(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final x15 D = new x15();
    public final x15 E = new x15();
    public final x15 F = new x15();
    public final ArrayList G = new ArrayList();

    public static e25 f() {
        boolean e = a3i.e(256);
        boolean e2 = a3i.e(262144);
        e25 e25Var = H;
        if (e25Var != null && e25Var.a == e && e25Var.b == e2) {
            return e25Var;
        }
        e25 e25Var2 = new e25(e, e2);
        H = e25Var2;
        I++;
        return e25Var2;
    }

    public final void a(kr3 kr3Var) {
        this.o.add(kr3Var);
    }

    public final void b(a89 a89Var) {
        if (a89Var == null) {
            return;
        }
        this.n.add(a89Var);
        byte b = 1;
        a89Var.H2.b.add(new wt3(this, b));
        a89Var.j(new g52(this, b));
        a89Var.l(new un2(this, (byte) 18));
    }

    public final void c(srf srfVar) {
        if (srfVar != null) {
            e15 e15Var = new e15(this);
            ArrayList arrayList = srfVar.V;
            if (arrayList.contains(e15Var)) {
                return;
            }
            arrayList.add(e15Var);
        }
    }

    public final k25 d(k15 k15Var) {
        k25 k25Var = new k25();
        this.G.add(new l15(k25Var, k15Var));
        k25Var.a(k15Var.j());
        return k25Var;
    }

    public final x15 e() {
        x15 x15Var = this.F;
        x15 x15Var2 = this.E;
        if (x15Var == x15Var2) {
            x15Var.getClass();
            return x15Var;
        }
        x15Var.b = 0;
        int i = x15Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) x15Var2.a.get(i2);
            x15Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return x15Var;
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
        sqf a;
        uqf uqfVar;
        View view2 = this.m;
        if (view2 != view) {
            f15 f15Var = this.b;
            if (view2 != null && (uqfVar = (uqf) view2.getTag(R.id.tag_view_on_post_draw_state)) != null) {
                ArrayList arrayList = uqfVar.a;
                if (arrayList.remove(f15Var)) {
                    sqf sqfVar = uqfVar.b;
                    if (sqfVar != null) {
                        ((l99) sqfVar.a.b).remove(f15Var);
                    }
                    if (arrayList.isEmpty()) {
                        uqfVar.b = null;
                        view2.removeOnAttachStateChangeListener(uqfVar.c);
                        view2.setTag(R.id.tag_view_on_post_draw_state, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ld6.l("Cannot add OnPostDrawListener to root view");
                    return;
                }
                uqf uqfVar2 = (uqf) view.getTag(R.id.tag_view_on_post_draw_state);
                if (uqfVar2 == null) {
                    uqfVar2 = new uqf();
                    view.setTag(R.id.tag_view_on_post_draw_state, uqfVar2);
                    view.addOnAttachStateChangeListener(uqfVar2.c);
                }
                ArrayList arrayList2 = uqfVar2.a;
                if (!arrayList2.contains(f15Var)) {
                    arrayList2.add(f15Var);
                    if (view.isAttachedToWindow() && (a = dfi.a(view, uqfVar2)) != null) {
                        ((l99) a.a.b).add(f15Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
