// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d96 extends t86 {
    public gb4 a;
    public s86 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final v8b h;

    public d96(b96 b96Var) {
        new AtomicReference(null);
        this.a = new gb4();
        s86 s86Var = s86.b;
        this.b = s86Var;
        this.g = new ArrayList();
        this.c = new WeakReference(b96Var);
        this.h = new v8b(s86Var);
    }

    @Override // t86
    public final void a(a96 a96Var) {
        y86 le3Var;
        Object obj;
        b96 b96Var;
        d("addObserver");
        s86 s86Var = this.b;
        s86 s86Var2 = s86.a;
        if (s86Var != s86Var2) {
            s86Var2 = s86.b;
        }
        c96 c96Var = new c96();
        HashMap hashMap = e96.a;
        boolean z = a96Var instanceof y86;
        boolean z2 = a96Var instanceof uz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            le3Var = new le3((uz3) a96Var, (y86) a96Var, r6);
        } else if (z2) {
            le3Var = new le3((uz3) a96Var, obj2, r6);
        } else if (z) {
            le3Var = (y86) a96Var;
        } else {
            Class<?> cls = a96Var.getClass();
            if (e96.b(cls) == 2) {
                Object obj3 = e96.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    e96.a((Constructor) list.get(0), a96Var);
                    throw null;
                }
                int size = list.size();
                hy4[] hy4VarArr = new hy4[size];
                if (size > 0) {
                    e96.a((Constructor) list.get(0), a96Var);
                    throw null;
                }
                le3Var = new de9(hy4VarArr, b);
            } else {
                le3Var = new le3(a96Var);
            }
        }
        c96Var.b = le3Var;
        c96Var.a = s86Var2;
        gb4 gb4Var = this.a;
        i0a h = gb4Var.h(a96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = gb4Var.e;
            i0a i0aVar = new i0a(a96Var, c96Var);
            gb4Var.d++;
            i0a i0aVar2 = gb4Var.b;
            if (i0aVar2 == null) {
                gb4Var.a = i0aVar;
                gb4Var.b = i0aVar;
            } else {
                i0aVar2.c = i0aVar;
                i0aVar.d = i0aVar2;
                gb4Var.b = i0aVar;
            }
            hashMap2.put(a96Var, i0aVar);
            obj = null;
        }
        if (((c96) obj) != null || (b96Var = (b96) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        s86 c = c(a96Var);
        this.d++;
        while (c96Var.a.compareTo(c) < 0 && this.a.e.containsKey(a96Var)) {
            s86 s86Var3 = c96Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(s86Var3);
            p86 p86Var = r86.Companion;
            s86 s86Var4 = c96Var.a;
            p86Var.getClass();
            s86Var4.getClass();
            int ordinal = s86Var4.ordinal();
            r86 r86Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : r86.ON_RESUME : r86.ON_START : r86.ON_CREATE;
            if (r86Var == null) {
                pb5.p(c96Var.a, "no event up from ");
                return;
            } else {
                c96Var.a(b96Var, r86Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(a96Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // t86
    public final void b(a96 a96Var) {
        a96Var.getClass();
        d("removeObserver");
        this.a.i(a96Var);
    }

    public final s86 c(a96 a96Var) {
        HashMap hashMap = this.a.e;
        i0a i0aVar = hashMap.containsKey(a96Var) ? ((i0a) hashMap.get(a96Var)).d : null;
        s86 s86Var = i0aVar != null ? ((c96) i0aVar.b).a : null;
        ArrayList arrayList = this.g;
        s86 s86Var2 = arrayList.isEmpty() ? null : (s86) k10.g(1, arrayList);
        s86 s86Var3 = this.b;
        if (s86Var == null || s86Var.compareTo(s86Var3) >= 0) {
            s86Var = s86Var3;
        }
        return (s86Var2 == null || s86Var2.compareTo(s86Var) >= 0) ? s86Var : s86Var2;
    }

    public final void d(String str) {
        vs.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(bh4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(r86 r86Var) {
        r86Var.getClass();
        d("handleLifecycleEvent");
        f(r86Var.a());
    }

    public final void f(s86 s86Var) {
        s86 s86Var2 = this.b;
        if (s86Var2 != s86Var) {
            s86 s86Var3 = s86.b;
            s86 s86Var4 = s86.a;
            if (s86Var2 == s86Var3 && s86Var == s86Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(s86Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = s86Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == s86Var4) {
                this.a = new gb4();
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
        b96 b96Var = (b96) this.c.get();
        if (b96Var == null) {
            bqb.d("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            gb4 gb4Var = this.a;
            if (gb4Var.d == 0) {
                break;
            }
            i0a i0aVar = gb4Var.a;
            i0aVar.getClass();
            s86 s86Var = ((c96) i0aVar.b).a;
            i0a i0aVar2 = this.a.b;
            i0aVar2.getClass();
            s86 s86Var2 = ((c96) i0aVar2.b).a;
            if (s86Var == s86Var2 && this.b == s86Var2) {
                break;
            }
            this.f = false;
            s86 s86Var3 = this.b;
            i0a i0aVar3 = this.a.a;
            i0aVar3.getClass();
            int compareTo = s86Var3.compareTo(((c96) i0aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                gb4 gb4Var2 = this.a;
                h0a h0aVar = new h0a(gb4Var2.b, gb4Var2.a, (byte) 1);
                gb4Var2.c.put(h0aVar, Boolean.FALSE);
                while (h0aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) h0aVar.next();
                    entry.getClass();
                    a96 a96Var = (a96) entry.getKey();
                    c96 c96Var = (c96) entry.getValue();
                    while (c96Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(a96Var)) {
                        p86 p86Var = r86.Companion;
                        s86 s86Var4 = c96Var.a;
                        p86Var.getClass();
                        s86Var4.getClass();
                        int ordinal = s86Var4.ordinal();
                        r86 r86Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : r86.ON_PAUSE : r86.ON_STOP : r86.ON_DESTROY;
                        if (r86Var == null) {
                            pb5.p(c96Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(r86Var.a());
                            c96Var.a(b96Var, r86Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            i0a i0aVar4 = this.a.b;
            if (!this.f && i0aVar4 != null && this.b.compareTo(((c96) i0aVar4.b).a) > 0) {
                gb4 gb4Var3 = this.a;
                j0a j0aVar = new j0a(gb4Var3);
                gb4Var3.c.put(j0aVar, Boolean.FALSE);
                while (j0aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) j0aVar.next();
                    a96 a96Var2 = (a96) entry2.getKey();
                    c96 c96Var2 = (c96) entry2.getValue();
                    while (c96Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(a96Var2)) {
                        arrayList.add(c96Var2.a);
                        p86 p86Var2 = r86.Companion;
                        s86 s86Var5 = c96Var2.a;
                        p86Var2.getClass();
                        s86Var5.getClass();
                        int ordinal2 = s86Var5.ordinal();
                        r86 r86Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : r86.ON_RESUME : r86.ON_START : r86.ON_CREATE;
                        if (r86Var2 == null) {
                            pb5.p(c96Var2.a, "no event up from ");
                            return;
                        } else {
                            c96Var2.a(b96Var, r86Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
