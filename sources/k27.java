// default package

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class k27 {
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

    public k27(v55 v55Var, m27 m27Var, e27 e27Var, int i, m27 m27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(v55Var);
        this.g = m27Var;
        this.e = e27Var;
        this.b = i;
        this.f = v55Var.d;
        this.h = m27Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        v55Var.a.postDelayed(new j27(this, (byte) 1), 15000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                e27 e27Var = (e27) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (e27Var != null) {
                        e27Var.h(0);
                        e27Var.d();
                        break;
                    }
                }
                break;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                dg9 dg9Var = (dg9) obj;
                dg9Var.setVerticalScrollBarEnabled(true);
                dg9Var.W1 = false;
                ig9 adapter = dg9Var.getAdapter();
                if (adapter instanceof ff9) {
                    ((ff9) adapter).E();
                }
                this.g = null;
                int childCount = dg9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = dg9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof yq5) {
                        ((yq5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    public final void b() {
        jb1 jb1Var;
        m27 m27Var = (m27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        o27.b();
        if (this.c || this.d) {
            return;
        }
        v55 v55Var = (v55) weakReference.get();
        if (v55Var == null || v55Var.g != this || ((jb1Var = (jb1) this.k) != null && jb1Var.isCancelled())) {
            a();
            return;
        }
        this.c = true;
        v55Var.g = null;
        v55 v55Var2 = (v55) weakReference.get();
        if (v55Var2 != null) {
            HashMap hashMap = v55Var2.b;
            if (v55Var2.d == m27Var) {
                Message obtainMessage = v55Var2.a.obtainMessage(rv7.l4, m27Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                e27 e27Var = v55Var2.e;
                if (e27Var != null) {
                    e27Var.h(i);
                    v55Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (e27 e27Var2 : hashMap.values()) {
                        e27Var2.h(i);
                        e27Var2.d();
                    }
                    hashMap.clear();
                }
                v55Var2.e = null;
            }
        }
        v55 v55Var3 = (v55) weakReference.get();
        if (v55Var3 != null) {
            m27 m27Var2 = (m27) this.g;
            v55Var3.d = m27Var2;
            v55Var3.e = (e27) this.e;
            m27 m27Var3 = (m27) this.h;
            s55 s55Var = v55Var3.a;
            if (m27Var3 == null) {
                Message obtainMessage2 = s55Var.obtainMessage(rv7.k4, new g68(m27Var, m27Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = s55Var.obtainMessage(rv7.m4, new g68(m27Var3, m27Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            v55Var3.b.clear();
            v55Var3.g();
            v55Var3.l();
            ArrayList arrayList = (ArrayList) this.i;
            if (arrayList != null) {
                v55Var3.d.n(arrayList);
            }
        }
    }

    public final void c(int i, int i2, boolean z) {
        d(i, i2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, int i2, boolean z, boolean z2) {
        ig9 ig9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        nb6 nb6Var = (nb6) this.f;
        dg9 dg9Var = (dg9) this.e;
        if (dg9Var.W1) {
            return;
        }
        if (dg9Var.getItemAnimator() != null) {
            if (z2) {
                ng9 itemAnimator = dg9Var.getItemAnimator();
                df9 df9Var = new df9(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(df9Var);
                    return;
                }
                d(i, i2, z, false);
            } else if (dg9Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            nb6Var.h1(i, i2, z);
            return;
        }
        int childCount = dg9Var.getChildCount();
        if (childCount == 0 || dg9Var.getVisibility() != 0 || !lj7.e1().getBoolean("view_animations", true)) {
            nb6Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        dg9Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        ig9 adapter = dg9Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = dg9Var.getChildAt(i3);
            arrayList.add(childAt);
            nb6Var.getClass();
            sparseArray.put(pg9.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                ig9Var = adapter;
            } else {
                if (this.c) {
                    int b = ((qg9) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        ig9Var = adapter;
                        i3++;
                        adapter = ig9Var;
                    } else {
                        ig9Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    ig9Var = adapter;
                    j = ((qg9) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof yq5) {
                ((yq5) childAt).b(true, true);
            }
            i3++;
            adapter = ig9Var;
        }
        ig9 ig9Var2 = adapter;
        dg9Var.H0();
        dg9Var.t0();
        la laVar = dg9Var.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        yj2 yj2Var = dg9Var.b;
        ig9 ig9Var3 = dg9Var.x;
        yj2Var.e(ig9Var3, ig9Var3);
        dg9Var.v0.f = true;
        dg9Var.e.f0();
        yj2Var.m();
        ff9 ff9Var = ig9Var2 instanceof ff9 ? (ff9) ig9Var2 : null;
        nb6Var.h1(i, i2, z);
        if (ig9Var2 != null) {
            ig9Var2.f();
        }
        dg9Var.H0();
        dg9Var.setVerticalScrollBarEnabled(false);
        s8f s8fVar = (s8f) this.i;
        if (s8fVar != null) {
            s8fVar.c();
        }
        dg9Var.W1 = true;
        if (ff9Var != null) {
            ff9Var.c = true;
            ff9Var.d = false;
            ff9Var.e.clear();
            ff9Var.f.clear();
        }
        dg9Var.addOnLayoutChangeListener(new ef9(this, ig9Var2, arrayList, z3, ff9Var));
    }

    public void e(int i) {
        this.b = i;
    }

    public k27(dg9 dg9Var, nb6 nb6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = dg9Var;
        this.f = nb6Var;
    }
}
