// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t46 extends j46 {
    public y84 a;
    public i46 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final lya h;

    public t46(r46 r46Var) {
        new AtomicReference(null);
        this.a = new y84();
        i46 i46Var = i46.b;
        this.b = i46Var;
        this.g = new ArrayList();
        this.c = new WeakReference(r46Var);
        this.h = new lya(i46Var);
    }

    @Override // j46
    public final void a(q46 q46Var) {
        o46 yb3Var;
        Object obj;
        r46 r46Var;
        d("addObserver");
        i46 i46Var = this.b;
        i46 i46Var2 = i46.a;
        if (i46Var != i46Var2) {
            i46Var2 = i46.b;
        }
        s46 s46Var = new s46();
        HashMap hashMap = u46.a;
        boolean z = q46Var instanceof o46;
        boolean z2 = q46Var instanceof ay3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            yb3Var = new yb3((ay3) q46Var, (o46) q46Var, r6);
        } else if (z2) {
            yb3Var = new yb3((ay3) q46Var, obj2, r6);
        } else if (z) {
            yb3Var = (o46) q46Var;
        } else {
            Class<?> cls = q46Var.getClass();
            if (u46.b(cls) == 2) {
                Object obj3 = u46.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    u46.a((Constructor) list.get(0), q46Var);
                    throw null;
                }
                int size = list.size();
                ov4[] ov4VarArr = new ov4[size];
                if (size > 0) {
                    u46.a((Constructor) list.get(0), q46Var);
                    throw null;
                }
                yb3Var = new y69(ov4VarArr, b);
            } else {
                yb3Var = new yb3(q46Var);
            }
        }
        s46Var.b = yb3Var;
        s46Var.a = i46Var2;
        y84 y84Var = this.a;
        bs9 c = y84Var.c(q46Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = y84Var.e;
            bs9 bs9Var = new bs9(q46Var, s46Var);
            y84Var.d++;
            bs9 bs9Var2 = y84Var.b;
            if (bs9Var2 == null) {
                y84Var.a = bs9Var;
                y84Var.b = bs9Var;
            } else {
                bs9Var2.c = bs9Var;
                bs9Var.d = bs9Var2;
                y84Var.b = bs9Var;
            }
            hashMap2.put(q46Var, bs9Var);
            obj = null;
        }
        if (((s46) obj) != null || (r46Var = (r46) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        i46 c2 = c(q46Var);
        this.d++;
        while (s46Var.a.compareTo(c2) < 0 && this.a.e.containsKey(q46Var)) {
            i46 i46Var3 = s46Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(i46Var3);
            f46 f46Var = h46.Companion;
            i46 i46Var4 = s46Var.a;
            f46Var.getClass();
            i46Var4.getClass();
            int ordinal = i46Var4.ordinal();
            h46 h46Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : h46.ON_RESUME : h46.ON_START : h46.ON_CREATE;
            if (h46Var == null) {
                g65.p(s46Var.a, "no event up from ");
                return;
            } else {
                s46Var.a(r46Var, h46Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(q46Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // j46
    public final void b(q46 q46Var) {
        q46Var.getClass();
        d("removeObserver");
        this.a.g(q46Var);
    }

    public final i46 c(q46 q46Var) {
        HashMap hashMap = this.a.e;
        bs9 bs9Var = hashMap.containsKey(q46Var) ? ((bs9) hashMap.get(q46Var)).d : null;
        i46 i46Var = bs9Var != null ? ((s46) bs9Var.b).a : null;
        ArrayList arrayList = this.g;
        i46 i46Var2 = arrayList.isEmpty() ? null : (i46) b50.g(1, arrayList);
        i46 i46Var3 = this.b;
        if (i46Var == null || i46Var.compareTo(i46Var3) >= 0) {
            i46Var = i46Var3;
        }
        return (i46Var2 == null || i46Var2.compareTo(i46Var) >= 0) ? i46Var : i46Var2;
    }

    public final void d(String str) {
        lt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(tm6.p("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(h46 h46Var) {
        h46Var.getClass();
        d("handleLifecycleEvent");
        f(h46Var.a());
    }

    public final void f(i46 i46Var) {
        i46 i46Var2 = this.b;
        if (i46Var2 != i46Var) {
            i46 i46Var3 = i46.b;
            i46 i46Var4 = i46.a;
            if (i46Var2 == i46Var3 && i46Var == i46Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(i46Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = i46Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == i46Var4) {
                this.a = new y84();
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
        r46 r46Var = (r46) this.c.get();
        if (r46Var == null) {
            fce.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            y84 y84Var = this.a;
            if (y84Var.d == 0) {
                break;
            }
            bs9 bs9Var = y84Var.a;
            bs9Var.getClass();
            i46 i46Var = ((s46) bs9Var.b).a;
            bs9 bs9Var2 = this.a.b;
            bs9Var2.getClass();
            i46 i46Var2 = ((s46) bs9Var2.b).a;
            if (i46Var == i46Var2 && this.b == i46Var2) {
                break;
            }
            this.f = false;
            i46 i46Var3 = this.b;
            bs9 bs9Var3 = this.a.a;
            bs9Var3.getClass();
            int compareTo = i46Var3.compareTo(((s46) bs9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                y84 y84Var2 = this.a;
                as9 as9Var = new as9(y84Var2.b, y84Var2.a, (byte) 1);
                y84Var2.c.put(as9Var, Boolean.FALSE);
                while (as9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) as9Var.next();
                    entry.getClass();
                    q46 q46Var = (q46) entry.getKey();
                    s46 s46Var = (s46) entry.getValue();
                    while (s46Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(q46Var)) {
                        f46 f46Var = h46.Companion;
                        i46 i46Var4 = s46Var.a;
                        f46Var.getClass();
                        i46Var4.getClass();
                        int ordinal = i46Var4.ordinal();
                        h46 h46Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : h46.ON_PAUSE : h46.ON_STOP : h46.ON_DESTROY;
                        if (h46Var == null) {
                            g65.p(s46Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(h46Var.a());
                            s46Var.a(r46Var, h46Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            bs9 bs9Var4 = this.a.b;
            if (!this.f && bs9Var4 != null && this.b.compareTo(((s46) bs9Var4.b).a) > 0) {
                y84 y84Var3 = this.a;
                cs9 cs9Var = new cs9(y84Var3);
                y84Var3.c.put(cs9Var, Boolean.FALSE);
                while (cs9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) cs9Var.next();
                    q46 q46Var2 = (q46) entry2.getKey();
                    s46 s46Var2 = (s46) entry2.getValue();
                    while (s46Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(q46Var2)) {
                        arrayList.add(s46Var2.a);
                        f46 f46Var2 = h46.Companion;
                        i46 i46Var5 = s46Var2.a;
                        f46Var2.getClass();
                        i46Var5.getClass();
                        int ordinal2 = i46Var5.ordinal();
                        h46 h46Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : h46.ON_RESUME : h46.ON_START : h46.ON_CREATE;
                        if (h46Var2 == null) {
                            g65.p(s46Var2.a, "no event up from ");
                            return;
                        } else {
                            s46Var2.a(r46Var, h46Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
