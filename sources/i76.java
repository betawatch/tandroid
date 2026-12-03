// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class i76 extends y66 {
    public za4 a;
    public x66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final c6b h;

    public i76(g76 g76Var) {
        new AtomicReference(null);
        this.a = new za4();
        x66 x66Var = x66.b;
        this.b = x66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(g76Var);
        this.h = new c6b(x66Var);
    }

    @Override // y66
    public final void a(f76 f76Var) {
        d76 be3Var;
        Object obj;
        g76 g76Var;
        d("addObserver");
        x66 x66Var = this.b;
        x66 x66Var2 = x66.a;
        if (x66Var != x66Var2) {
            x66Var2 = x66.b;
        }
        h76 h76Var = new h76();
        HashMap hashMap = j76.a;
        boolean z = f76Var instanceof d76;
        boolean z2 = f76Var instanceof lz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            be3Var = new be3((lz3) f76Var, (d76) f76Var, r6);
        } else if (z2) {
            be3Var = new be3((lz3) f76Var, obj2, r6);
        } else if (z) {
            be3Var = (d76) f76Var;
        } else {
            Class<?> cls = f76Var.getClass();
            if (j76.b(cls) == 2) {
                Object obj3 = j76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    j76.a((Constructor) list.get(0), f76Var);
                    throw null;
                }
                int size = list.size();
                px4[] px4VarArr = new px4[size];
                if (size > 0) {
                    j76.a((Constructor) list.get(0), f76Var);
                    throw null;
                }
                be3Var = new ib9(px4VarArr, b);
            } else {
                be3Var = new be3(f76Var);
            }
        }
        h76Var.b = be3Var;
        h76Var.a = x66Var2;
        za4 za4Var = this.a;
        vx9 h = za4Var.h(f76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = za4Var.e;
            vx9 vx9Var = new vx9(f76Var, h76Var);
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
            hashMap2.put(f76Var, vx9Var);
            obj = null;
        }
        if (((h76) obj) != null || (g76Var = (g76) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        x66 c = c(f76Var);
        this.d++;
        while (h76Var.a.compareTo(c) < 0 && this.a.e.containsKey(f76Var)) {
            x66 x66Var3 = h76Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(x66Var3);
            u66 u66Var = w66.Companion;
            x66 x66Var4 = h76Var.a;
            u66Var.getClass();
            x66Var4.getClass();
            int ordinal = x66Var4.ordinal();
            w66 w66Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : w66.ON_RESUME : w66.ON_START : w66.ON_CREATE;
            if (w66Var == null) {
                w95.p(h76Var.a, "no event up from ");
                return;
            } else {
                h76Var.a(g76Var, w66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(f76Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // y66
    public final void b(f76 f76Var) {
        f76Var.getClass();
        d("removeObserver");
        this.a.i(f76Var);
    }

    public final x66 c(f76 f76Var) {
        HashMap hashMap = this.a.e;
        vx9 vx9Var = hashMap.containsKey(f76Var) ? ((vx9) hashMap.get(f76Var)).d : null;
        x66 x66Var = vx9Var != null ? ((h76) vx9Var.b).a : null;
        ArrayList arrayList = this.g;
        x66 x66Var2 = arrayList.isEmpty() ? null : (x66) a10.g(1, arrayList);
        x66 x66Var3 = this.b;
        if (x66Var == null || x66Var.compareTo(x66Var3) >= 0) {
            x66Var = x66Var3;
        }
        return (x66Var2 == null || x66Var2.compareTo(x66Var) >= 0) ? x66Var : x66Var2;
    }

    public final void d(String str) {
        ks.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(en4.x("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(w66 w66Var) {
        w66Var.getClass();
        d("handleLifecycleEvent");
        f(w66Var.a());
    }

    public final void f(x66 x66Var) {
        x66 x66Var2 = this.b;
        if (x66Var2 != x66Var) {
            x66 x66Var3 = x66.b;
            x66 x66Var4 = x66.a;
            if (x66Var2 == x66Var3 && x66Var == x66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(x66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = x66Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == x66Var4) {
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
        g76 g76Var = (g76) this.c.get();
        if (g76Var == null) {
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
            x66 x66Var = ((h76) vx9Var.b).a;
            vx9 vx9Var2 = this.a.b;
            vx9Var2.getClass();
            x66 x66Var2 = ((h76) vx9Var2.b).a;
            if (x66Var == x66Var2 && this.b == x66Var2) {
                break;
            }
            this.f = false;
            x66 x66Var3 = this.b;
            vx9 vx9Var3 = this.a.a;
            vx9Var3.getClass();
            int compareTo = x66Var3.compareTo(((h76) vx9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                za4 za4Var2 = this.a;
                ux9 ux9Var = new ux9(za4Var2.b, za4Var2.a, (byte) 1);
                za4Var2.c.put(ux9Var, Boolean.FALSE);
                while (ux9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) ux9Var.next();
                    entry.getClass();
                    f76 f76Var = (f76) entry.getKey();
                    h76 h76Var = (h76) entry.getValue();
                    while (h76Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(f76Var)) {
                        u66 u66Var = w66.Companion;
                        x66 x66Var4 = h76Var.a;
                        u66Var.getClass();
                        x66Var4.getClass();
                        int ordinal = x66Var4.ordinal();
                        w66 w66Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : w66.ON_PAUSE : w66.ON_STOP : w66.ON_DESTROY;
                        if (w66Var == null) {
                            w95.p(h76Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(w66Var.a());
                            h76Var.a(g76Var, w66Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            vx9 vx9Var4 = this.a.b;
            if (!this.f && vx9Var4 != null && this.b.compareTo(((h76) vx9Var4.b).a) > 0) {
                za4 za4Var3 = this.a;
                wx9 wx9Var = new wx9(za4Var3);
                za4Var3.c.put(wx9Var, Boolean.FALSE);
                while (wx9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) wx9Var.next();
                    f76 f76Var2 = (f76) entry2.getKey();
                    h76 h76Var2 = (h76) entry2.getValue();
                    while (h76Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(f76Var2)) {
                        arrayList.add(h76Var2.a);
                        u66 u66Var2 = w66.Companion;
                        x66 x66Var5 = h76Var2.a;
                        u66Var2.getClass();
                        x66Var5.getClass();
                        int ordinal2 = x66Var5.ordinal();
                        w66 w66Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : w66.ON_RESUME : w66.ON_START : w66.ON_CREATE;
                        if (w66Var2 == null) {
                            w95.p(h76Var2.a, "no event up from ");
                            return;
                        } else {
                            h76Var2.a(g76Var, w66Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
