// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ca6 extends s96 {
    public wb4 a;
    public r96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final jab h;

    public ca6(aa6 aa6Var) {
        new AtomicReference(null);
        this.a = new wb4();
        r96 r96Var = r96.b;
        this.b = r96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(aa6Var);
        this.h = new jab(r96Var);
    }

    @Override // s96
    public final void a(z96 z96Var) {
        x96 xe3Var;
        Object obj;
        aa6 aa6Var;
        d("addObserver");
        r96 r96Var = this.b;
        r96 r96Var2 = r96.a;
        if (r96Var != r96Var2) {
            r96Var2 = r96.b;
        }
        ba6 ba6Var = new ba6();
        HashMap hashMap = da6.a;
        boolean z = z96Var instanceof x96;
        boolean z2 = z96Var instanceof j04;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            xe3Var = new xe3((j04) z96Var, (x96) z96Var, r6);
        } else if (z2) {
            xe3Var = new xe3((j04) z96Var, obj2, r6);
        } else if (z) {
            xe3Var = (x96) z96Var;
        } else {
            Class<?> cls = z96Var.getClass();
            if (da6.b(cls) == 2) {
                Object obj3 = da6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    da6.a((Constructor) list.get(0), z96Var);
                    throw null;
                }
                int size = list.size();
                yy4[] yy4VarArr = new yy4[size];
                if (size > 0) {
                    da6.a((Constructor) list.get(0), z96Var);
                    throw null;
                }
                xe3Var = new cf9(yy4VarArr, b);
            } else {
                xe3Var = new xe3(z96Var);
            }
        }
        ba6Var.b = xe3Var;
        ba6Var.a = r96Var2;
        wb4 wb4Var = this.a;
        l1a h = wb4Var.h(z96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = wb4Var.e;
            l1a l1aVar = new l1a(z96Var, ba6Var);
            wb4Var.d++;
            l1a l1aVar2 = wb4Var.b;
            if (l1aVar2 == null) {
                wb4Var.a = l1aVar;
                wb4Var.b = l1aVar;
            } else {
                l1aVar2.c = l1aVar;
                l1aVar.d = l1aVar2;
                wb4Var.b = l1aVar;
            }
            hashMap2.put(z96Var, l1aVar);
            obj = null;
        }
        if (((ba6) obj) != null || (aa6Var = (aa6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        r96 c = c(z96Var);
        this.d++;
        while (ba6Var.a.compareTo(c) < 0 && this.a.e.containsKey(z96Var)) {
            r96 r96Var3 = ba6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(r96Var3);
            o96 o96Var = q96.Companion;
            r96 r96Var4 = ba6Var.a;
            o96Var.getClass();
            r96Var4.getClass();
            int ordinal = r96Var4.ordinal();
            q96 q96Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : q96.ON_RESUME : q96.ON_START : q96.ON_CREATE;
            if (q96Var == null) {
                j95.q(ba6Var.a, "no event up from ");
                return;
            } else {
                ba6Var.a(aa6Var, q96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(z96Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // s96
    public final void b(z96 z96Var) {
        z96Var.getClass();
        d("removeObserver");
        this.a.i(z96Var);
    }

    public final r96 c(z96 z96Var) {
        HashMap hashMap = this.a.e;
        l1a l1aVar = hashMap.containsKey(z96Var) ? ((l1a) hashMap.get(z96Var)).d : null;
        r96 r96Var = l1aVar != null ? ((ba6) l1aVar.b).a : null;
        ArrayList arrayList = this.g;
        r96 r96Var2 = arrayList.isEmpty() ? null : (r96) o40.h(1, arrayList);
        r96 r96Var3 = this.b;
        if (r96Var == null || r96Var.compareTo(r96Var3) >= 0) {
            r96Var = r96Var3;
        }
        return (r96Var2 == null || r96Var2.compareTo(r96Var) >= 0) ? r96Var : r96Var2;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(jo4.x("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(q96 q96Var) {
        q96Var.getClass();
        d("handleLifecycleEvent");
        f(q96Var.a());
    }

    public final void f(r96 r96Var) {
        r96 r96Var2 = this.b;
        if (r96Var2 != r96Var) {
            r96 r96Var3 = r96.b;
            r96 r96Var4 = r96.a;
            if (r96Var2 == r96Var3 && r96Var == r96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(r96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = r96Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == r96Var4) {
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
        aa6 aa6Var = (aa6) this.c.get();
        if (aa6Var == null) {
            vrb.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            wb4 wb4Var = this.a;
            if (wb4Var.d == 0) {
                break;
            }
            l1a l1aVar = wb4Var.a;
            l1aVar.getClass();
            r96 r96Var = ((ba6) l1aVar.b).a;
            l1a l1aVar2 = this.a.b;
            l1aVar2.getClass();
            r96 r96Var2 = ((ba6) l1aVar2.b).a;
            if (r96Var == r96Var2 && this.b == r96Var2) {
                break;
            }
            this.f = false;
            r96 r96Var3 = this.b;
            l1a l1aVar3 = this.a.a;
            l1aVar3.getClass();
            int compareTo = r96Var3.compareTo(((ba6) l1aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                wb4 wb4Var2 = this.a;
                k1a k1aVar = new k1a(wb4Var2.b, wb4Var2.a, (byte) 1);
                wb4Var2.c.put(k1aVar, Boolean.FALSE);
                while (k1aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) k1aVar.next();
                    entry.getClass();
                    z96 z96Var = (z96) entry.getKey();
                    ba6 ba6Var = (ba6) entry.getValue();
                    while (ba6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(z96Var)) {
                        o96 o96Var = q96.Companion;
                        r96 r96Var4 = ba6Var.a;
                        o96Var.getClass();
                        r96Var4.getClass();
                        int ordinal = r96Var4.ordinal();
                        q96 q96Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : q96.ON_PAUSE : q96.ON_STOP : q96.ON_DESTROY;
                        if (q96Var == null) {
                            j95.q(ba6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(q96Var.a());
                            ba6Var.a(aa6Var, q96Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            l1a l1aVar4 = this.a.b;
            if (!this.f && l1aVar4 != null && this.b.compareTo(((ba6) l1aVar4.b).a) > 0) {
                wb4 wb4Var3 = this.a;
                m1a m1aVar = new m1a(wb4Var3);
                wb4Var3.c.put(m1aVar, Boolean.FALSE);
                while (m1aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) m1aVar.next();
                    z96 z96Var2 = (z96) entry2.getKey();
                    ba6 ba6Var2 = (ba6) entry2.getValue();
                    while (ba6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(z96Var2)) {
                        arrayList.add(ba6Var2.a);
                        o96 o96Var2 = q96.Companion;
                        r96 r96Var5 = ba6Var2.a;
                        o96Var2.getClass();
                        r96Var5.getClass();
                        int ordinal2 = r96Var5.ordinal();
                        q96 q96Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : q96.ON_RESUME : q96.ON_START : q96.ON_CREATE;
                        if (q96Var2 == null) {
                            j95.q(ba6Var2.a, "no event up from ");
                            return;
                        } else {
                            ba6Var2.a(aa6Var, q96Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
