// default package

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class lp {
    public Object a;
    public Object b;

    public lp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        ik ikVar = (ik) this.a;
        if (ikVar != null) {
            try {
                ((op) this.b).e.unregisterReceiver(ikVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof qlb)) {
            return menuItem;
        }
        qlb qlbVar = (qlb) menuItem;
        lra lraVar = (lra) this.b;
        if (lraVar == null) {
            lraVar = new lra(0);
            this.b = lraVar;
        }
        MenuItem menuItem2 = (MenuItem) lraVar.get(qlbVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        m67 m67Var = new m67((Context) this.a, qlbVar);
        ((lra) this.b).put(qlbVar, m67Var);
        return m67Var;
    }

    public final int g(int i, int i2) {
        int i3 = i(i);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = i(i6);
            i4 += i7;
            if (i4 == i2) {
                i5++;
                i4 = 0;
            } else if (i4 > i2) {
                i5++;
                i4 = i7;
            }
        }
        return i4 + i3 > i2 ? i5 + 1 : i5;
    }

    public int h(int i, int i2) {
        int i3 = i(i);
        if (i3 != i2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i(i5);
                i4 += i6;
                if (i4 == i2) {
                    i4 = 0;
                } else if (i4 > i2) {
                    i4 = i6;
                }
            }
            if (i3 + i4 <= i2) {
                return i4;
            }
        }
        return 0;
    }

    public abstract int i(int i);

    public final void j() {
        ((SparseIntArray) this.a).clear();
    }

    public abstract void k();

    public final void l() {
        c();
        IntentFilter d = d();
        if (d.countActions() == 0) {
            return;
        }
        ik ikVar = (ik) this.a;
        if (ikVar == null) {
            ikVar = new ik(this, (byte) 1);
            this.a = ikVar;
        }
        ((op) this.b).e.registerReceiver(ikVar, d);
    }

    public lp(Context context) {
        this.a = context;
    }

    public lp(op opVar) {
        this.b = opVar;
    }
}
