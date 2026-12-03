// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g76 extends w66 {
    public ya4 a;
    public v66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final b6b h;

    public g76(e76 e76Var) {
        new AtomicReference(null);
        this.a = new ya4();
        v66 v66Var = v66.b;
        this.b = v66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(e76Var);
        this.h = new b6b(v66Var);
    }

    @Override // w66
    public final void a(d76 d76Var) {
        b76 ae3Var;
        Object obj;
        e76 e76Var;
        d("addObserver");
        v66 v66Var = this.b;
        v66 v66Var2 = v66.a;
        if (v66Var != v66Var2) {
            v66Var2 = v66.b;
        }
        f76 f76Var = new f76();
        HashMap hashMap = h76.a;
        boolean z = d76Var instanceof b76;
        boolean z2 = d76Var instanceof kz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            ae3Var = new ae3((kz3) d76Var, (b76) d76Var, r6);
        } else if (z2) {
            ae3Var = new ae3((kz3) d76Var, obj2, r6);
        } else if (z) {
            ae3Var = (b76) d76Var;
        } else {
            Class<?> cls = d76Var.getClass();
            if (h76.b(cls) == 2) {
                Object obj3 = h76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    h76.a((Constructor) list.get(0), d76Var);
                    throw null;
                }
                int size = list.size();
                nx4[] nx4VarArr = new nx4[size];
                if (size > 0) {
                    h76.a((Constructor) list.get(0), d76Var);
                    throw null;
                }
                ae3Var = new hb9(nx4VarArr, b);
            } else {
                ae3Var = new ae3(d76Var);
            }
        }
        f76Var.b = ae3Var;
        f76Var.a = v66Var2;
        ya4 ya4Var = this.a;
        ux9 h = ya4Var.h(d76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ya4Var.e;
            ux9 ux9Var = new ux9(d76Var, f76Var);
            ya4Var.d++;
            ux9 ux9Var2 = ya4Var.b;
            if (ux9Var2 == null) {
                ya4Var.a = ux9Var;
                ya4Var.b = ux9Var;
            } else {
                ux9Var2.c = ux9Var;
                ux9Var.d = ux9Var2;
                ya4Var.b = ux9Var;
            }
            hashMap2.put(d76Var, ux9Var);
            obj = null;
        }
        if (((f76) obj) != null || (e76Var = (e76) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        v66 c = c(d76Var);
        this.d++;
        while (f76Var.a.compareTo(c) < 0 && this.a.e.containsKey(d76Var)) {
            v66 v66Var3 = f76Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(v66Var3);
            s66 s66Var = u66.Companion;
            v66 v66Var4 = f76Var.a;
            s66Var.getClass();
            v66Var4.getClass();
            int ordinal = v66Var4.ordinal();
            u66 u66Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : u66.ON_RESUME : u66.ON_START : u66.ON_CREATE;
            if (u66Var == null) {
                u95.o(f76Var.a, "no event up from ");
                return;
            } else {
                f76Var.a(e76Var, u66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(d76Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // w66
    public final void b(d76 d76Var) {
        d76Var.getClass();
        d("removeObserver");
        this.a.i(d76Var);
    }

    public final v66 c(d76 d76Var) {
        HashMap hashMap = this.a.e;
        ux9 ux9Var = hashMap.containsKey(d76Var) ? ((ux9) hashMap.get(d76Var)).d : null;
        v66 v66Var = ux9Var != null ? ((f76) ux9Var.b).a : null;
        ArrayList arrayList = this.g;
        v66 v66Var2 = arrayList.isEmpty() ? null : (v66) z00.g(1, arrayList);
        v66 v66Var3 = this.b;
        if (v66Var == null || v66Var.compareTo(v66Var3) >= 0) {
            v66Var = v66Var3;
        }
        return (v66Var2 == null || v66Var2.compareTo(v66Var) >= 0) ? v66Var : v66Var2;
    }

    public final void d(String str) {
        js.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(ig4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(u66 u66Var) {
        u66Var.getClass();
        d("handleLifecycleEvent");
        f(u66Var.a());
    }

    public final void f(v66 v66Var) {
        v66 v66Var2 = this.b;
        if (v66Var2 != v66Var) {
            v66 v66Var3 = v66.b;
            v66 v66Var4 = v66.a;
            if (v66Var2 == v66Var3 && v66Var == v66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(v66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = v66Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == v66Var4) {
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
        e76 e76Var = (e76) this.c.get();
        if (e76Var == null) {
            jnb.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            ya4 ya4Var = this.a;
            if (ya4Var.d == 0) {
                break;
            }
            ux9 ux9Var = ya4Var.a;
            ux9Var.getClass();
            v66 v66Var = ((f76) ux9Var.b).a;
            ux9 ux9Var2 = this.a.b;
            ux9Var2.getClass();
            v66 v66Var2 = ((f76) ux9Var2.b).a;
            if (v66Var == v66Var2 && this.b == v66Var2) {
                break;
            }
            this.f = false;
            v66 v66Var3 = this.b;
            ux9 ux9Var3 = this.a.a;
            ux9Var3.getClass();
            int compareTo = v66Var3.compareTo(((f76) ux9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                ya4 ya4Var2 = this.a;
                tx9 tx9Var = new tx9(ya4Var2.b, ya4Var2.a, (byte) 1);
                ya4Var2.c.put(tx9Var, Boolean.FALSE);
                while (tx9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) tx9Var.next();
                    entry.getClass();
                    d76 d76Var = (d76) entry.getKey();
                    f76 f76Var = (f76) entry.getValue();
                    while (f76Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(d76Var)) {
                        s66 s66Var = u66.Companion;
                        v66 v66Var4 = f76Var.a;
                        s66Var.getClass();
                        v66Var4.getClass();
                        int ordinal = v66Var4.ordinal();
                        u66 u66Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : u66.ON_PAUSE : u66.ON_STOP : u66.ON_DESTROY;
                        if (u66Var == null) {
                            u95.o(f76Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(u66Var.a());
                            f76Var.a(e76Var, u66Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            ux9 ux9Var4 = this.a.b;
            if (!this.f && ux9Var4 != null && this.b.compareTo(((f76) ux9Var4.b).a) > 0) {
                ya4 ya4Var3 = this.a;
                vx9 vx9Var = new vx9(ya4Var3);
                ya4Var3.c.put(vx9Var, Boolean.FALSE);
                while (vx9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) vx9Var.next();
                    d76 d76Var2 = (d76) entry2.getKey();
                    f76 f76Var2 = (f76) entry2.getValue();
                    while (f76Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(d76Var2)) {
                        arrayList.add(f76Var2.a);
                        s66 s66Var2 = u66.Companion;
                        v66 v66Var5 = f76Var2.a;
                        s66Var2.getClass();
                        v66Var5.getClass();
                        int ordinal2 = v66Var5.ordinal();
                        u66 u66Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : u66.ON_RESUME : u66.ON_START : u66.ON_CREATE;
                        if (u66Var2 == null) {
                            u95.o(f76Var2.a, "no event up from ");
                            return;
                        } else {
                            f76Var2.a(e76Var, u66Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
