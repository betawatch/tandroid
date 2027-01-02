// default package

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import j$.time.LocalDate;
import j$.time.Period;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ox6 {
    public final /* synthetic */ byte a;
    public int b;
    public boolean c;
    public Object d;
    public boolean e;
    public Object f;
    public final Object g;
    public Object h;
    public Object i;
    public final Object j;
    public Object k;

    public ox6(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        boolean[] zArr = new boolean[2];
        this.i = zArr;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.b = i2;
        if (i2 <= 0) {
            zArr[0] = true;
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            String valueOf = String.valueOf(i2);
            for (int i3 = 0; i3 < valueOf.length(); i3++) {
                int charAt = valueOf.charAt(i3) - '0';
                if (charAt >= 0 && charAt <= 9) {
                    arrayList.add(Integer.valueOf(charAt));
                    hashSet.add(Integer.valueOf(charAt));
                }
            }
            m5c m5cVar = new m5c();
            String[] strArr = gu8.s;
            m5cVar.short_name = "FestiveFontEmoji";
            ut6.e0(i).n0(m5cVar, 0, false, false, new rq6((Object) this, (Object) hashSet, (Object) arrayList, (byte) 8));
        }
        String str = gu8.s[Utilities.b.nextInt(3)];
        m5c m5cVar2 = new m5c();
        m5cVar2.short_name = "EmojiAnimations";
        ut6.e0(i).n0(m5cVar2, 0, false, false, new m55((Object) this, (Object) str, (byte) 26));
    }

    public static ox6 e(int i, x8d x8dVar, ox6 ox6Var) {
        wfb wfbVar;
        if (!a3i.e(2) || !el0.e(x8dVar)) {
            if (ox6Var == null) {
                return null;
            }
            ox6Var.c(false);
            return null;
        }
        int years = (x8dVar == null || (wfbVar = x8dVar.birthday) == null || (wfbVar.flags & 1) == 0) ? 0 : Period.between(LocalDate.of(wfbVar.year, wfbVar.month, wfbVar.day), LocalDate.now()).getYears();
        if (ox6Var != null) {
            if (ox6Var.b == years) {
                return ox6Var;
            }
            ox6Var.c(false);
        }
        return new ox6(i, years);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        switch (this.a) {
            case 0:
                hx6 hx6Var = (hx6) this.f;
                if (!this.c && !this.e) {
                    this.e = true;
                    if (hx6Var != null) {
                        hx6Var.h(0);
                        hx6Var.d();
                        break;
                    }
                }
                break;
            default:
                a89 a89Var = (a89) this.f;
                ValueAnimator valueAnimator = (ValueAnimator) this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (!a89Var.Z1) {
                }
                a89Var.setVerticalScrollBarEnabled(true);
                a89Var.Z1 = false;
                d89 adapter = a89Var.getAdapter();
                if (adapter instanceof d79) {
                    ((d79) adapter).E();
                }
                this.h = null;
                int childCount = a89Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = a89Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof am5) {
                        ((am5) childAt).b(false, false);
                    }
                }
                break;
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.j;
        if (this.c || ((ArrayList) this.h).size() < ((ArrayList) this.g).size()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.i;
        int i = 0;
        if (zArr[0] && zArr[1]) {
            this.c = true;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
            arrayList.clear();
        }
    }

    public final void c(boolean z) {
        ArrayList arrayList = (ArrayList) this.g;
        if (!z && !((ArrayList) this.k).isEmpty()) {
            this.e = true;
            return;
        }
        ((ArrayList) this.j).clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ((fu8) arrayList.get(i)).J();
        }
        arrayList.clear();
    }

    public final void d() {
        ra1 ra1Var;
        qx6 qx6Var = (qx6) this.g;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        sx6.b();
        if (this.c || this.e) {
            return;
        }
        x25 x25Var = (x25) weakReference.get();
        if (x25Var == null || x25Var.g != this || ((ra1Var = (ra1) this.k) != null && ra1Var.isCancelled())) {
            a();
            return;
        }
        this.c = true;
        x25Var.g = null;
        x25 x25Var2 = (x25) weakReference.get();
        if (x25Var2 != null) {
            HashMap hashMap = x25Var2.b;
            if (x25Var2.d == qx6Var) {
                Message obtainMessage = x25Var2.a.obtainMessage(jq7.l4, qx6Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                hx6 hx6Var = x25Var2.e;
                if (hx6Var != null) {
                    hx6Var.h(i);
                    x25Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (hx6 hx6Var2 : hashMap.values()) {
                        hx6Var2.h(i);
                        hx6Var2.d();
                    }
                    hashMap.clear();
                }
                x25Var2.e = null;
            }
        }
        x25 x25Var3 = (x25) weakReference.get();
        if (x25Var3 != null) {
            qx6 qx6Var2 = (qx6) this.h;
            x25Var3.d = qx6Var2;
            x25Var3.e = (hx6) this.f;
            qx6 qx6Var3 = (qx6) this.i;
            u25 u25Var = x25Var3.a;
            if (qx6Var3 == null) {
                Message obtainMessage2 = u25Var.obtainMessage(jq7.k4, new f18(qx6Var, qx6Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = u25Var.obtainMessage(jq7.m4, new f18(qx6Var3, qx6Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            x25Var3.b.clear();
            x25Var3.g();
            x25Var3.l();
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList != null) {
                x25Var3.d.n(arrayList);
            }
        }
    }

    public final void f(int i, int i2, boolean z) {
        g(i, i2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i, int i2, boolean z, boolean z2) {
        d89 d89Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        h66 h66Var = (h66) this.g;
        a89 a89Var = (a89) this.f;
        if (a89Var.Z1) {
            return;
        }
        if (a89Var.getItemAnimator() != null) {
            if (z2) {
                i89 itemAnimator = a89Var.getItemAnimator();
                b79 b79Var = new b79(this, i, i2, z);
                if (itemAnimator.k()) {
                    itemAnimator.b.add(b79Var);
                    return;
                }
                g(i, i2, z, false);
            } else if (a89Var.getItemAnimator().k()) {
                return;
            }
        }
        if (this.b == -1) {
            h66Var.h1(i, i2, z);
            return;
        }
        int childCount = a89Var.getChildCount();
        if (childCount == 0 || a89Var.getVisibility() != 0 || !rd7.g1().getBoolean("view_animations", true)) {
            h66Var.h1(i, i2, z);
            return;
        }
        boolean z3 = this.b == 0;
        a89Var.setScrollEnabled(false);
        ArrayList arrayList = new ArrayList();
        sparseArray.clear();
        d89 adapter = a89Var.getAdapter();
        hashMap.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = a89Var.getChildAt(i3);
            arrayList.add(childAt);
            h66Var.getClass();
            sparseArray.put(k89.G(childAt), childAt);
            if (adapter == null || !(adapter.b || this.c)) {
                d89Var = adapter;
            } else {
                if (this.c) {
                    int b = ((l89) childAt.getLayoutParams()).a.b();
                    if (b < 0) {
                        d89Var = adapter;
                        i3++;
                        adapter = d89Var;
                    } else {
                        d89Var = adapter;
                        j = adapter.c(b);
                    }
                } else {
                    d89Var = adapter;
                    j = ((l89) childAt.getLayoutParams()).a.e;
                }
                hashMap.put(Long.valueOf(j), childAt);
            }
            if (childAt instanceof am5) {
                ((am5) childAt).b(true, true);
            }
            i3++;
            adapter = d89Var;
        }
        d89 d89Var2 = adapter;
        a89Var.I0();
        a89Var.u0();
        la laVar = a89Var.d;
        laVar.l((ArrayList) laVar.d);
        laVar.l((ArrayList) laVar.e);
        laVar.b = 0;
        bh2 bh2Var = a89Var.b;
        d89 d89Var3 = a89Var.x;
        bh2Var.e(d89Var3, d89Var3);
        a89Var.y0.f = true;
        a89Var.e.i0();
        bh2Var.m();
        d79 d79Var = d89Var2 instanceof d79 ? (d79) d89Var2 : null;
        h66Var.h1(i, i2, z);
        if (d89Var2 != null) {
            d89Var2.f();
        }
        a89Var.I0();
        a89Var.setVerticalScrollBarEnabled(false);
        x7i x7iVar = (x7i) this.d;
        if (x7iVar != null) {
            x7iVar.c();
        }
        a89Var.Z1 = true;
        if (d79Var != null) {
            d79Var.c = true;
            d79Var.d = false;
            d79Var.e.clear();
            d79Var.f.clear();
        }
        a89Var.addOnLayoutChangeListener(new c79(this, d89Var2, arrayList, z3, d79Var));
    }

    public void h(int i) {
        this.b = i;
    }

    public ox6(a89 a89Var, h66 h66Var) {
        this.a = (byte) 2;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.f = a89Var;
        this.g = h66Var;
    }

    public ox6(x25 x25Var, qx6 qx6Var, hx6 hx6Var, int i, qx6 qx6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.e = false;
        this.j = new WeakReference(x25Var);
        this.h = qx6Var;
        this.f = hx6Var;
        this.b = i;
        this.g = x25Var.d;
        this.i = qx6Var2;
        this.d = arrayList != null ? new ArrayList(arrayList) : null;
        x25Var.a.postDelayed(new nx6(this, (byte) 1), 15000L);
    }
}
