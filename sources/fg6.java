// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fg6 extends vf6 {
    public fg4 a;
    public uf6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final uib h;

    public fg6(dg6 dg6Var) {
        new AtomicReference(null);
        this.a = new fg4();
        uf6 uf6Var = uf6.b;
        this.b = uf6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(dg6Var);
        this.h = new uib(uf6Var);
    }

    @Override // vf6
    public final void a(cg6 cg6Var) {
        ag6 mh3Var;
        Object obj;
        dg6 dg6Var;
        d("addObserver");
        uf6 uf6Var = this.b;
        uf6 uf6Var2 = uf6.a;
        if (uf6Var != uf6Var2) {
            uf6Var2 = uf6.b;
        }
        eg6 eg6Var = new eg6();
        HashMap hashMap = gg6.a;
        boolean z = cg6Var instanceof ag6;
        boolean z2 = cg6Var instanceof f44;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            mh3Var = new mh3((f44) cg6Var, (ag6) cg6Var, r6);
        } else if (z2) {
            mh3Var = new mh3((f44) cg6Var, obj2, r6);
        } else if (z) {
            mh3Var = (ag6) cg6Var;
        } else {
            Class<?> cls = cg6Var.getClass();
            if (gg6.b(cls) == 2) {
                Object obj3 = gg6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    gg6.a((Constructor) list.get(0), cg6Var);
                    throw null;
                }
                int size = list.size();
                x35[] x35VarArr = new x35[size];
                if (size > 0) {
                    gg6.a((Constructor) list.get(0), cg6Var);
                    throw null;
                }
                mh3Var = new mm9(x35VarArr, b);
            } else {
                mh3Var = new mh3(cg6Var);
            }
        }
        eg6Var.b = mh3Var;
        eg6Var.a = uf6Var2;
        fg4 fg4Var = this.a;
        e9a c = fg4Var.c(cg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = fg4Var.e;
            e9a e9aVar = new e9a(cg6Var, eg6Var);
            fg4Var.d++;
            e9a e9aVar2 = fg4Var.b;
            if (e9aVar2 == null) {
                fg4Var.a = e9aVar;
                fg4Var.b = e9aVar;
            } else {
                e9aVar2.c = e9aVar;
                e9aVar.d = e9aVar2;
                fg4Var.b = e9aVar;
            }
            hashMap2.put(cg6Var, e9aVar);
            obj = null;
        }
        if (((eg6) obj) != null || (dg6Var = (dg6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        uf6 c2 = c(cg6Var);
        this.d++;
        while (eg6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(cg6Var)) {
            uf6 uf6Var3 = eg6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(uf6Var3);
            rf6 rf6Var = tf6.Companion;
            uf6 uf6Var4 = eg6Var.a;
            rf6Var.getClass();
            uf6Var4.getClass();
            int ordinal = uf6Var4.ordinal();
            tf6 tf6Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : tf6.ON_RESUME : tf6.ON_START : tf6.ON_CREATE;
            if (tf6Var == null) {
                we5.p(eg6Var.a, "no event up from ");
                return;
            } else {
                eg6Var.a(dg6Var, tf6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(cg6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // vf6
    public final void b(cg6 cg6Var) {
        cg6Var.getClass();
        d("removeObserver");
        this.a.g(cg6Var);
    }

    public final uf6 c(cg6 cg6Var) {
        HashMap hashMap = this.a.e;
        e9a e9aVar = hashMap.containsKey(cg6Var) ? ((e9a) hashMap.get(cg6Var)).d : null;
        uf6 uf6Var = e9aVar != null ? ((eg6) e9aVar.b).a : null;
        ArrayList arrayList = this.g;
        uf6 uf6Var2 = arrayList.isEmpty() ? null : (uf6) w50.g(1, arrayList);
        uf6 uf6Var3 = this.b;
        if (uf6Var == null || uf6Var.compareTo(uf6Var3) >= 0) {
            uf6Var = uf6Var3;
        }
        return (uf6Var2 == null || uf6Var2.compareTo(uf6Var) >= 0) ? uf6Var : uf6Var2;
    }

    public final void d(String str) {
        wt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(cz6.n("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(tf6 tf6Var) {
        tf6Var.getClass();
        d("handleLifecycleEvent");
        f(tf6Var.a());
    }

    public final void f(uf6 uf6Var) {
        uf6 uf6Var2 = this.b;
        if (uf6Var2 != uf6Var) {
            uf6 uf6Var3 = uf6.b;
            uf6 uf6Var4 = uf6.a;
            if (uf6Var2 == uf6Var3 && uf6Var == uf6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(uf6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = uf6Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == uf6Var4) {
                this.a = new fg4();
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
        dg6 dg6Var = (dg6) this.c.get();
        if (dg6Var == null) {
            ujd.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            fg4 fg4Var = this.a;
            if (fg4Var.d == 0) {
                break;
            }
            e9a e9aVar = fg4Var.a;
            e9aVar.getClass();
            uf6 uf6Var = ((eg6) e9aVar.b).a;
            e9a e9aVar2 = this.a.b;
            e9aVar2.getClass();
            uf6 uf6Var2 = ((eg6) e9aVar2.b).a;
            if (uf6Var == uf6Var2 && this.b == uf6Var2) {
                break;
            }
            this.f = false;
            uf6 uf6Var3 = this.b;
            e9a e9aVar3 = this.a.a;
            e9aVar3.getClass();
            int compareTo = uf6Var3.compareTo(((eg6) e9aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                fg4 fg4Var2 = this.a;
                d9a d9aVar = new d9a(fg4Var2.b, fg4Var2.a, (byte) 1);
                fg4Var2.c.put(d9aVar, Boolean.FALSE);
                while (d9aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) d9aVar.next();
                    entry.getClass();
                    cg6 cg6Var = (cg6) entry.getKey();
                    eg6 eg6Var = (eg6) entry.getValue();
                    while (eg6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(cg6Var)) {
                        rf6 rf6Var = tf6.Companion;
                        uf6 uf6Var4 = eg6Var.a;
                        rf6Var.getClass();
                        uf6Var4.getClass();
                        int ordinal = uf6Var4.ordinal();
                        tf6 tf6Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : tf6.ON_PAUSE : tf6.ON_STOP : tf6.ON_DESTROY;
                        if (tf6Var == null) {
                            we5.p(eg6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(tf6Var.a());
                            eg6Var.a(dg6Var, tf6Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            e9a e9aVar4 = this.a.b;
            if (!this.f && e9aVar4 != null && this.b.compareTo(((eg6) e9aVar4.b).a) > 0) {
                fg4 fg4Var3 = this.a;
                f9a f9aVar = new f9a(fg4Var3);
                fg4Var3.c.put(f9aVar, Boolean.FALSE);
                while (f9aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) f9aVar.next();
                    cg6 cg6Var2 = (cg6) entry2.getKey();
                    eg6 eg6Var2 = (eg6) entry2.getValue();
                    while (eg6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(cg6Var2)) {
                        arrayList.add(eg6Var2.a);
                        rf6 rf6Var2 = tf6.Companion;
                        uf6 uf6Var5 = eg6Var2.a;
                        rf6Var2.getClass();
                        uf6Var5.getClass();
                        int ordinal2 = uf6Var5.ordinal();
                        tf6 tf6Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : tf6.ON_RESUME : tf6.ON_START : tf6.ON_CREATE;
                        if (tf6Var2 == null) {
                            we5.p(eg6Var2.a, "no event up from ");
                            return;
                        } else {
                            eg6Var2.a(dg6Var, tf6Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
