// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aa6 extends q96 {
    public wb4 a;
    public p96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final hab h;

    public aa6(y96 y96Var) {
        new AtomicReference(null);
        this.a = new wb4();
        p96 p96Var = p96.b;
        this.b = p96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(y96Var);
        this.h = new hab(p96Var);
    }

    @Override // q96
    public final void a(x96 x96Var) {
        v96 xe3Var;
        Object obj;
        y96 y96Var;
        d("addObserver");
        p96 p96Var = this.b;
        p96 p96Var2 = p96.a;
        if (p96Var != p96Var2) {
            p96Var2 = p96.b;
        }
        z96 z96Var = new z96();
        HashMap hashMap = ba6.a;
        boolean z = x96Var instanceof v96;
        boolean z2 = x96Var instanceof j04;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            xe3Var = new xe3((j04) x96Var, (v96) x96Var, r6);
        } else if (z2) {
            xe3Var = new xe3((j04) x96Var, obj2, r6);
        } else if (z) {
            xe3Var = (v96) x96Var;
        } else {
            Class<?> cls = x96Var.getClass();
            if (ba6.b(cls) == 2) {
                Object obj3 = ba6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    ba6.a((Constructor) list.get(0), x96Var);
                    throw null;
                }
                int size = list.size();
                wy4[] wy4VarArr = new wy4[size];
                if (size > 0) {
                    ba6.a((Constructor) list.get(0), x96Var);
                    throw null;
                }
                xe3Var = new af9(wy4VarArr, b);
            } else {
                xe3Var = new xe3(x96Var);
            }
        }
        z96Var.b = xe3Var;
        z96Var.a = p96Var2;
        wb4 wb4Var = this.a;
        j1a h = wb4Var.h(x96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = wb4Var.e;
            j1a j1aVar = new j1a(x96Var, z96Var);
            wb4Var.d++;
            j1a j1aVar2 = wb4Var.b;
            if (j1aVar2 == null) {
                wb4Var.a = j1aVar;
                wb4Var.b = j1aVar;
            } else {
                j1aVar2.c = j1aVar;
                j1aVar.d = j1aVar2;
                wb4Var.b = j1aVar;
            }
            hashMap2.put(x96Var, j1aVar);
            obj = null;
        }
        if (((z96) obj) != null || (y96Var = (y96) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        p96 c = c(x96Var);
        this.d++;
        while (z96Var.a.compareTo(c) < 0 && this.a.e.containsKey(x96Var)) {
            p96 p96Var3 = z96Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(p96Var3);
            m96 m96Var = o96.Companion;
            p96 p96Var4 = z96Var.a;
            m96Var.getClass();
            p96Var4.getClass();
            int ordinal = p96Var4.ordinal();
            o96 o96Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : o96.ON_RESUME : o96.ON_START : o96.ON_CREATE;
            if (o96Var == null) {
                h95.q(z96Var.a, "no event up from ");
                return;
            } else {
                z96Var.a(y96Var, o96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(x96Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // q96
    public final void b(x96 x96Var) {
        x96Var.getClass();
        d("removeObserver");
        this.a.i(x96Var);
    }

    public final p96 c(x96 x96Var) {
        HashMap hashMap = this.a.e;
        j1a j1aVar = hashMap.containsKey(x96Var) ? ((j1a) hashMap.get(x96Var)).d : null;
        p96 p96Var = j1aVar != null ? ((z96) j1aVar.b).a : null;
        ArrayList arrayList = this.g;
        p96 p96Var2 = arrayList.isEmpty() ? null : (p96) o40.h(1, arrayList);
        p96 p96Var3 = this.b;
        if (p96Var == null || p96Var.compareTo(p96Var3) >= 0) {
            p96Var = p96Var3;
        }
        return (p96Var2 == null || p96Var2.compareTo(p96Var) >= 0) ? p96Var : p96Var2;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(jo4.x("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(o96 o96Var) {
        o96Var.getClass();
        d("handleLifecycleEvent");
        f(o96Var.a());
    }

    public final void f(p96 p96Var) {
        p96 p96Var2 = this.b;
        if (p96Var2 != p96Var) {
            p96 p96Var3 = p96.b;
            p96 p96Var4 = p96.a;
            if (p96Var2 == p96Var3 && p96Var == p96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(p96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = p96Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == p96Var4) {
                this.a = new wb4();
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
        y96 y96Var = (y96) this.c.get();
        if (y96Var == null) {
            trb.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            wb4 wb4Var = this.a;
            if (wb4Var.d == 0) {
                break;
            }
            j1a j1aVar = wb4Var.a;
            j1aVar.getClass();
            p96 p96Var = ((z96) j1aVar.b).a;
            j1a j1aVar2 = this.a.b;
            j1aVar2.getClass();
            p96 p96Var2 = ((z96) j1aVar2.b).a;
            if (p96Var == p96Var2 && this.b == p96Var2) {
                break;
            }
            this.f = false;
            p96 p96Var3 = this.b;
            j1a j1aVar3 = this.a.a;
            j1aVar3.getClass();
            int compareTo = p96Var3.compareTo(((z96) j1aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                wb4 wb4Var2 = this.a;
                i1a i1aVar = new i1a(wb4Var2.b, wb4Var2.a, (byte) 1);
                wb4Var2.c.put(i1aVar, Boolean.FALSE);
                while (i1aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) i1aVar.next();
                    entry.getClass();
                    x96 x96Var = (x96) entry.getKey();
                    z96 z96Var = (z96) entry.getValue();
                    while (z96Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(x96Var)) {
                        m96 m96Var = o96.Companion;
                        p96 p96Var4 = z96Var.a;
                        m96Var.getClass();
                        p96Var4.getClass();
                        int ordinal = p96Var4.ordinal();
                        o96 o96Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : o96.ON_PAUSE : o96.ON_STOP : o96.ON_DESTROY;
                        if (o96Var == null) {
                            h95.q(z96Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(o96Var.a());
                            z96Var.a(y96Var, o96Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            j1a j1aVar4 = this.a.b;
            if (!this.f && j1aVar4 != null && this.b.compareTo(((z96) j1aVar4.b).a) > 0) {
                wb4 wb4Var3 = this.a;
                k1a k1aVar = new k1a(wb4Var3);
                wb4Var3.c.put(k1aVar, Boolean.FALSE);
                while (k1aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) k1aVar.next();
                    x96 x96Var2 = (x96) entry2.getKey();
                    z96 z96Var2 = (z96) entry2.getValue();
                    while (z96Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(x96Var2)) {
                        arrayList.add(z96Var2.a);
                        m96 m96Var2 = o96.Companion;
                        p96 p96Var5 = z96Var2.a;
                        m96Var2.getClass();
                        p96Var5.getClass();
                        int ordinal2 = p96Var5.ordinal();
                        o96 o96Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : o96.ON_RESUME : o96.ON_START : o96.ON_CREATE;
                        if (o96Var2 == null) {
                            h95.q(z96Var2.a, "no event up from ");
                            return;
                        } else {
                            z96Var2.a(y96Var, o96Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
