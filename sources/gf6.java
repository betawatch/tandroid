// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gf6 extends we6 {
    public jf4 a;
    public ve6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final cib h;

    public gf6(ef6 ef6Var) {
        new AtomicReference(null);
        this.a = new jf4();
        ve6 ve6Var = ve6.b;
        this.b = ve6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ef6Var);
        this.h = new cib(ve6Var);
    }

    @Override // we6
    public final void a(df6 df6Var) {
        bf6 rg3Var;
        Object obj;
        ef6 ef6Var;
        d("addObserver");
        ve6 ve6Var = this.b;
        ve6 ve6Var2 = ve6.a;
        if (ve6Var != ve6Var2) {
            ve6Var2 = ve6.b;
        }
        ff6 ff6Var = new ff6();
        HashMap hashMap = hf6.a;
        boolean z = df6Var instanceof bf6;
        boolean z2 = df6Var instanceof d34;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            rg3Var = new rg3((d34) df6Var, (bf6) df6Var, r6);
        } else if (z2) {
            rg3Var = new rg3((d34) df6Var, obj2, r6);
        } else if (z) {
            rg3Var = (bf6) df6Var;
        } else {
            Class<?> cls = df6Var.getClass();
            if (hf6.b(cls) == 2) {
                Object obj3 = hf6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    hf6.a((Constructor) list.get(0), df6Var);
                    throw null;
                }
                int size = list.size();
                z25[] z25VarArr = new z25[size];
                if (size > 0) {
                    hf6.a((Constructor) list.get(0), df6Var);
                    throw null;
                }
                rg3Var = new xl9(z25VarArr, b);
            } else {
                rg3Var = new rg3(df6Var);
            }
        }
        ff6Var.b = rg3Var;
        ff6Var.a = ve6Var2;
        jf4 jf4Var = this.a;
        x8a f = jf4Var.f(df6Var);
        if (f != null) {
            obj = f.b;
        } else {
            HashMap hashMap2 = jf4Var.e;
            x8a x8aVar = new x8a(df6Var, ff6Var);
            jf4Var.d++;
            x8a x8aVar2 = jf4Var.b;
            if (x8aVar2 == null) {
                jf4Var.a = x8aVar;
                jf4Var.b = x8aVar;
            } else {
                x8aVar2.c = x8aVar;
                x8aVar.d = x8aVar2;
                jf4Var.b = x8aVar;
            }
            hashMap2.put(df6Var, x8aVar);
            obj = null;
        }
        if (((ff6) obj) != null || (ef6Var = (ef6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        ve6 c = c(df6Var);
        this.d++;
        while (ff6Var.a.compareTo(c) < 0 && this.a.e.containsKey(df6Var)) {
            ve6 ve6Var3 = ff6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(ve6Var3);
            se6 se6Var = ue6.Companion;
            ve6 ve6Var4 = ff6Var.a;
            se6Var.getClass();
            ve6Var4.getClass();
            int ordinal = ve6Var4.ordinal();
            ue6 ue6Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : ue6.ON_RESUME : ue6.ON_START : ue6.ON_CREATE;
            if (ue6Var == null) {
                wd5.q(ff6Var.a, "no event up from ");
                return;
            } else {
                ff6Var.a(ef6Var, ue6Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(df6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // we6
    public final void b(df6 df6Var) {
        df6Var.getClass();
        d("removeObserver");
        this.a.g(df6Var);
    }

    public final ve6 c(df6 df6Var) {
        HashMap hashMap = this.a.e;
        x8a x8aVar = hashMap.containsKey(df6Var) ? ((x8a) hashMap.get(df6Var)).d : null;
        ve6 ve6Var = x8aVar != null ? ((ff6) x8aVar.b).a : null;
        ArrayList arrayList = this.g;
        ve6 ve6Var2 = arrayList.isEmpty() ? null : (ve6) y40.g(1, arrayList);
        ve6 ve6Var3 = this.b;
        if (ve6Var == null || ve6Var.compareTo(ve6Var3) >= 0) {
            ve6Var = ve6Var3;
        }
        return (ve6Var2 == null || ve6Var2.compareTo(ve6Var) >= 0) ? ve6Var : ve6Var2;
    }

    public final void d(String str) {
        xs.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(ny6.m("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(ue6 ue6Var) {
        ue6Var.getClass();
        d("handleLifecycleEvent");
        f(ue6Var.a());
    }

    public final void f(ve6 ve6Var) {
        ve6 ve6Var2 = this.b;
        if (ve6Var2 != ve6Var) {
            ve6 ve6Var3 = ve6.b;
            ve6 ve6Var4 = ve6.a;
            if (ve6Var2 == ve6Var3 && ve6Var == ve6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(ve6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = ve6Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == ve6Var4) {
                this.a = new jf4();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.f = false;
        r11.h.e(null, r11.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        ef6 ef6Var = (ef6) this.c.get();
        if (ef6Var == null) {
            wzb.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            jf4 jf4Var = this.a;
            if (jf4Var.d == 0) {
                break;
            }
            x8a x8aVar = jf4Var.a;
            x8aVar.getClass();
            ve6 ve6Var = ((ff6) x8aVar.b).a;
            x8a x8aVar2 = this.a.b;
            x8aVar2.getClass();
            ve6 ve6Var2 = ((ff6) x8aVar2.b).a;
            if (ve6Var == ve6Var2 && this.b == ve6Var2) {
                break;
            }
            this.f = false;
            ve6 ve6Var3 = this.b;
            x8a x8aVar3 = this.a.a;
            x8aVar3.getClass();
            int compareTo = ve6Var3.compareTo(((ff6) x8aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                jf4 jf4Var2 = this.a;
                w8a w8aVar = new w8a(jf4Var2.b, jf4Var2.a, (byte) 1);
                jf4Var2.c.put(w8aVar, Boolean.FALSE);
                while (w8aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) w8aVar.next();
                    entry.getClass();
                    df6 df6Var = (df6) entry.getKey();
                    ff6 ff6Var = (ff6) entry.getValue();
                    while (ff6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(df6Var)) {
                        se6 se6Var = ue6.Companion;
                        ve6 ve6Var4 = ff6Var.a;
                        se6Var.getClass();
                        ve6Var4.getClass();
                        int ordinal = ve6Var4.ordinal();
                        ue6 ue6Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : ue6.ON_PAUSE : ue6.ON_STOP : ue6.ON_DESTROY;
                        if (ue6Var == null) {
                            wd5.q(ff6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(ue6Var.a());
                            ff6Var.a(ef6Var, ue6Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            x8a x8aVar4 = this.a.b;
            if (!this.f && x8aVar4 != null && this.b.compareTo(((ff6) x8aVar4.b).a) > 0) {
                jf4 jf4Var3 = this.a;
                y8a y8aVar = new y8a(jf4Var3);
                jf4Var3.c.put(y8aVar, Boolean.FALSE);
                while (y8aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) y8aVar.next();
                    df6 df6Var2 = (df6) entry2.getKey();
                    ff6 ff6Var2 = (ff6) entry2.getValue();
                    while (ff6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(df6Var2)) {
                        arrayList.add(ff6Var2.a);
                        se6 se6Var2 = ue6.Companion;
                        ve6 ve6Var5 = ff6Var2.a;
                        se6Var2.getClass();
                        ve6Var5.getClass();
                        int ordinal2 = ve6Var5.ordinal();
                        ue6 ue6Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : ue6.ON_RESUME : ue6.ON_START : ue6.ON_CREATE;
                        if (ue6Var2 == null) {
                            wd5.q(ff6Var2.a, "no event up from ");
                            return;
                        } else {
                            ff6Var2.a(ef6Var, ue6Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
