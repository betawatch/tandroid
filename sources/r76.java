// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r76 extends h76 {
    public ya4 a;
    public g76 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final q7b h;

    public r76(p76 p76Var) {
        new AtomicReference(null);
        this.a = new ya4();
        g76 g76Var = g76.b;
        this.b = g76Var;
        this.g = new ArrayList();
        this.c = new WeakReference(p76Var);
        this.h = new q7b(g76Var);
    }

    @Override // h76
    public final void a(o76 o76Var) {
        m76 ae3Var;
        Object obj;
        p76 p76Var;
        d("addObserver");
        g76 g76Var = this.b;
        g76 g76Var2 = g76.a;
        if (g76Var != g76Var2) {
            g76Var2 = g76.b;
        }
        q76 q76Var = new q76();
        HashMap hashMap = s76.a;
        boolean z = o76Var instanceof m76;
        boolean z2 = o76Var instanceof mz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            ae3Var = new ae3((mz3) o76Var, (m76) o76Var, r6);
        } else if (z2) {
            ae3Var = new ae3((mz3) o76Var, obj2, r6);
        } else if (z) {
            ae3Var = (m76) o76Var;
        } else {
            Class<?> cls = o76Var.getClass();
            if (s76.b(cls) == 2) {
                Object obj3 = s76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    s76.a((Constructor) list.get(0), o76Var);
                    throw null;
                }
                int size = list.size();
                xx4[] xx4VarArr = new xx4[size];
                if (size > 0) {
                    s76.a((Constructor) list.get(0), o76Var);
                    throw null;
                }
                ae3Var = new qc9(xx4VarArr, b);
            } else {
                ae3Var = new ae3(o76Var);
            }
        }
        q76Var.b = ae3Var;
        q76Var.a = g76Var2;
        ya4 ya4Var = this.a;
        cz9 h = ya4Var.h(o76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ya4Var.e;
            cz9 cz9Var = new cz9(o76Var, q76Var);
            ya4Var.d++;
            cz9 cz9Var2 = ya4Var.b;
            if (cz9Var2 == null) {
                ya4Var.a = cz9Var;
                ya4Var.b = cz9Var;
            } else {
                cz9Var2.c = cz9Var;
                cz9Var.d = cz9Var2;
                ya4Var.b = cz9Var;
            }
            hashMap2.put(o76Var, cz9Var);
            obj = null;
        }
        if (((q76) obj) != null || (p76Var = (p76) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        g76 c = c(o76Var);
        this.d++;
        while (q76Var.a.compareTo(c) < 0 && this.a.e.containsKey(o76Var)) {
            g76 g76Var3 = q76Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(g76Var3);
            d76 d76Var = f76.Companion;
            g76 g76Var4 = q76Var.a;
            d76Var.getClass();
            g76Var4.getClass();
            int ordinal = g76Var4.ordinal();
            f76 f76Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : f76.ON_RESUME : f76.ON_START : f76.ON_CREATE;
            if (f76Var == null) {
                ea5.p(q76Var.a, "no event up from ");
                return;
            } else {
                q76Var.a(p76Var, f76Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(o76Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // h76
    public final void b(o76 o76Var) {
        o76Var.getClass();
        d("removeObserver");
        this.a.i(o76Var);
    }

    public final g76 c(o76 o76Var) {
        HashMap hashMap = this.a.e;
        cz9 cz9Var = hashMap.containsKey(o76Var) ? ((cz9) hashMap.get(o76Var)).d : null;
        g76 g76Var = cz9Var != null ? ((q76) cz9Var.b).a : null;
        ArrayList arrayList = this.g;
        g76 g76Var2 = arrayList.isEmpty() ? null : (g76) a10.g(1, arrayList);
        g76 g76Var3 = this.b;
        if (g76Var == null || g76Var.compareTo(g76Var3) >= 0) {
            g76Var = g76Var3;
        }
        return (g76Var2 == null || g76Var2.compareTo(g76Var) >= 0) ? g76Var : g76Var2;
    }

    public final void d(String str) {
        ks.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(wx6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(f76 f76Var) {
        f76Var.getClass();
        d("handleLifecycleEvent");
        f(f76Var.a());
    }

    public final void f(g76 g76Var) {
        g76 g76Var2 = this.b;
        if (g76Var2 != g76Var) {
            g76 g76Var3 = g76.b;
            g76 g76Var4 = g76.a;
            if (g76Var2 == g76Var3 && g76Var == g76Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(g76Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = g76Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == g76Var4) {
                this.a = new ya4();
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
        p76 p76Var = (p76) this.c.get();
        if (p76Var == null) {
            xob.c("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            ya4 ya4Var = this.a;
            if (ya4Var.d == 0) {
                break;
            }
            cz9 cz9Var = ya4Var.a;
            cz9Var.getClass();
            g76 g76Var = ((q76) cz9Var.b).a;
            cz9 cz9Var2 = this.a.b;
            cz9Var2.getClass();
            g76 g76Var2 = ((q76) cz9Var2.b).a;
            if (g76Var == g76Var2 && this.b == g76Var2) {
                break;
            }
            this.f = false;
            g76 g76Var3 = this.b;
            cz9 cz9Var3 = this.a.a;
            cz9Var3.getClass();
            int compareTo = g76Var3.compareTo(((q76) cz9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                ya4 ya4Var2 = this.a;
                bz9 bz9Var = new bz9(ya4Var2.b, ya4Var2.a, (byte) 1);
                ya4Var2.c.put(bz9Var, Boolean.FALSE);
                while (bz9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) bz9Var.next();
                    entry.getClass();
                    o76 o76Var = (o76) entry.getKey();
                    q76 q76Var = (q76) entry.getValue();
                    while (q76Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(o76Var)) {
                        d76 d76Var = f76.Companion;
                        g76 g76Var4 = q76Var.a;
                        d76Var.getClass();
                        g76Var4.getClass();
                        int ordinal = g76Var4.ordinal();
                        f76 f76Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : f76.ON_PAUSE : f76.ON_STOP : f76.ON_DESTROY;
                        if (f76Var == null) {
                            ea5.p(q76Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(f76Var.a());
                            q76Var.a(p76Var, f76Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            cz9 cz9Var4 = this.a.b;
            if (!this.f && cz9Var4 != null && this.b.compareTo(((q76) cz9Var4.b).a) > 0) {
                ya4 ya4Var3 = this.a;
                dz9 dz9Var = new dz9(ya4Var3);
                ya4Var3.c.put(dz9Var, Boolean.FALSE);
                while (dz9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) dz9Var.next();
                    o76 o76Var2 = (o76) entry2.getKey();
                    q76 q76Var2 = (q76) entry2.getValue();
                    while (q76Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(o76Var2)) {
                        arrayList.add(q76Var2.a);
                        d76 d76Var2 = f76.Companion;
                        g76 g76Var5 = q76Var2.a;
                        d76Var2.getClass();
                        g76Var5.getClass();
                        int ordinal2 = g76Var5.ordinal();
                        f76 f76Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : f76.ON_RESUME : f76.ON_START : f76.ON_CREATE;
                        if (f76Var2 == null) {
                            ea5.p(q76Var2.a, "no event up from ");
                            return;
                        } else {
                            q76Var2.a(p76Var, f76Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
