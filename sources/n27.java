// default package

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class n27 {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public final Object j;
    public Object k;

    public n27(y55 y55Var, p27 p27Var, h27 h27Var, int i, p27 p27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(y55Var);
        this.g = p27Var;
        this.e = h27Var;
        this.b = i;
        this.f = y55Var.d;
        this.h = p27Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        y55Var.a.postDelayed(new m27(this, (byte) 1), 15000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                h27 h27Var = (h27) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (h27Var != null) {
                        h27Var.h(0);
                        h27Var.d();
                        break;
                    }
                }
                break;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                gg9 gg9Var = (gg9) obj;
                gg9Var.setVerticalScrollBarEnabled(true);
                gg9Var.W1 = false;
                lg9 adapter = gg9Var.getAdapter();
                if (adapter instanceof if9) {
                    ((if9) adapter).E();
                }
                this.g = null;
                int childCount = gg9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = gg9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof br5) {
                        ((br5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    public final void b() {
        jb1 jb1Var;
        p27 p27Var = (p27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        r27.b();
        if (this.c || this.d) {
            return;
        }
        y55 y55Var = (y55) weakReference.get();
        if (y55Var == null || y55Var.g != this || ((jb1Var = (jb1) this.k) != null && jb1Var.isCancelled())) {
            a();
            return;
        }
        this.c = true;
        y55Var.g = null;
        y55 y55Var2 = (y55) weakReference.get();
        if (y55Var2 != null) {
            HashMap hashMap = y55Var2.b;
            if (y55Var2.d == p27Var) {
                Message obtainMessage = y55Var2.a.obtainMessage(uv7.l4, p27Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                h27 h27Var = y55Var2.e;
                if (h27Var != null) {
                    h27Var.h(i);
                    y55Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (h27 h27Var2 : hashMap.values()) {
                        h27Var2.h(i);
                        h27Var2.d();
                    }
                    hashMap.clear();
                }
                y55Var2.e = null;
            }
        }
        y55 y55Var3 = (y55) weakReference.get();
        if (y55Var3 != null) {
            p27 p27Var2 = (p27) this.g;
            y55Var3.d = p27Var2;
            y55Var3.e = (h27) this.e;
            p27 p27Var3 = (p27) this.h;
            v55 v55Var = y55Var3.a;
            if (p27Var3 == null) {
                Message obtainMessage2 = v55Var.obtainMessage(uv7.k4, new j68(p27Var, p27Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = v55Var.obtainMessage(uv7.m4, new j68(p27Var3, p27Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            y55Var3.b.clear();
            y55Var3.g();
            y55Var3.l();
            ArrayList arrayList = (ArrayList) this.i;
            if (arrayList != null) {
                y55Var3.d.n(arrayList);
            }
        }
    }

    public final void c(int i, int i2, boolean z) {
        d(i, i2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, int i2, boolean z, boolean z2) {
        lg9 lg9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        qb6 qb6Var = (qb6) this.f;
        gg9 gg9Var = (gg9) this.e;
        if (gg9Var.W1) {
            return;
        }
        if (gg9Var.getItemAnimator() != null) {
            if (z2) {
                qg9 itemAnimator = gg9Var.getItemAnimator();
                gf9 gf9Var = new gf9(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(gf9Var);
                    return;
                }
                d(i, i2, z, false);
            } else if (gg9Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            qb6Var.h1(i, i2, z);
            return;
        }
        int childCount = gg9Var.getChildCount();
        if (childCount == 0 || gg9Var.getVisibility() != 0 || !oj7.e1().getBoolean("view_animations", true)) {
            qb6Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        gg9Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        lg9 adapter = gg9Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = gg9Var.getChildAt(i3);
            arrayList.add(childAt);
            qb6Var.getClass();
            sparseArray.put(sg9.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                lg9Var = adapter;
            } else {
                if (this.c) {
                    int b = ((tg9) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        lg9Var = adapter;
                        i3++;
                        adapter = lg9Var;
                    } else {
                        lg9Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    lg9Var = adapter;
                    j = ((tg9) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof br5) {
                ((br5) childAt).b(true, true);
            }
            i3++;
            adapter = lg9Var;
        }
        lg9 lg9Var2 = adapter;
        gg9Var.H0();
        gg9Var.t0();
        la laVar = gg9Var.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        yj2 yj2Var = gg9Var.b;
        lg9 lg9Var3 = gg9Var.x;
        yj2Var.e(lg9Var3, lg9Var3);
        gg9Var.v0.f = true;
        gg9Var.e.f0();
        yj2Var.m();
        if9 if9Var = lg9Var2 instanceof if9 ? (if9) lg9Var2 : null;
        qb6Var.h1(i, i2, z);
        if (lg9Var2 != null) {
            lg9Var2.f();
        }
        gg9Var.H0();
        gg9Var.setVerticalScrollBarEnabled(false);
        w8f w8fVar = (w8f) this.i;
        if (w8fVar != null) {
            w8fVar.c();
        }
        gg9Var.W1 = true;
        if (if9Var != null) {
            if9Var.c = true;
            if9Var.d = false;
            if9Var.e.clear();
            if9Var.f.clear();
        }
        gg9Var.addOnLayoutChangeListener(new hf9(this, lg9Var2, arrayList, z3, if9Var));
    }

    public void e(int i) {
        this.b = i;
    }

    public n27(gg9 gg9Var, qb6 qb6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = gg9Var;
        this.f = qb6Var;
    }
}
