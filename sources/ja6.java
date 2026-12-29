// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ja6 extends z96 {
    public rc4 a;
    public y96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final iab h;

    public ja6(ha6 ha6Var) {
        new AtomicReference(null);
        this.a = new rc4();
        y96 y96Var = y96.b;
        this.b = y96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ha6Var);
        this.h = new iab(y96Var);
    }

    @Override // z96
    public final void a(ga6 ga6Var) {
        ea6 te3Var;
        Object obj;
        ha6 ha6Var;
        d("addObserver");
        y96 y96Var = this.b;
        y96 y96Var2 = y96.a;
        if (y96Var != y96Var2) {
            y96Var2 = y96.b;
        }
        ia6 ia6Var = new ia6();
        HashMap hashMap = ka6.a;
        boolean z = ga6Var instanceof ea6;
        boolean z2 = ga6Var instanceof e14;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            te3Var = new te3((e14) ga6Var, (ea6) ga6Var, r6);
        } else if (z2) {
            te3Var = new te3((e14) ga6Var, obj2, r6);
        } else if (z) {
            te3Var = (ea6) ga6Var;
        } else {
            Class<?> cls = ga6Var.getClass();
            if (ka6.b(cls) == 2) {
                Object obj3 = ka6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    ka6.a((Constructor) list.get(0), ga6Var);
                    throw null;
                }
                int size = list.size();
                yz4[] yz4VarArr = new yz4[size];
                if (size > 0) {
                    ka6.a((Constructor) list.get(0), ga6Var);
                    throw null;
                }
                te3Var = new zf9(yz4VarArr, b);
            } else {
                te3Var = new te3(ga6Var);
            }
        }
        ia6Var.b = te3Var;
        ia6Var.a = y96Var2;
        rc4 rc4Var = this.a;
        h2a c = rc4Var.c(ga6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = rc4Var.e;
            h2a h2aVar = new h2a(ga6Var, ia6Var);
            rc4Var.d++;
            h2a h2aVar2 = rc4Var.b;
            if (h2aVar2 == null) {
                rc4Var.a = h2aVar;
                rc4Var.b = h2aVar;
            } else {
                h2aVar2.c = h2aVar;
                h2aVar.d = h2aVar2;
                rc4Var.b = h2aVar;
            }
            hashMap2.put(ga6Var, h2aVar);
            obj = null;
        }
        if (((ia6) obj) != null || (ha6Var = (ha6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        y96 c2 = c(ga6Var);
        this.d++;
        while (ia6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(ga6Var)) {
            y96 y96Var3 = ia6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(y96Var3);
            v96 v96Var = x96.Companion;
            y96 y96Var4 = ia6Var.a;
            v96Var.getClass();
            y96Var4.getClass();
            int ordinal = y96Var4.ordinal();
            x96 x96Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : x96.ON_RESUME : x96.ON_START : x96.ON_CREATE;
            if (x96Var == null) {
                wa5.p(ia6Var.a, "no event up from ");
                return;
            } else {
                ia6Var.a(ha6Var, x96Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(ga6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // z96
    public final void b(ga6 ga6Var) {
        ga6Var.getClass();
        d("removeObserver");
        this.a.g(ga6Var);
    }

    public final y96 c(ga6 ga6Var) {
        HashMap hashMap = this.a.e;
        h2a h2aVar = hashMap.containsKey(ga6Var) ? ((h2a) hashMap.get(ga6Var)).d : null;
        y96 y96Var = h2aVar != null ? ((ia6) h2aVar.b).a : null;
        ArrayList arrayList = this.g;
        y96 y96Var2 = arrayList.isEmpty() ? null : (y96) h50.g(1, arrayList);
        y96 y96Var3 = this.b;
        if (y96Var == null || y96Var.compareTo(y96Var3) >= 0) {
            y96Var = y96Var3;
        }
        return (y96Var2 == null || y96Var2.compareTo(y96Var) >= 0) ? y96Var : y96Var2;
    }

    public final void d(String str) {
        jt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(zt6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(x96 x96Var) {
        x96Var.getClass();
        d("handleLifecycleEvent");
        f(x96Var.a());
    }

    public final void f(y96 y96Var) {
        y96 y96Var2 = this.b;
        if (y96Var2 != y96Var) {
            y96 y96Var3 = y96.b;
            y96 y96Var4 = y96.a;
            if (y96Var2 == y96Var3 && y96Var == y96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(y96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = y96Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == y96Var4) {
                this.a = new rc4();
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
        ha6 ha6Var = (ha6) this.c.get();
        if (ha6Var == null) {
            rfe.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            rc4 rc4Var = this.a;
            if (rc4Var.d == 0) {
                break;
            }
            h2a h2aVar = rc4Var.a;
            h2aVar.getClass();
            y96 y96Var = ((ia6) h2aVar.b).a;
            h2a h2aVar2 = this.a.b;
            h2aVar2.getClass();
            y96 y96Var2 = ((ia6) h2aVar2.b).a;
            if (y96Var == y96Var2 && this.b == y96Var2) {
                break;
            }
            this.f = false;
            y96 y96Var3 = this.b;
            h2a h2aVar3 = this.a.a;
            h2aVar3.getClass();
            int compareTo = y96Var3.compareTo(((ia6) h2aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                rc4 rc4Var2 = this.a;
                g2a g2aVar = new g2a(rc4Var2.b, rc4Var2.a, (byte) 1);
                rc4Var2.c.put(g2aVar, Boolean.FALSE);
                while (g2aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) g2aVar.next();
                    entry.getClass();
                    ga6 ga6Var = (ga6) entry.getKey();
                    ia6 ia6Var = (ia6) entry.getValue();
                    while (ia6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(ga6Var)) {
                        v96 v96Var = x96.Companion;
                        y96 y96Var4 = ia6Var.a;
                        v96Var.getClass();
                        y96Var4.getClass();
                        int ordinal = y96Var4.ordinal();
                        x96 x96Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : x96.ON_PAUSE : x96.ON_STOP : x96.ON_DESTROY;
                        if (x96Var == null) {
                            wa5.p(ia6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(x96Var.a());
                            ia6Var.a(ha6Var, x96Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            h2a h2aVar4 = this.a.b;
            if (!this.f && h2aVar4 != null && this.b.compareTo(((ia6) h2aVar4.b).a) > 0) {
                rc4 rc4Var3 = this.a;
                i2a i2aVar = new i2a(rc4Var3);
                rc4Var3.c.put(i2aVar, Boolean.FALSE);
                while (i2aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) i2aVar.next();
                    ga6 ga6Var2 = (ga6) entry2.getKey();
                    ia6 ia6Var2 = (ia6) entry2.getValue();
                    while (ia6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(ga6Var2)) {
                        arrayList.add(ia6Var2.a);
                        v96 v96Var2 = x96.Companion;
                        y96 y96Var5 = ia6Var2.a;
                        v96Var2.getClass();
                        y96Var5.getClass();
                        int ordinal2 = y96Var5.ordinal();
                        x96 x96Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : x96.ON_RESUME : x96.ON_START : x96.ON_CREATE;
                        if (x96Var2 == null) {
                            wa5.p(ia6Var2.a, "no event up from ");
                            return;
                        } else {
                            ia6Var2.a(ha6Var, x96Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
