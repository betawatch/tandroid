// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class h76 extends x66 {
    public za4 a;
    public w66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final c6b h;

    public h76(f76 f76Var) {
        new AtomicReference(null);
        this.a = new za4();
        w66 w66Var = w66.b;
        this.b = w66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(f76Var);
        this.h = new c6b(w66Var);
    }

    @Override // x66
    public final void a(e76 e76Var) {
        c76 ae3Var;
        Object obj;
        f76 f76Var;
        d("addObserver");
        w66 w66Var = this.b;
        w66 w66Var2 = w66.a;
        if (w66Var != w66Var2) {
            w66Var2 = w66.b;
        }
        g76 g76Var = new g76();
        HashMap hashMap = i76.a;
        boolean z = e76Var instanceof c76;
        boolean z2 = e76Var instanceof kz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            ae3Var = new ae3((kz3) e76Var, (c76) e76Var, r6);
        } else if (z2) {
            ae3Var = new ae3((kz3) e76Var, obj2, r6);
        } else if (z) {
            ae3Var = (c76) e76Var;
        } else {
            Class<?> cls = e76Var.getClass();
            if (i76.b(cls) == 2) {
                Object obj3 = i76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    i76.a((Constructor) list.get(0), e76Var);
                    throw null;
                }
                int size = list.size();
                ox4[] ox4VarArr = new ox4[size];
                if (size > 0) {
                    i76.a((Constructor) list.get(0), e76Var);
                    throw null;
                }
                ae3Var = new ib9(ox4VarArr, b);
            } else {
                ae3Var = new ae3(e76Var);
            }
        }
        g76Var.b = ae3Var;
        g76Var.a = w66Var2;
        za4 za4Var = this.a;
        vx9 h = za4Var.h(e76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = za4Var.e;
            vx9 vx9Var = new vx9(e76Var, g76Var);
            za4Var.d++;
            vx9 vx9Var2 = za4Var.b;
            if (vx9Var2 == null) {
                za4Var.a = vx9Var;
                za4Var.b = vx9Var;
            } else {
                vx9Var2.c = vx9Var;
                vx9Var.d = vx9Var2;
                za4Var.b = vx9Var;
            }
            hashMap2.put(e76Var, vx9Var);
            obj = null;
        }
        if (((g76) obj) != null || (f76Var = (f76) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        w66 c = c(e76Var);
        this.d++;
        while (g76Var.a.compareTo(c) < 0 && this.a.e.containsKey(e76Var)) {
            w66 w66Var3 = g76Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(w66Var3);
            t66 t66Var = v66.Companion;
            w66 w66Var4 = g76Var.a;
            t66Var.getClass();
            w66Var4.getClass();
            int ordinal = w66Var4.ordinal();
            v66 v66Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : v66.ON_RESUME : v66.ON_START : v66.ON_CREATE;
            if (v66Var == null) {
                v95.o(g76Var.a, "no event up from ");
                return;
            } else {
                g76Var.a(f76Var, v66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(e76Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // x66
    public final void b(e76 e76Var) {
        e76Var.getClass();
        d("removeObserver");
        this.a.i(e76Var);
    }

    public final w66 c(e76 e76Var) {
        HashMap hashMap = this.a.e;
        vx9 vx9Var = hashMap.containsKey(e76Var) ? ((vx9) hashMap.get(e76Var)).d : null;
        w66 w66Var = vx9Var != null ? ((g76) vx9Var.b).a : null;
        ArrayList arrayList = this.g;
        w66 w66Var2 = arrayList.isEmpty() ? null : (w66) z00.g(1, arrayList);
        w66 w66Var3 = this.b;
        if (w66Var == null || w66Var.compareTo(w66Var3) >= 0) {
            w66Var = w66Var3;
        }
        return (w66Var2 == null || w66Var2.compareTo(w66Var) >= 0) ? w66Var : w66Var2;
    }

    public final void d(String str) {
        js.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(jg4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(v66 v66Var) {
        v66Var.getClass();
        d("handleLifecycleEvent");
        f(v66Var.a());
    }

    public final void f(w66 w66Var) {
        w66 w66Var2 = this.b;
        if (w66Var2 != w66Var) {
            w66 w66Var3 = w66.b;
            w66 w66Var4 = w66.a;
            if (w66Var2 == w66Var3 && w66Var == w66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(w66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = w66Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == w66Var4) {
                this.a = new za4();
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
        f76 f76Var = (f76) this.c.get();
        if (f76Var == null) {
            knb.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            za4 za4Var = this.a;
            if (za4Var.d == 0) {
                break;
            }
            vx9 vx9Var = za4Var.a;
            vx9Var.getClass();
            w66 w66Var = ((g76) vx9Var.b).a;
            vx9 vx9Var2 = this.a.b;
            vx9Var2.getClass();
            w66 w66Var2 = ((g76) vx9Var2.b).a;
            if (w66Var == w66Var2 && this.b == w66Var2) {
                break;
            }
            this.f = false;
            w66 w66Var3 = this.b;
            vx9 vx9Var3 = this.a.a;
            vx9Var3.getClass();
            int compareTo = w66Var3.compareTo(((g76) vx9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                za4 za4Var2 = this.a;
                ux9 ux9Var = new ux9(za4Var2.b, za4Var2.a, (byte) 1);
                za4Var2.c.put(ux9Var, Boolean.FALSE);
                while (ux9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) ux9Var.next();
                    entry.getClass();
                    e76 e76Var = (e76) entry.getKey();
                    g76 g76Var = (g76) entry.getValue();
                    while (g76Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(e76Var)) {
                        t66 t66Var = v66.Companion;
                        w66 w66Var4 = g76Var.a;
                        t66Var.getClass();
                        w66Var4.getClass();
                        int ordinal = w66Var4.ordinal();
                        v66 v66Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : v66.ON_PAUSE : v66.ON_STOP : v66.ON_DESTROY;
                        if (v66Var == null) {
                            v95.o(g76Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(v66Var.a());
                            g76Var.a(f76Var, v66Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            vx9 vx9Var4 = this.a.b;
            if (!this.f && vx9Var4 != null && this.b.compareTo(((g76) vx9Var4.b).a) > 0) {
                za4 za4Var3 = this.a;
                wx9 wx9Var = new wx9(za4Var3);
                za4Var3.c.put(wx9Var, Boolean.FALSE);
                while (wx9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) wx9Var.next();
                    e76 e76Var2 = (e76) entry2.getKey();
                    g76 g76Var2 = (g76) entry2.getValue();
                    while (g76Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(e76Var2)) {
                        arrayList.add(g76Var2.a);
                        t66 t66Var2 = v66.Companion;
                        w66 w66Var5 = g76Var2.a;
                        t66Var2.getClass();
                        w66Var5.getClass();
                        int ordinal2 = w66Var5.ordinal();
                        v66 v66Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : v66.ON_RESUME : v66.ON_START : v66.ON_CREATE;
                        if (v66Var2 == null) {
                            v95.o(g76Var2.a, "no event up from ");
                            return;
                        } else {
                            g76Var2.a(f76Var, v66Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
