// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p56 extends f56 {
    public j94 a;
    public e56 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final e4b h;

    public p56(n56 n56Var) {
        new AtomicReference(null);
        this.a = new j94();
        e56 e56Var = e56.b;
        this.b = e56Var;
        this.g = new ArrayList();
        this.c = new WeakReference(n56Var);
        this.h = new e4b(e56Var);
    }

    @Override // f56
    public final void a(m56 m56Var) {
        k56 nc3Var;
        Object obj;
        n56 n56Var;
        d("addObserver");
        e56 e56Var = this.b;
        e56 e56Var2 = e56.a;
        if (e56Var != e56Var2) {
            e56Var2 = e56.b;
        }
        o56 o56Var = new o56();
        HashMap hashMap = q56.a;
        boolean z = m56Var instanceof k56;
        boolean z2 = m56Var instanceof tx3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            nc3Var = new nc3((tx3) m56Var, (k56) m56Var, r6);
        } else if (z2) {
            nc3Var = new nc3((tx3) m56Var, obj2, r6);
        } else if (z) {
            nc3Var = (k56) m56Var;
        } else {
            Class<?> cls = m56Var.getClass();
            if (q56.b(cls) == 2) {
                Object obj3 = q56.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    q56.a((Constructor) list.get(0), m56Var);
                    throw null;
                }
                int size = list.size();
                xv4[] xv4VarArr = new xv4[size];
                if (size > 0) {
                    q56.a((Constructor) list.get(0), m56Var);
                    throw null;
                }
                nc3Var = new n99(xv4VarArr, b);
            } else {
                nc3Var = new nc3(m56Var);
            }
        }
        o56Var.b = nc3Var;
        o56Var.a = e56Var2;
        j94 j94Var = this.a;
        cw9 h = j94Var.h(m56Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = j94Var.e;
            cw9 cw9Var = new cw9(m56Var, o56Var);
            j94Var.d++;
            cw9 cw9Var2 = j94Var.b;
            if (cw9Var2 == null) {
                j94Var.a = cw9Var;
                j94Var.b = cw9Var;
            } else {
                cw9Var2.c = cw9Var;
                cw9Var.d = cw9Var2;
                j94Var.b = cw9Var;
            }
            hashMap2.put(m56Var, cw9Var);
            obj = null;
        }
        if (((o56) obj) != null || (n56Var = (n56) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        e56 c = c(m56Var);
        this.d++;
        while (o56Var.a.compareTo(c) < 0 && this.a.e.containsKey(m56Var)) {
            e56 e56Var3 = o56Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(e56Var3);
            b56 b56Var = d56.Companion;
            e56 e56Var4 = o56Var.a;
            b56Var.getClass();
            e56Var4.getClass();
            int ordinal = e56Var4.ordinal();
            d56 d56Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : d56.ON_RESUME : d56.ON_START : d56.ON_CREATE;
            if (d56Var == null) {
                d85.n(o56Var.a, "no event up from ");
                return;
            } else {
                o56Var.a(n56Var, d56Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(m56Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // f56
    public final void b(m56 m56Var) {
        m56Var.getClass();
        d("removeObserver");
        this.a.i(m56Var);
    }

    public final e56 c(m56 m56Var) {
        HashMap hashMap = this.a.e;
        cw9 cw9Var = hashMap.containsKey(m56Var) ? ((cw9) hashMap.get(m56Var)).d : null;
        e56 e56Var = cw9Var != null ? ((o56) cw9Var.b).a : null;
        ArrayList arrayList = this.g;
        e56 e56Var2 = arrayList.isEmpty() ? null : (e56) b00.g(1, arrayList);
        e56 e56Var3 = this.b;
        if (e56Var == null || e56Var.compareTo(e56Var3) >= 0) {
            e56Var = e56Var3;
        }
        return (e56Var2 == null || e56Var2.compareTo(e56Var) >= 0) ? e56Var : e56Var2;
    }

    public final void d(String str) {
        xr.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(uv6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(d56 d56Var) {
        d56Var.getClass();
        d("handleLifecycleEvent");
        f(d56Var.a());
    }

    public final void f(e56 e56Var) {
        e56 e56Var2 = this.b;
        if (e56Var2 != e56Var) {
            e56 e56Var3 = e56.b;
            e56 e56Var4 = e56.a;
            if (e56Var2 == e56Var3 && e56Var == e56Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(e56Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = e56Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == e56Var4) {
                this.a = new j94();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.f = false;
        r11.h.d(null, r11.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        n56 n56Var = (n56) this.c.get();
        if (n56Var == null) {
            llb.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            j94 j94Var = this.a;
            if (j94Var.d == 0) {
                break;
            }
            cw9 cw9Var = j94Var.a;
            cw9Var.getClass();
            e56 e56Var = ((o56) cw9Var.b).a;
            cw9 cw9Var2 = this.a.b;
            cw9Var2.getClass();
            e56 e56Var2 = ((o56) cw9Var2.b).a;
            if (e56Var == e56Var2 && this.b == e56Var2) {
                break;
            }
            this.f = false;
            e56 e56Var3 = this.b;
            cw9 cw9Var3 = this.a.a;
            cw9Var3.getClass();
            int compareTo = e56Var3.compareTo(((o56) cw9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                j94 j94Var2 = this.a;
                bw9 bw9Var = new bw9(j94Var2.b, j94Var2.a, (byte) 1);
                j94Var2.c.put(bw9Var, Boolean.FALSE);
                while (bw9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) bw9Var.next();
                    entry.getClass();
                    m56 m56Var = (m56) entry.getKey();
                    o56 o56Var = (o56) entry.getValue();
                    while (o56Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(m56Var)) {
                        b56 b56Var = d56.Companion;
                        e56 e56Var4 = o56Var.a;
                        b56Var.getClass();
                        e56Var4.getClass();
                        int ordinal = e56Var4.ordinal();
                        d56 d56Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : d56.ON_PAUSE : d56.ON_STOP : d56.ON_DESTROY;
                        if (d56Var == null) {
                            d85.n(o56Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(d56Var.a());
                            o56Var.a(n56Var, d56Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            cw9 cw9Var4 = this.a.b;
            if (!this.f && cw9Var4 != null && this.b.compareTo(((o56) cw9Var4.b).a) > 0) {
                j94 j94Var3 = this.a;
                dw9 dw9Var = new dw9(j94Var3);
                j94Var3.c.put(dw9Var, Boolean.FALSE);
                while (dw9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) dw9Var.next();
                    m56 m56Var2 = (m56) entry2.getKey();
                    o56 o56Var2 = (o56) entry2.getValue();
                    while (o56Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(m56Var2)) {
                        arrayList.add(o56Var2.a);
                        b56 b56Var2 = d56.Companion;
                        e56 e56Var5 = o56Var2.a;
                        b56Var2.getClass();
                        e56Var5.getClass();
                        int ordinal2 = e56Var5.ordinal();
                        d56 d56Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : d56.ON_RESUME : d56.ON_START : d56.ON_CREATE;
                        if (d56Var2 == null) {
                            d85.n(o56Var2.a, "no event up from ");
                            return;
                        } else {
                            o56Var2.a(n56Var, d56Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
