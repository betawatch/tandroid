// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m46 extends c46 {
    public h94 a;
    public b46 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final y2b h;

    public m46(k46 k46Var) {
        new AtomicReference(null);
        this.a = new h94();
        b46 b46Var = b46.b;
        this.b = b46Var;
        this.g = new ArrayList();
        this.c = new WeakReference(k46Var);
        this.h = new y2b(b46Var);
    }

    @Override // c46
    public final void a(j46 j46Var) {
        h46 kc3Var;
        Object obj;
        k46 k46Var;
        d("addObserver");
        b46 b46Var = this.b;
        b46 b46Var2 = b46.a;
        if (b46Var != b46Var2) {
            b46Var2 = b46.b;
        }
        l46 l46Var = new l46();
        HashMap hashMap = n46.a;
        boolean z = j46Var instanceof h46;
        boolean z2 = j46Var instanceof qx3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            kc3Var = new kc3((qx3) j46Var, (h46) j46Var, r6);
        } else if (z2) {
            kc3Var = new kc3((qx3) j46Var, obj2, r6);
        } else if (z) {
            kc3Var = (h46) j46Var;
        } else {
            Class<?> cls = j46Var.getClass();
            if (n46.b(cls) == 2) {
                Object obj3 = n46.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    n46.a((Constructor) list.get(0), j46Var);
                    throw null;
                }
                int size = list.size();
                cv4[] cv4VarArr = new cv4[size];
                if (size > 0) {
                    n46.a((Constructor) list.get(0), j46Var);
                    throw null;
                }
                kc3Var = new h89(cv4VarArr, b);
            } else {
                kc3Var = new kc3(j46Var);
            }
        }
        l46Var.b = kc3Var;
        l46Var.a = b46Var2;
        h94 h94Var = this.a;
        uu9 h = h94Var.h(j46Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = h94Var.e;
            uu9 uu9Var = new uu9(j46Var, l46Var);
            h94Var.d++;
            uu9 uu9Var2 = h94Var.b;
            if (uu9Var2 == null) {
                h94Var.a = uu9Var;
                h94Var.b = uu9Var;
            } else {
                uu9Var2.c = uu9Var;
                uu9Var.d = uu9Var2;
                h94Var.b = uu9Var;
            }
            hashMap2.put(j46Var, uu9Var);
            obj = null;
        }
        if (((l46) obj) != null || (k46Var = (k46) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        b46 c = c(j46Var);
        this.d++;
        while (l46Var.a.compareTo(c) < 0 && this.a.e.containsKey(j46Var)) {
            b46 b46Var3 = l46Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(b46Var3);
            y36 y36Var = a46.Companion;
            b46 b46Var4 = l46Var.a;
            y36Var.getClass();
            b46Var4.getClass();
            int ordinal = b46Var4.ordinal();
            a46 a46Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : a46.ON_RESUME : a46.ON_START : a46.ON_CREATE;
            if (a46Var == null) {
                kr5.o(l46Var.a, "no event up from ");
                return;
            } else {
                l46Var.a(k46Var, a46Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(j46Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // c46
    public final void b(j46 j46Var) {
        j46Var.getClass();
        d("removeObserver");
        this.a.i(j46Var);
    }

    public final b46 c(j46 j46Var) {
        HashMap hashMap = this.a.e;
        uu9 uu9Var = hashMap.containsKey(j46Var) ? ((uu9) hashMap.get(j46Var)).d : null;
        b46 b46Var = uu9Var != null ? ((l46) uu9Var.b).a : null;
        ArrayList arrayList = this.g;
        b46 b46Var2 = arrayList.isEmpty() ? null : (b46) b00.g(1, arrayList);
        b46 b46Var3 = this.b;
        if (b46Var == null || b46Var.compareTo(b46Var3) >= 0) {
            b46Var = b46Var3;
        }
        return (b46Var2 == null || b46Var2.compareTo(b46Var) >= 0) ? b46Var : b46Var2;
    }

    public final void d(String str) {
        xr.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(me4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(a46 a46Var) {
        a46Var.getClass();
        d("handleLifecycleEvent");
        f(a46Var.a());
    }

    public final void f(b46 b46Var) {
        b46 b46Var2 = this.b;
        if (b46Var2 != b46Var) {
            b46 b46Var3 = b46.b;
            b46 b46Var4 = b46.a;
            if (b46Var2 == b46Var3 && b46Var == b46Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(b46Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = b46Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == b46Var4) {
                this.a = new h94();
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
        k46 k46Var = (k46) this.c.get();
        if (k46Var == null) {
            wtb.i("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            h94 h94Var = this.a;
            if (h94Var.d == 0) {
                break;
            }
            uu9 uu9Var = h94Var.a;
            uu9Var.getClass();
            b46 b46Var = ((l46) uu9Var.b).a;
            uu9 uu9Var2 = this.a.b;
            uu9Var2.getClass();
            b46 b46Var2 = ((l46) uu9Var2.b).a;
            if (b46Var == b46Var2 && this.b == b46Var2) {
                break;
            }
            this.f = false;
            b46 b46Var3 = this.b;
            uu9 uu9Var3 = this.a.a;
            uu9Var3.getClass();
            int compareTo = b46Var3.compareTo(((l46) uu9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                h94 h94Var2 = this.a;
                tu9 tu9Var = new tu9(h94Var2.b, h94Var2.a, (byte) 1);
                h94Var2.c.put(tu9Var, Boolean.FALSE);
                while (tu9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) tu9Var.next();
                    entry.getClass();
                    j46 j46Var = (j46) entry.getKey();
                    l46 l46Var = (l46) entry.getValue();
                    while (l46Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(j46Var)) {
                        y36 y36Var = a46.Companion;
                        b46 b46Var4 = l46Var.a;
                        y36Var.getClass();
                        b46Var4.getClass();
                        int ordinal = b46Var4.ordinal();
                        a46 a46Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : a46.ON_PAUSE : a46.ON_STOP : a46.ON_DESTROY;
                        if (a46Var == null) {
                            kr5.o(l46Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(a46Var.a());
                            l46Var.a(k46Var, a46Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            uu9 uu9Var4 = this.a.b;
            if (!this.f && uu9Var4 != null && this.b.compareTo(((l46) uu9Var4.b).a) > 0) {
                h94 h94Var3 = this.a;
                vu9 vu9Var = new vu9(h94Var3);
                h94Var3.c.put(vu9Var, Boolean.FALSE);
                while (vu9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) vu9Var.next();
                    j46 j46Var2 = (j46) entry2.getKey();
                    l46 l46Var2 = (l46) entry2.getValue();
                    while (l46Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(j46Var2)) {
                        arrayList.add(l46Var2.a);
                        y36 y36Var2 = a46.Companion;
                        b46 b46Var5 = l46Var2.a;
                        y36Var2.getClass();
                        b46Var5.getClass();
                        int ordinal2 = b46Var5.ordinal();
                        a46 a46Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : a46.ON_RESUME : a46.ON_START : a46.ON_CREATE;
                        if (a46Var2 == null) {
                            kr5.o(l46Var2.a, "no event up from ");
                            return;
                        } else {
                            l46Var2.a(k46Var, a46Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
