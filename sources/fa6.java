// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fa6 extends v96 {
    public qc4 a;
    public u96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final p8b h;

    public fa6(da6 da6Var) {
        new AtomicReference(null);
        this.a = new qc4();
        u96 u96Var = u96.b;
        this.b = u96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(da6Var);
        this.h = new p8b(u96Var);
    }

    @Override // v96
    public final void a(ca6 ca6Var) {
        aa6 se3Var;
        Object obj;
        da6 da6Var;
        d("addObserver");
        u96 u96Var = this.b;
        u96 u96Var2 = u96.a;
        if (u96Var != u96Var2) {
            u96Var2 = u96.b;
        }
        ea6 ea6Var = new ea6();
        HashMap hashMap = ga6.a;
        boolean z = ca6Var instanceof aa6;
        boolean z2 = ca6Var instanceof d14;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            se3Var = new se3((d14) ca6Var, (aa6) ca6Var, r6);
        } else if (z2) {
            se3Var = new se3((d14) ca6Var, obj2, r6);
        } else if (z) {
            se3Var = (aa6) ca6Var;
        } else {
            Class<?> cls = ca6Var.getClass();
            if (ga6.b(cls) == 2) {
                Object obj3 = ga6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    ga6.a((Constructor) list.get(0), ca6Var);
                    throw null;
                }
                int size = list.size();
                xz4[] xz4VarArr = new xz4[size];
                if (size > 0) {
                    ga6.a((Constructor) list.get(0), ca6Var);
                    throw null;
                }
                se3Var = new he9(xz4VarArr, b);
            } else {
                se3Var = new se3(ca6Var);
            }
        }
        ea6Var.b = se3Var;
        ea6Var.a = u96Var2;
        qc4 qc4Var = this.a;
        o0a c = qc4Var.c(ca6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = qc4Var.e;
            o0a o0aVar = new o0a(ca6Var, ea6Var);
            qc4Var.d++;
            o0a o0aVar2 = qc4Var.b;
            if (o0aVar2 == null) {
                qc4Var.a = o0aVar;
                qc4Var.b = o0aVar;
            } else {
                o0aVar2.c = o0aVar;
                o0aVar.d = o0aVar2;
                qc4Var.b = o0aVar;
            }
            hashMap2.put(ca6Var, o0aVar);
            obj = null;
        }
        if (((ea6) obj) != null || (da6Var = (da6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        u96 c2 = c(ca6Var);
        this.d++;
        while (ea6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(ca6Var)) {
            u96 u96Var3 = ea6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(u96Var3);
            r96 r96Var = t96.Companion;
            u96 u96Var4 = ea6Var.a;
            r96Var.getClass();
            u96Var4.getClass();
            int ordinal = u96Var4.ordinal();
            t96 t96Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : t96.ON_RESUME : t96.ON_START : t96.ON_CREATE;
            if (t96Var == null) {
                ua5.o(ea6Var.a, "no event up from ");
                return;
            } else {
                ea6Var.a(da6Var, t96Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(ca6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // v96
    public final void b(ca6 ca6Var) {
        ca6Var.getClass();
        d("removeObserver");
        this.a.g(ca6Var);
    }

    public final u96 c(ca6 ca6Var) {
        HashMap hashMap = this.a.e;
        o0a o0aVar = hashMap.containsKey(ca6Var) ? ((o0a) hashMap.get(ca6Var)).d : null;
        u96 u96Var = o0aVar != null ? ((ea6) o0aVar.b).a : null;
        ArrayList arrayList = this.g;
        u96 u96Var2 = arrayList.isEmpty() ? null : (u96) h50.g(1, arrayList);
        u96 u96Var3 = this.b;
        if (u96Var == null || u96Var.compareTo(u96Var3) >= 0) {
            u96Var = u96Var3;
        }
        return (u96Var2 == null || u96Var2.compareTo(u96Var) >= 0) ? u96Var : u96Var2;
    }

    public final void d(String str) {
        jt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(ss6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(t96 t96Var) {
        t96Var.getClass();
        d("handleLifecycleEvent");
        f(t96Var.a());
    }

    public final void f(u96 u96Var) {
        u96 u96Var2 = this.b;
        if (u96Var2 != u96Var) {
            u96 u96Var3 = u96.b;
            u96 u96Var4 = u96.a;
            if (u96Var2 == u96Var3 && u96Var == u96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(u96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = u96Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == u96Var4) {
                this.a = new qc4();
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
        da6 da6Var = (da6) this.c.get();
        if (da6Var == null) {
            vce.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            qc4 qc4Var = this.a;
            if (qc4Var.d == 0) {
                break;
            }
            o0a o0aVar = qc4Var.a;
            o0aVar.getClass();
            u96 u96Var = ((ea6) o0aVar.b).a;
            o0a o0aVar2 = this.a.b;
            o0aVar2.getClass();
            u96 u96Var2 = ((ea6) o0aVar2.b).a;
            if (u96Var == u96Var2 && this.b == u96Var2) {
                break;
            }
            this.f = false;
            u96 u96Var3 = this.b;
            o0a o0aVar3 = this.a.a;
            o0aVar3.getClass();
            int compareTo = u96Var3.compareTo(((ea6) o0aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                qc4 qc4Var2 = this.a;
                n0a n0aVar = new n0a(qc4Var2.b, qc4Var2.a, (byte) 1);
                qc4Var2.c.put(n0aVar, Boolean.FALSE);
                while (n0aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) n0aVar.next();
                    entry.getClass();
                    ca6 ca6Var = (ca6) entry.getKey();
                    ea6 ea6Var = (ea6) entry.getValue();
                    while (ea6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(ca6Var)) {
                        r96 r96Var = t96.Companion;
                        u96 u96Var4 = ea6Var.a;
                        r96Var.getClass();
                        u96Var4.getClass();
                        int ordinal = u96Var4.ordinal();
                        t96 t96Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : t96.ON_PAUSE : t96.ON_STOP : t96.ON_DESTROY;
                        if (t96Var == null) {
                            ua5.o(ea6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(t96Var.a());
                            ea6Var.a(da6Var, t96Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            o0a o0aVar4 = this.a.b;
            if (!this.f && o0aVar4 != null && this.b.compareTo(((ea6) o0aVar4.b).a) > 0) {
                qc4 qc4Var3 = this.a;
                p0a p0aVar = new p0a(qc4Var3);
                qc4Var3.c.put(p0aVar, Boolean.FALSE);
                while (p0aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) p0aVar.next();
                    ca6 ca6Var2 = (ca6) entry2.getKey();
                    ea6 ea6Var2 = (ea6) entry2.getValue();
                    while (ea6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(ca6Var2)) {
                        arrayList.add(ea6Var2.a);
                        r96 r96Var2 = t96.Companion;
                        u96 u96Var5 = ea6Var2.a;
                        r96Var2.getClass();
                        u96Var5.getClass();
                        int ordinal2 = u96Var5.ordinal();
                        t96 t96Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : t96.ON_RESUME : t96.ON_START : t96.ON_CREATE;
                        if (t96Var2 == null) {
                            ua5.o(ea6Var2.a, "no event up from ");
                            return;
                        } else {
                            ea6Var2.a(da6Var, t96Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
