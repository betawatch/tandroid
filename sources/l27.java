// default package

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class l27 {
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

    public l27(w55 w55Var, n27 n27Var, f27 f27Var, int i, n27 n27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(w55Var);
        this.g = n27Var;
        this.e = f27Var;
        this.b = i;
        this.f = w55Var.d;
        this.h = n27Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        w55Var.a.postDelayed(new k27(this, (byte) 1), 15000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                f27 f27Var = (f27) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (f27Var != null) {
                        f27Var.h(0);
                        f27Var.d();
                        break;
                    }
                }
                break;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                eg9 eg9Var = (eg9) obj;
                eg9Var.setVerticalScrollBarEnabled(true);
                eg9Var.W1 = false;
                jg9 adapter = eg9Var.getAdapter();
                if (adapter instanceof gf9) {
                    ((gf9) adapter).E();
                }
                this.g = null;
                int childCount = eg9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = eg9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof zq5) {
                        ((zq5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    public final void b() {
        jb1 jb1Var;
        n27 n27Var = (n27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        p27.b();
        if (this.c || this.d) {
            return;
        }
        w55 w55Var = (w55) weakReference.get();
        if (w55Var == null || w55Var.g != this || ((jb1Var = (jb1) this.k) != null && jb1Var.isCancelled())) {
            a();
            return;
        }
        this.c = true;
        w55Var.g = null;
        w55 w55Var2 = (w55) weakReference.get();
        if (w55Var2 != null) {
            HashMap hashMap = w55Var2.b;
            if (w55Var2.d == n27Var) {
                Message obtainMessage = w55Var2.a.obtainMessage(sv7.l4, n27Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                f27 f27Var = w55Var2.e;
                if (f27Var != null) {
                    f27Var.h(i);
                    w55Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (f27 f27Var2 : hashMap.values()) {
                        f27Var2.h(i);
                        f27Var2.d();
                    }
                    hashMap.clear();
                }
                w55Var2.e = null;
            }
        }
        w55 w55Var3 = (w55) weakReference.get();
        if (w55Var3 != null) {
            n27 n27Var2 = (n27) this.g;
            w55Var3.d = n27Var2;
            w55Var3.e = (f27) this.e;
            n27 n27Var3 = (n27) this.h;
            t55 t55Var = w55Var3.a;
            if (n27Var3 == null) {
                Message obtainMessage2 = t55Var.obtainMessage(sv7.k4, new h68(n27Var, n27Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = t55Var.obtainMessage(sv7.m4, new h68(n27Var3, n27Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            w55Var3.b.clear();
            w55Var3.g();
            w55Var3.l();
            ArrayList arrayList = (ArrayList) this.i;
            if (arrayList != null) {
                w55Var3.d.n(arrayList);
            }
        }
    }

    public final void c(int i, int i2, boolean z) {
        d(i, i2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, int i2, boolean z, boolean z2) {
        jg9 jg9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        ob6 ob6Var = (ob6) this.f;
        eg9 eg9Var = (eg9) this.e;
        if (eg9Var.W1) {
            return;
        }
        if (eg9Var.getItemAnimator() != null) {
            if (z2) {
                og9 itemAnimator = eg9Var.getItemAnimator();
                ef9 ef9Var = new ef9(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(ef9Var);
                    return;
                }
                d(i, i2, z, false);
            } else if (eg9Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            ob6Var.h1(i, i2, z);
            return;
        }
        int childCount = eg9Var.getChildCount();
        if (childCount == 0 || eg9Var.getVisibility() != 0 || !mj7.e1().getBoolean("view_animations", true)) {
            ob6Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        eg9Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        jg9 adapter = eg9Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = eg9Var.getChildAt(i3);
            arrayList.add(childAt);
            ob6Var.getClass();
            sparseArray.put(qg9.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                jg9Var = adapter;
            } else {
                if (this.c) {
                    int b = ((rg9) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        jg9Var = adapter;
                        i3++;
                        adapter = jg9Var;
                    } else {
                        jg9Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    jg9Var = adapter;
                    j = ((rg9) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof zq5) {
                ((zq5) childAt).b(true, true);
            }
            i3++;
            adapter = jg9Var;
        }
        jg9 jg9Var2 = adapter;
        eg9Var.H0();
        eg9Var.t0();
        la laVar = eg9Var.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        yj2 yj2Var = eg9Var.b;
        jg9 jg9Var3 = eg9Var.x;
        yj2Var.e(jg9Var3, jg9Var3);
        eg9Var.v0.f = true;
        eg9Var.e.f0();
        yj2Var.m();
        gf9 gf9Var = jg9Var2 instanceof gf9 ? (gf9) jg9Var2 : null;
        ob6Var.h1(i, i2, z);
        if (jg9Var2 != null) {
            jg9Var2.f();
        }
        eg9Var.H0();
        eg9Var.setVerticalScrollBarEnabled(false);
        u8f u8fVar = (u8f) this.i;
        if (u8fVar != null) {
            u8fVar.c();
        }
        eg9Var.W1 = true;
        if (gf9Var != null) {
            gf9Var.c = true;
            gf9Var.d = false;
            gf9Var.e.clear();
            gf9Var.f.clear();
        }
        eg9Var.addOnLayoutChangeListener(new ff9(this, jg9Var2, arrayList, z3, gf9Var));
    }

    public void e(int i) {
        this.b = i;
    }

    public l27(eg9 eg9Var, ob6 ob6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = eg9Var;
        this.f = ob6Var;
    }
}
