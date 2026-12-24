// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class oa6 extends ea6 {
    public tb4 a;
    public da6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final ccb h;

    public oa6(ma6 ma6Var) {
        new AtomicReference(null);
        this.a = new tb4();
        da6 da6Var = da6.b;
        this.b = da6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ma6Var);
        this.h = new ccb(da6Var);
    }

    @Override // ea6
    public final void a(la6 la6Var) {
        ja6 se3Var;
        Object obj;
        ma6 ma6Var;
        d("addObserver");
        da6 da6Var = this.b;
        da6 da6Var2 = da6.a;
        if (da6Var != da6Var2) {
            da6Var2 = da6.b;
        }
        na6 na6Var = new na6();
        HashMap hashMap = pa6.a;
        boolean z = la6Var instanceof ja6;
        boolean z2 = la6Var instanceof j04;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            se3Var = new se3((j04) la6Var, (ja6) la6Var, r6);
        } else if (z2) {
            se3Var = new se3((j04) la6Var, obj2, r6);
        } else if (z) {
            se3Var = (ja6) la6Var;
        } else {
            Class<?> cls = la6Var.getClass();
            if (pa6.b(cls) == 2) {
                Object obj3 = pa6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    pa6.a((Constructor) list.get(0), la6Var);
                    throw null;
                }
                int size = list.size();
                cz4[] cz4VarArr = new cz4[size];
                if (size > 0) {
                    pa6.a((Constructor) list.get(0), la6Var);
                    throw null;
                }
                se3Var = new xg9(cz4VarArr, b);
            } else {
                se3Var = new se3(la6Var);
            }
        }
        na6Var.b = se3Var;
        na6Var.a = da6Var2;
        tb4 tb4Var = this.a;
        e3a c = tb4Var.c(la6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = tb4Var.e;
            e3a e3aVar = new e3a(la6Var, na6Var);
            tb4Var.d++;
            e3a e3aVar2 = tb4Var.b;
            if (e3aVar2 == null) {
                tb4Var.a = e3aVar;
                tb4Var.b = e3aVar;
            } else {
                e3aVar2.c = e3aVar;
                e3aVar.d = e3aVar2;
                tb4Var.b = e3aVar;
            }
            hashMap2.put(la6Var, e3aVar);
            obj = null;
        }
        if (((na6) obj) != null || (ma6Var = (ma6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        da6 c2 = c(la6Var);
        this.d++;
        while (na6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(la6Var)) {
            da6 da6Var3 = na6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(da6Var3);
            aa6 aa6Var = ca6.Companion;
            da6 da6Var4 = na6Var.a;
            aa6Var.getClass();
            da6Var4.getClass();
            int ordinal = da6Var4.ordinal();
            ca6 ca6Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : ca6.ON_RESUME : ca6.ON_START : ca6.ON_CREATE;
            if (ca6Var == null) {
                ad5.o(na6Var.a, "no event up from ");
                return;
            } else {
                na6Var.a(ma6Var, ca6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(la6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // ea6
    public final void b(la6 la6Var) {
        la6Var.getClass();
        d("removeObserver");
        this.a.i(la6Var);
    }

    public final da6 c(la6 la6Var) {
        HashMap hashMap = this.a.e;
        e3a e3aVar = hashMap.containsKey(la6Var) ? ((e3a) hashMap.get(la6Var)).d : null;
        da6 da6Var = e3aVar != null ? ((na6) e3aVar.b).a : null;
        ArrayList arrayList = this.g;
        da6 da6Var2 = arrayList.isEmpty() ? null : (da6) o40.h(1, arrayList);
        da6 da6Var3 = this.b;
        if (da6Var == null || da6Var.compareTo(da6Var3) >= 0) {
            da6Var = da6Var3;
        }
        return (da6Var2 == null || da6Var2.compareTo(da6Var) >= 0) ? da6Var : da6Var2;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(ho4.x("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(ca6 ca6Var) {
        ca6Var.getClass();
        d("handleLifecycleEvent");
        f(ca6Var.a());
    }

    public final void f(da6 da6Var) {
        da6 da6Var2 = this.b;
        if (da6Var2 != da6Var) {
            da6 da6Var3 = da6.b;
            da6 da6Var4 = da6.a;
            if (da6Var2 == da6Var3 && da6Var == da6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(da6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = da6Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == da6Var4) {
                this.a = new tb4();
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
        ma6 ma6Var = (ma6) this.c.get();
        if (ma6Var == null) {
            cub.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            tb4 tb4Var = this.a;
            if (tb4Var.d == 0) {
                break;
            }
            e3a e3aVar = tb4Var.a;
            e3aVar.getClass();
            da6 da6Var = ((na6) e3aVar.b).a;
            e3a e3aVar2 = this.a.b;
            e3aVar2.getClass();
            da6 da6Var2 = ((na6) e3aVar2.b).a;
            if (da6Var == da6Var2 && this.b == da6Var2) {
                break;
            }
            this.f = false;
            da6 da6Var3 = this.b;
            e3a e3aVar3 = this.a.a;
            e3aVar3.getClass();
            int compareTo = da6Var3.compareTo(((na6) e3aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                tb4 tb4Var2 = this.a;
                d3a d3aVar = new d3a(tb4Var2.b, tb4Var2.a, (byte) 1);
                tb4Var2.c.put(d3aVar, Boolean.FALSE);
                while (d3aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) d3aVar.next();
                    entry.getClass();
                    la6 la6Var = (la6) entry.getKey();
                    na6 na6Var = (na6) entry.getValue();
                    while (na6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(la6Var)) {
                        aa6 aa6Var = ca6.Companion;
                        da6 da6Var4 = na6Var.a;
                        aa6Var.getClass();
                        da6Var4.getClass();
                        int ordinal = da6Var4.ordinal();
                        ca6 ca6Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : ca6.ON_PAUSE : ca6.ON_STOP : ca6.ON_DESTROY;
                        if (ca6Var == null) {
                            ad5.o(na6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(ca6Var.a());
                            na6Var.a(ma6Var, ca6Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            e3a e3aVar4 = this.a.b;
            if (!this.f && e3aVar4 != null && this.b.compareTo(((na6) e3aVar4.b).a) > 0) {
                tb4 tb4Var3 = this.a;
                f3a f3aVar = new f3a(tb4Var3);
                tb4Var3.c.put(f3aVar, Boolean.FALSE);
                while (f3aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) f3aVar.next();
                    la6 la6Var2 = (la6) entry2.getKey();
                    na6 na6Var2 = (na6) entry2.getValue();
                    while (na6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(la6Var2)) {
                        arrayList.add(na6Var2.a);
                        aa6 aa6Var2 = ca6.Companion;
                        da6 da6Var5 = na6Var2.a;
                        aa6Var2.getClass();
                        da6Var5.getClass();
                        int ordinal2 = da6Var5.ordinal();
                        ca6 ca6Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : ca6.ON_RESUME : ca6.ON_START : ca6.ON_CREATE;
                        if (ca6Var2 == null) {
                            ad5.o(na6Var2.a, "no event up from ");
                            return;
                        } else {
                            na6Var2.a(ma6Var, ca6Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
