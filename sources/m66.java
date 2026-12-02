// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class m66 extends c66 {
    public ea4 a;
    public b66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final j5b h;

    public m66(k66 k66Var) {
        new AtomicReference(null);
        this.a = new ea4();
        b66 b66Var = b66.b;
        this.b = b66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(k66Var);
        this.h = new j5b(b66Var);
    }

    @Override // c66
    public final void a(j66 j66Var) {
        h66 hd3Var;
        Object obj;
        k66 k66Var;
        d("addObserver");
        b66 b66Var = this.b;
        b66 b66Var2 = b66.a;
        if (b66Var != b66Var2) {
            b66Var2 = b66.b;
        }
        l66 l66Var = new l66();
        HashMap hashMap = n66.a;
        boolean z = j66Var instanceof h66;
        boolean z2 = j66Var instanceof qy3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            hd3Var = new hd3((qy3) j66Var, (h66) j66Var, r6);
        } else if (z2) {
            hd3Var = new hd3((qy3) j66Var, obj2, r6);
        } else if (z) {
            hd3Var = (h66) j66Var;
        } else {
            Class<?> cls = j66Var.getClass();
            if (n66.b(cls) == 2) {
                Object obj3 = n66.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    n66.a((Constructor) list.get(0), j66Var);
                    throw null;
                }
                int size = list.size();
                tw4[] tw4VarArr = new tw4[size];
                if (size > 0) {
                    n66.a((Constructor) list.get(0), j66Var);
                    throw null;
                }
                hd3Var = new qa9(tw4VarArr, b);
            } else {
                hd3Var = new hd3(j66Var);
            }
        }
        l66Var.b = hd3Var;
        l66Var.a = b66Var2;
        ea4 ea4Var = this.a;
        fx9 h = ea4Var.h(j66Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ea4Var.e;
            fx9 fx9Var = new fx9(j66Var, l66Var);
            ea4Var.d++;
            fx9 fx9Var2 = ea4Var.b;
            if (fx9Var2 == null) {
                ea4Var.a = fx9Var;
                ea4Var.b = fx9Var;
            } else {
                fx9Var2.c = fx9Var;
                fx9Var.d = fx9Var2;
                ea4Var.b = fx9Var;
            }
            hashMap2.put(j66Var, fx9Var);
            obj = null;
        }
        if (((l66) obj) != null || (k66Var = (k66) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        b66 c = c(j66Var);
        this.d++;
        while (l66Var.a.compareTo(c) < 0 && this.a.e.containsKey(j66Var)) {
            b66 b66Var3 = l66Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(b66Var3);
            y56 y56Var = a66.Companion;
            b66 b66Var4 = l66Var.a;
            y56Var.getClass();
            b66Var4.getClass();
            int ordinal = b66Var4.ordinal();
            a66 a66Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : a66.ON_RESUME : a66.ON_START : a66.ON_CREATE;
            if (a66Var == null) {
                a95.n(l66Var.a, "no event up from ");
                return;
            } else {
                l66Var.a(k66Var, a66Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(j66Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // c66
    public final void b(j66 j66Var) {
        j66Var.getClass();
        d("removeObserver");
        this.a.i(j66Var);
    }

    public final b66 c(j66 j66Var) {
        HashMap hashMap = this.a.e;
        fx9 fx9Var = hashMap.containsKey(j66Var) ? ((fx9) hashMap.get(j66Var)).d : null;
        b66 b66Var = fx9Var != null ? ((l66) fx9Var.b).a : null;
        ArrayList arrayList = this.g;
        b66 b66Var2 = arrayList.isEmpty() ? null : (b66) m00.g(1, arrayList);
        b66 b66Var3 = this.b;
        if (b66Var == null || b66Var.compareTo(b66Var3) >= 0) {
            b66Var = b66Var3;
        }
        return (b66Var2 == null || b66Var2.compareTo(b66Var) >= 0) ? b66Var : b66Var2;
    }

    public final void d(String str) {
        wr.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(rw6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(a66 a66Var) {
        a66Var.getClass();
        d("handleLifecycleEvent");
        f(a66Var.a());
    }

    public final void f(b66 b66Var) {
        b66 b66Var2 = this.b;
        if (b66Var2 != b66Var) {
            b66 b66Var3 = b66.b;
            b66 b66Var4 = b66.a;
            if (b66Var2 == b66Var3 && b66Var == b66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(b66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = b66Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == b66Var4) {
                this.a = new ea4();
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
        k66 k66Var = (k66) this.c.get();
        if (k66Var == null) {
            rmb.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            ea4 ea4Var = this.a;
            if (ea4Var.d == 0) {
                break;
            }
            fx9 fx9Var = ea4Var.a;
            fx9Var.getClass();
            b66 b66Var = ((l66) fx9Var.b).a;
            fx9 fx9Var2 = this.a.b;
            fx9Var2.getClass();
            b66 b66Var2 = ((l66) fx9Var2.b).a;
            if (b66Var == b66Var2 && this.b == b66Var2) {
                break;
            }
            this.f = false;
            b66 b66Var3 = this.b;
            fx9 fx9Var3 = this.a.a;
            fx9Var3.getClass();
            int compareTo = b66Var3.compareTo(((l66) fx9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                ea4 ea4Var2 = this.a;
                ex9 ex9Var = new ex9(ea4Var2.b, ea4Var2.a, (byte) 1);
                ea4Var2.c.put(ex9Var, Boolean.FALSE);
                while (ex9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) ex9Var.next();
                    entry.getClass();
                    j66 j66Var = (j66) entry.getKey();
                    l66 l66Var = (l66) entry.getValue();
                    while (l66Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(j66Var)) {
                        y56 y56Var = a66.Companion;
                        b66 b66Var4 = l66Var.a;
                        y56Var.getClass();
                        b66Var4.getClass();
                        int ordinal = b66Var4.ordinal();
                        a66 a66Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : a66.ON_PAUSE : a66.ON_STOP : a66.ON_DESTROY;
                        if (a66Var == null) {
                            a95.n(l66Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(a66Var.a());
                            l66Var.a(k66Var, a66Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            fx9 fx9Var4 = this.a.b;
            if (!this.f && fx9Var4 != null && this.b.compareTo(((l66) fx9Var4.b).a) > 0) {
                ea4 ea4Var3 = this.a;
                gx9 gx9Var = new gx9(ea4Var3);
                ea4Var3.c.put(gx9Var, Boolean.FALSE);
                while (gx9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) gx9Var.next();
                    j66 j66Var2 = (j66) entry2.getKey();
                    l66 l66Var2 = (l66) entry2.getValue();
                    while (l66Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(j66Var2)) {
                        arrayList.add(l66Var2.a);
                        y56 y56Var2 = a66.Companion;
                        b66 b66Var5 = l66Var2.a;
                        y56Var2.getClass();
                        b66Var5.getClass();
                        int ordinal2 = b66Var5.ordinal();
                        a66 a66Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : a66.ON_RESUME : a66.ON_START : a66.ON_CREATE;
                        if (a66Var2 == null) {
                            a95.n(l66Var2.a, "no event up from ");
                            return;
                        } else {
                            l66Var2.a(k66Var, a66Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
