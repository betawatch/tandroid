// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b96 extends r86 {
    public fb4 a;
    public q86 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final q8b h;

    public b96(z86 z86Var) {
        new AtomicReference(null);
        this.a = new fb4();
        q86 q86Var = q86.b;
        this.b = q86Var;
        this.g = new ArrayList();
        this.c = new WeakReference(z86Var);
        this.h = new q8b(q86Var);
    }

    @Override // r86
    public final void a(y86 y86Var) {
        w86 je3Var;
        Object obj;
        z86 z86Var;
        d("addObserver");
        q86 q86Var = this.b;
        q86 q86Var2 = q86.a;
        if (q86Var != q86Var2) {
            q86Var2 = q86.b;
        }
        a96 a96Var = new a96();
        HashMap hashMap = c96.a;
        boolean z = y86Var instanceof w86;
        boolean z2 = y86Var instanceof sz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            je3Var = new je3((sz3) y86Var, (w86) y86Var, r6);
        } else if (z2) {
            je3Var = new je3((sz3) y86Var, obj2, r6);
        } else if (z) {
            je3Var = (w86) y86Var;
        } else {
            Class<?> cls = y86Var.getClass();
            if (c96.b(cls) == 2) {
                Object obj3 = c96.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    c96.a((Constructor) list.get(0), y86Var);
                    throw null;
                }
                int size = list.size();
                fy4[] fy4VarArr = new fy4[size];
                if (size > 0) {
                    c96.a((Constructor) list.get(0), y86Var);
                    throw null;
                }
                je3Var = new ud9(fy4VarArr, b);
            } else {
                je3Var = new je3(y86Var);
            }
        }
        a96Var.b = je3Var;
        a96Var.a = q86Var2;
        fb4 fb4Var = this.a;
        zz9 h = fb4Var.h(y86Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = fb4Var.e;
            zz9 zz9Var = new zz9(y86Var, a96Var);
            fb4Var.d++;
            zz9 zz9Var2 = fb4Var.b;
            if (zz9Var2 == null) {
                fb4Var.a = zz9Var;
                fb4Var.b = zz9Var;
            } else {
                zz9Var2.c = zz9Var;
                zz9Var.d = zz9Var2;
                fb4Var.b = zz9Var;
            }
            hashMap2.put(y86Var, zz9Var);
            obj = null;
        }
        if (((a96) obj) != null || (z86Var = (z86) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        q86 c = c(y86Var);
        this.d++;
        while (a96Var.a.compareTo(c) < 0 && this.a.e.containsKey(y86Var)) {
            q86 q86Var3 = a96Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(q86Var3);
            n86 n86Var = p86.Companion;
            q86 q86Var4 = a96Var.a;
            n86Var.getClass();
            q86Var4.getClass();
            int ordinal = q86Var4.ordinal();
            p86 p86Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : p86.ON_RESUME : p86.ON_START : p86.ON_CREATE;
            if (p86Var == null) {
                pb5.o(a96Var.a, "no event up from ");
                return;
            } else {
                a96Var.a(z86Var, p86Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(y86Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // r86
    public final void b(y86 y86Var) {
        y86Var.getClass();
        d("removeObserver");
        this.a.i(y86Var);
    }

    public final q86 c(y86 y86Var) {
        HashMap hashMap = this.a.e;
        zz9 zz9Var = hashMap.containsKey(y86Var) ? ((zz9) hashMap.get(y86Var)).d : null;
        q86 q86Var = zz9Var != null ? ((a96) zz9Var.b).a : null;
        ArrayList arrayList = this.g;
        q86 q86Var2 = arrayList.isEmpty() ? null : (q86) j10.g(1, arrayList);
        q86 q86Var3 = this.b;
        if (q86Var == null || q86Var.compareTo(q86Var3) >= 0) {
            q86Var = q86Var3;
        }
        return (q86Var2 == null || q86Var2.compareTo(q86Var) >= 0) ? q86Var : q86Var2;
    }

    public final void d(String str) {
        vs.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(ah4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(p86 p86Var) {
        p86Var.getClass();
        d("handleLifecycleEvent");
        f(p86Var.a());
    }

    public final void f(q86 q86Var) {
        q86 q86Var2 = this.b;
        if (q86Var2 != q86Var) {
            q86 q86Var3 = q86.b;
            q86 q86Var4 = q86.a;
            if (q86Var2 == q86Var3 && q86Var == q86Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(q86Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = q86Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == q86Var4) {
                this.a = new fb4();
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
        z86 z86Var = (z86) this.c.get();
        if (z86Var == null) {
            xpb.d("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            fb4 fb4Var = this.a;
            if (fb4Var.d == 0) {
                break;
            }
            zz9 zz9Var = fb4Var.a;
            zz9Var.getClass();
            q86 q86Var = ((a96) zz9Var.b).a;
            zz9 zz9Var2 = this.a.b;
            zz9Var2.getClass();
            q86 q86Var2 = ((a96) zz9Var2.b).a;
            if (q86Var == q86Var2 && this.b == q86Var2) {
                break;
            }
            this.f = false;
            q86 q86Var3 = this.b;
            zz9 zz9Var3 = this.a.a;
            zz9Var3.getClass();
            int compareTo = q86Var3.compareTo(((a96) zz9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                fb4 fb4Var2 = this.a;
                yz9 yz9Var = new yz9(fb4Var2.b, fb4Var2.a, (byte) 1);
                fb4Var2.c.put(yz9Var, Boolean.FALSE);
                while (yz9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) yz9Var.next();
                    entry.getClass();
                    y86 y86Var = (y86) entry.getKey();
                    a96 a96Var = (a96) entry.getValue();
                    while (a96Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(y86Var)) {
                        n86 n86Var = p86.Companion;
                        q86 q86Var4 = a96Var.a;
                        n86Var.getClass();
                        q86Var4.getClass();
                        int ordinal = q86Var4.ordinal();
                        p86 p86Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : p86.ON_PAUSE : p86.ON_STOP : p86.ON_DESTROY;
                        if (p86Var == null) {
                            pb5.o(a96Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(p86Var.a());
                            a96Var.a(z86Var, p86Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            zz9 zz9Var4 = this.a.b;
            if (!this.f && zz9Var4 != null && this.b.compareTo(((a96) zz9Var4.b).a) > 0) {
                fb4 fb4Var3 = this.a;
                a0a a0aVar = new a0a(fb4Var3);
                fb4Var3.c.put(a0aVar, Boolean.FALSE);
                while (a0aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) a0aVar.next();
                    y86 y86Var2 = (y86) entry2.getKey();
                    a96 a96Var2 = (a96) entry2.getValue();
                    while (a96Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(y86Var2)) {
                        arrayList.add(a96Var2.a);
                        n86 n86Var2 = p86.Companion;
                        q86 q86Var5 = a96Var2.a;
                        n86Var2.getClass();
                        q86Var5.getClass();
                        int ordinal2 = q86Var5.ordinal();
                        p86 p86Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : p86.ON_RESUME : p86.ON_START : p86.ON_CREATE;
                        if (p86Var2 == null) {
                            pb5.o(a96Var2.a, "no event up from ");
                            return;
                        } else {
                            a96Var2.a(z86Var, p86Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
