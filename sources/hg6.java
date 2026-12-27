// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hg6 extends xf6 {
    public gg4 a;
    public wf6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final tjb h;

    public hg6(fg6 fg6Var) {
        new AtomicReference(null);
        this.a = new gg4();
        wf6 wf6Var = wf6.b;
        this.b = wf6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(fg6Var);
        this.h = new tjb(wf6Var);
    }

    @Override // xf6
    public final void a(eg6 eg6Var) {
        cg6 nh3Var;
        Object obj;
        fg6 fg6Var;
        d("addObserver");
        wf6 wf6Var = this.b;
        wf6 wf6Var2 = wf6.a;
        if (wf6Var != wf6Var2) {
            wf6Var2 = wf6.b;
        }
        gg6 gg6Var = new gg6();
        HashMap hashMap = ig6.a;
        boolean z = eg6Var instanceof cg6;
        boolean z2 = eg6Var instanceof g44;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            nh3Var = new nh3((g44) eg6Var, (cg6) eg6Var, r6);
        } else if (z2) {
            nh3Var = new nh3((g44) eg6Var, obj2, r6);
        } else if (z) {
            nh3Var = (cg6) eg6Var;
        } else {
            Class<?> cls = eg6Var.getClass();
            if (ig6.b(cls) == 2) {
                Object obj3 = ig6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    ig6.a((Constructor) list.get(0), eg6Var);
                    throw null;
                }
                int size = list.size();
                y35[] y35VarArr = new y35[size];
                if (size > 0) {
                    ig6.a((Constructor) list.get(0), eg6Var);
                    throw null;
                }
                nh3Var = new ln9(y35VarArr, b);
            } else {
                nh3Var = new nh3(eg6Var);
            }
        }
        gg6Var.b = nh3Var;
        gg6Var.a = wf6Var2;
        gg4 gg4Var = this.a;
        daa c = gg4Var.c(eg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = gg4Var.e;
            daa daaVar = new daa(eg6Var, gg6Var);
            gg4Var.d++;
            daa daaVar2 = gg4Var.b;
            if (daaVar2 == null) {
                gg4Var.a = daaVar;
                gg4Var.b = daaVar;
            } else {
                daaVar2.c = daaVar;
                daaVar.d = daaVar2;
                gg4Var.b = daaVar;
            }
            hashMap2.put(eg6Var, daaVar);
            obj = null;
        }
        if (((gg6) obj) != null || (fg6Var = (fg6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        wf6 c2 = c(eg6Var);
        this.d++;
        while (gg6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(eg6Var)) {
            wf6 wf6Var3 = gg6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(wf6Var3);
            tf6 tf6Var = vf6.Companion;
            wf6 wf6Var4 = gg6Var.a;
            tf6Var.getClass();
            wf6Var4.getClass();
            int ordinal = wf6Var4.ordinal();
            vf6 vf6Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : vf6.ON_RESUME : vf6.ON_START : vf6.ON_CREATE;
            if (vf6Var == null) {
                ye5.q(gg6Var.a, "no event up from ");
                return;
            } else {
                gg6Var.a(fg6Var, vf6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(eg6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // xf6
    public final void b(eg6 eg6Var) {
        eg6Var.getClass();
        d("removeObserver");
        this.a.g(eg6Var);
    }

    public final wf6 c(eg6 eg6Var) {
        HashMap hashMap = this.a.e;
        daa daaVar = hashMap.containsKey(eg6Var) ? ((daa) hashMap.get(eg6Var)).d : null;
        wf6 wf6Var = daaVar != null ? ((gg6) daaVar.b).a : null;
        ArrayList arrayList = this.g;
        wf6 wf6Var2 = arrayList.isEmpty() ? null : (wf6) w50.g(1, arrayList);
        wf6 wf6Var3 = this.b;
        if (wf6Var == null || wf6Var.compareTo(wf6Var3) >= 0) {
            wf6Var = wf6Var3;
        }
        return (wf6Var2 == null || wf6Var2.compareTo(wf6Var) >= 0) ? wf6Var : wf6Var2;
    }

    public final void d(String str) {
        wt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(qz6.n("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(vf6 vf6Var) {
        vf6Var.getClass();
        d("handleLifecycleEvent");
        f(vf6Var.a());
    }

    public final void f(wf6 wf6Var) {
        wf6 wf6Var2 = this.b;
        if (wf6Var2 != wf6Var) {
            wf6 wf6Var3 = wf6.b;
            wf6 wf6Var4 = wf6.a;
            if (wf6Var2 == wf6Var3 && wf6Var == wf6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(wf6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = wf6Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == wf6Var4) {
                this.a = new gg4();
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
        fg6 fg6Var = (fg6) this.c.get();
        if (fg6Var == null) {
            dld.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            gg4 gg4Var = this.a;
            if (gg4Var.d == 0) {
                break;
            }
            daa daaVar = gg4Var.a;
            daaVar.getClass();
            wf6 wf6Var = ((gg6) daaVar.b).a;
            daa daaVar2 = this.a.b;
            daaVar2.getClass();
            wf6 wf6Var2 = ((gg6) daaVar2.b).a;
            if (wf6Var == wf6Var2 && this.b == wf6Var2) {
                break;
            }
            this.f = false;
            wf6 wf6Var3 = this.b;
            daa daaVar3 = this.a.a;
            daaVar3.getClass();
            int compareTo = wf6Var3.compareTo(((gg6) daaVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                gg4 gg4Var2 = this.a;
                caa caaVar = new caa(gg4Var2.b, gg4Var2.a, (byte) 1);
                gg4Var2.c.put(caaVar, Boolean.FALSE);
                while (caaVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) caaVar.next();
                    entry.getClass();
                    eg6 eg6Var = (eg6) entry.getKey();
                    gg6 gg6Var = (gg6) entry.getValue();
                    while (gg6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(eg6Var)) {
                        tf6 tf6Var = vf6.Companion;
                        wf6 wf6Var4 = gg6Var.a;
                        tf6Var.getClass();
                        wf6Var4.getClass();
                        int ordinal = wf6Var4.ordinal();
                        vf6 vf6Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : vf6.ON_PAUSE : vf6.ON_STOP : vf6.ON_DESTROY;
                        if (vf6Var == null) {
                            ye5.q(gg6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(vf6Var.a());
                            gg6Var.a(fg6Var, vf6Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            daa daaVar4 = this.a.b;
            if (!this.f && daaVar4 != null && this.b.compareTo(((gg6) daaVar4.b).a) > 0) {
                gg4 gg4Var3 = this.a;
                eaa eaaVar = new eaa(gg4Var3);
                gg4Var3.c.put(eaaVar, Boolean.FALSE);
                while (eaaVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) eaaVar.next();
                    eg6 eg6Var2 = (eg6) entry2.getKey();
                    gg6 gg6Var2 = (gg6) entry2.getValue();
                    while (gg6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(eg6Var2)) {
                        arrayList.add(gg6Var2.a);
                        tf6 tf6Var2 = vf6.Companion;
                        wf6 wf6Var5 = gg6Var2.a;
                        tf6Var2.getClass();
                        wf6Var5.getClass();
                        int ordinal2 = wf6Var5.ordinal();
                        vf6 vf6Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : vf6.ON_RESUME : vf6.ON_START : vf6.ON_CREATE;
                        if (vf6Var2 == null) {
                            ye5.q(gg6Var2.a, "no event up from ");
                            return;
                        } else {
                            gg6Var2.a(fg6Var, vf6Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
