// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h56 extends x46 {
    public ba4 a;
    public w46 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final e3b h;

    public h56(f56 f56Var) {
        new AtomicReference(null);
        this.a = new ba4();
        w46 w46Var = w46.b;
        this.b = w46Var;
        this.g = new ArrayList();
        this.c = new WeakReference(f56Var);
        this.h = new e3b(w46Var);
    }

    @Override // x46
    public final void a(e56 e56Var) {
        c56 jd3Var;
        Object obj;
        f56 f56Var;
        d("addObserver");
        w46 w46Var = this.b;
        w46 w46Var2 = w46.a;
        if (w46Var != w46Var2) {
            w46Var2 = w46.b;
        }
        g56 g56Var = new g56();
        HashMap hashMap = i56.a;
        boolean z = e56Var instanceof c56;
        boolean z2 = e56Var instanceof ny3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            jd3Var = new jd3((ny3) e56Var, (c56) e56Var, r6);
        } else if (z2) {
            jd3Var = new jd3((ny3) e56Var, obj2, r6);
        } else if (z) {
            jd3Var = (c56) e56Var;
        } else {
            Class<?> cls = e56Var.getClass();
            if (i56.b(cls) == 2) {
                Object obj3 = i56.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    i56.a((Constructor) list.get(0), e56Var);
                    throw null;
                }
                int size = list.size();
                xv4[] xv4VarArr = new xv4[size];
                if (size > 0) {
                    i56.a((Constructor) list.get(0), e56Var);
                    throw null;
                }
                jd3Var = new o89(xv4VarArr, b);
            } else {
                jd3Var = new jd3(e56Var);
            }
        }
        g56Var.b = jd3Var;
        g56Var.a = w46Var2;
        ba4 ba4Var = this.a;
        ev9 h = ba4Var.h(e56Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = ba4Var.e;
            ev9 ev9Var = new ev9(e56Var, g56Var);
            ba4Var.d++;
            ev9 ev9Var2 = ba4Var.b;
            if (ev9Var2 == null) {
                ba4Var.a = ev9Var;
                ba4Var.b = ev9Var;
            } else {
                ev9Var2.c = ev9Var;
                ev9Var.d = ev9Var2;
                ba4Var.b = ev9Var;
            }
            hashMap2.put(e56Var, ev9Var);
            obj = null;
        }
        if (((g56) obj) != null || (f56Var = (f56) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        w46 c = c(e56Var);
        this.d++;
        while (g56Var.a.compareTo(c) < 0 && this.a.e.containsKey(e56Var)) {
            w46 w46Var3 = g56Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(w46Var3);
            t46 t46Var = v46.Companion;
            w46 w46Var4 = g56Var.a;
            t46Var.getClass();
            w46Var4.getClass();
            int ordinal = w46Var4.ordinal();
            v46 v46Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : v46.ON_RESUME : v46.ON_START : v46.ON_CREATE;
            if (v46Var == null) {
                no5.o(g56Var.a, "no event up from ");
                return;
            } else {
                g56Var.a(f56Var, v46Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(e56Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // x46
    public final void b(e56 e56Var) {
        e56Var.getClass();
        d("removeObserver");
        this.a.i(e56Var);
    }

    public final w46 c(e56 e56Var) {
        HashMap hashMap = this.a.e;
        ev9 ev9Var = hashMap.containsKey(e56Var) ? ((ev9) hashMap.get(e56Var)).d : null;
        w46 w46Var = ev9Var != null ? ((g56) ev9Var.b).a : null;
        ArrayList arrayList = this.g;
        w46 w46Var2 = arrayList.isEmpty() ? null : (w46) b10.g(1, arrayList);
        w46 w46Var3 = this.b;
        if (w46Var == null || w46Var.compareTo(w46Var3) >= 0) {
            w46Var = w46Var3;
        }
        return (w46Var2 == null || w46Var2.compareTo(w46Var) >= 0) ? w46Var : w46Var2;
    }

    public final void d(String str) {
        xs.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(te4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(v46 v46Var) {
        v46Var.getClass();
        d("handleLifecycleEvent");
        f(v46Var.a());
    }

    public final void f(w46 w46Var) {
        w46 w46Var2 = this.b;
        if (w46Var2 != w46Var) {
            w46 w46Var3 = w46.b;
            w46 w46Var4 = w46.a;
            if (w46Var2 == w46Var3 && w46Var == w46Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(w46Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = w46Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == w46Var4) {
                this.a = new ba4();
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
        f56 f56Var = (f56) this.c.get();
        if (f56Var == null) {
            okb.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            ba4 ba4Var = this.a;
            if (ba4Var.d == 0) {
                break;
            }
            ev9 ev9Var = ba4Var.a;
            ev9Var.getClass();
            w46 w46Var = ((g56) ev9Var.b).a;
            ev9 ev9Var2 = this.a.b;
            ev9Var2.getClass();
            w46 w46Var2 = ((g56) ev9Var2.b).a;
            if (w46Var == w46Var2 && this.b == w46Var2) {
                break;
            }
            this.f = false;
            w46 w46Var3 = this.b;
            ev9 ev9Var3 = this.a.a;
            ev9Var3.getClass();
            int compareTo = w46Var3.compareTo(((g56) ev9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                ba4 ba4Var2 = this.a;
                dv9 dv9Var = new dv9(ba4Var2.b, ba4Var2.a, (byte) 1);
                ba4Var2.c.put(dv9Var, Boolean.FALSE);
                while (dv9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) dv9Var.next();
                    entry.getClass();
                    e56 e56Var = (e56) entry.getKey();
                    g56 g56Var = (g56) entry.getValue();
                    while (g56Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(e56Var)) {
                        t46 t46Var = v46.Companion;
                        w46 w46Var4 = g56Var.a;
                        t46Var.getClass();
                        w46Var4.getClass();
                        int ordinal = w46Var4.ordinal();
                        v46 v46Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : v46.ON_PAUSE : v46.ON_STOP : v46.ON_DESTROY;
                        if (v46Var == null) {
                            no5.o(g56Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(v46Var.a());
                            g56Var.a(f56Var, v46Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            ev9 ev9Var4 = this.a.b;
            if (!this.f && ev9Var4 != null && this.b.compareTo(((g56) ev9Var4.b).a) > 0) {
                ba4 ba4Var3 = this.a;
                fv9 fv9Var = new fv9(ba4Var3);
                ba4Var3.c.put(fv9Var, Boolean.FALSE);
                while (fv9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) fv9Var.next();
                    e56 e56Var2 = (e56) entry2.getKey();
                    g56 g56Var2 = (g56) entry2.getValue();
                    while (g56Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(e56Var2)) {
                        arrayList.add(g56Var2.a);
                        t46 t46Var2 = v46.Companion;
                        w46 w46Var5 = g56Var2.a;
                        t46Var2.getClass();
                        w46Var5.getClass();
                        int ordinal2 = w46Var5.ordinal();
                        v46 v46Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : v46.ON_RESUME : v46.ON_START : v46.ON_CREATE;
                        if (v46Var2 == null) {
                            no5.o(g56Var2.a, "no event up from ");
                            return;
                        } else {
                            g56Var2.a(f56Var, v46Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
