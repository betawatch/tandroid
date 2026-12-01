// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n66 extends d66 {
    public fa4 a;
    public c66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final i5b h;

    public n66(l66 l66Var) {
        new AtomicReference(null);
        this.a = new fa4();
        c66 c66Var = c66.b;
        this.b = c66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(l66Var);
        this.h = new i5b(c66Var);
    }

    @Override // d66
    public final void a(k66 k66Var) {
        i66 hd3Var;
        Object obj;
        l66 l66Var;
        d("addObserver");
        c66 c66Var = this.b;
        c66 c66Var2 = c66.a;
        if (c66Var != c66Var2) {
            c66Var2 = c66.b;
        }
        m66 m66Var = new m66();
        HashMap hashMap = o66.a;
        boolean z = k66Var instanceof i66;
        boolean z2 = k66Var instanceof ry3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            hd3Var = new hd3((ry3) k66Var, (i66) k66Var, r6);
        } else if (z2) {
            hd3Var = new hd3((ry3) k66Var, obj2, r6);
        } else if (z) {
            hd3Var = (i66) k66Var;
        } else {
            Class<?> cls = k66Var.getClass();
            if (o66.b(cls) == 2) {
                Object obj3 = o66.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    o66.a((Constructor) list.get(0), k66Var);
                    throw null;
                }
                int size = list.size();
                uw4[] uw4VarArr = new uw4[size];
                if (size > 0) {
                    o66.a((Constructor) list.get(0), k66Var);
                    throw null;
                }
                hd3Var = new pa9(uw4VarArr, b);
            } else {
                hd3Var = new hd3(k66Var);
            }
        }
        m66Var.b = hd3Var;
        m66Var.a = c66Var2;
        fa4 fa4Var = this.a;
        ex9 h = fa4Var.h(k66Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = fa4Var.e;
            ex9 ex9Var = new ex9(k66Var, m66Var);
            fa4Var.d++;
            ex9 ex9Var2 = fa4Var.b;
            if (ex9Var2 == null) {
                fa4Var.a = ex9Var;
                fa4Var.b = ex9Var;
            } else {
                ex9Var2.c = ex9Var;
                ex9Var.d = ex9Var2;
                fa4Var.b = ex9Var;
            }
            hashMap2.put(k66Var, ex9Var);
            obj = null;
        }
        if (((m66) obj) != null || (l66Var = (l66) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        c66 c = c(k66Var);
        this.d++;
        while (m66Var.a.compareTo(c) < 0 && this.a.e.containsKey(k66Var)) {
            c66 c66Var3 = m66Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(c66Var3);
            z56 z56Var = b66.Companion;
            c66 c66Var4 = m66Var.a;
            z56Var.getClass();
            c66Var4.getClass();
            int ordinal = c66Var4.ordinal();
            b66 b66Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : b66.ON_RESUME : b66.ON_START : b66.ON_CREATE;
            if (b66Var == null) {
                b95.n(m66Var.a, "no event up from ");
                return;
            } else {
                m66Var.a(l66Var, b66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(k66Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // d66
    public final void b(k66 k66Var) {
        k66Var.getClass();
        d("removeObserver");
        this.a.i(k66Var);
    }

    public final c66 c(k66 k66Var) {
        HashMap hashMap = this.a.e;
        ex9 ex9Var = hashMap.containsKey(k66Var) ? ((ex9) hashMap.get(k66Var)).d : null;
        c66 c66Var = ex9Var != null ? ((m66) ex9Var.b).a : null;
        ArrayList arrayList = this.g;
        c66 c66Var2 = arrayList.isEmpty() ? null : (c66) m00.g(1, arrayList);
        c66 c66Var3 = this.b;
        if (c66Var == null || c66Var.compareTo(c66Var3) >= 0) {
            c66Var = c66Var3;
        }
        return (c66Var2 == null || c66Var2.compareTo(c66Var) >= 0) ? c66Var : c66Var2;
    }

    public final void d(String str) {
        wr.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(sw6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(b66 b66Var) {
        b66Var.getClass();
        d("handleLifecycleEvent");
        f(b66Var.a());
    }

    public final void f(c66 c66Var) {
        c66 c66Var2 = this.b;
        if (c66Var2 != c66Var) {
            c66 c66Var3 = c66.b;
            c66 c66Var4 = c66.a;
            if (c66Var2 == c66Var3 && c66Var == c66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(c66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = c66Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == c66Var4) {
                this.a = new fa4();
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
        l66 l66Var = (l66) this.c.get();
        if (l66Var == null) {
            qmb.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            fa4 fa4Var = this.a;
            if (fa4Var.d == 0) {
                break;
            }
            ex9 ex9Var = fa4Var.a;
            ex9Var.getClass();
            c66 c66Var = ((m66) ex9Var.b).a;
            ex9 ex9Var2 = this.a.b;
            ex9Var2.getClass();
            c66 c66Var2 = ((m66) ex9Var2.b).a;
            if (c66Var == c66Var2 && this.b == c66Var2) {
                break;
            }
            this.f = false;
            c66 c66Var3 = this.b;
            ex9 ex9Var3 = this.a.a;
            ex9Var3.getClass();
            int compareTo = c66Var3.compareTo(((m66) ex9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                fa4 fa4Var2 = this.a;
                dx9 dx9Var = new dx9(fa4Var2.b, fa4Var2.a, (byte) 1);
                fa4Var2.c.put(dx9Var, Boolean.FALSE);
                while (dx9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) dx9Var.next();
                    entry.getClass();
                    k66 k66Var = (k66) entry.getKey();
                    m66 m66Var = (m66) entry.getValue();
                    while (m66Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(k66Var)) {
                        z56 z56Var = b66.Companion;
                        c66 c66Var4 = m66Var.a;
                        z56Var.getClass();
                        c66Var4.getClass();
                        int ordinal = c66Var4.ordinal();
                        b66 b66Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : b66.ON_PAUSE : b66.ON_STOP : b66.ON_DESTROY;
                        if (b66Var == null) {
                            b95.n(m66Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(b66Var.a());
                            m66Var.a(l66Var, b66Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            ex9 ex9Var4 = this.a.b;
            if (!this.f && ex9Var4 != null && this.b.compareTo(((m66) ex9Var4.b).a) > 0) {
                fa4 fa4Var3 = this.a;
                fx9 fx9Var = new fx9(fa4Var3);
                fa4Var3.c.put(fx9Var, Boolean.FALSE);
                while (fx9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) fx9Var.next();
                    k66 k66Var2 = (k66) entry2.getKey();
                    m66 m66Var2 = (m66) entry2.getValue();
                    while (m66Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(k66Var2)) {
                        arrayList.add(m66Var2.a);
                        z56 z56Var2 = b66.Companion;
                        c66 c66Var5 = m66Var2.a;
                        z56Var2.getClass();
                        c66Var5.getClass();
                        int ordinal2 = c66Var5.ordinal();
                        b66 b66Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : b66.ON_RESUME : b66.ON_START : b66.ON_CREATE;
                        if (b66Var2 == null) {
                            b95.n(m66Var2.a, "no event up from ");
                            return;
                        } else {
                            m66Var2.a(l66Var, b66Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
