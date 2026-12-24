// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pg6 extends fg6 {
    public ng4 a;
    public eg6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final akb h;

    public pg6(ng6 ng6Var) {
        new AtomicReference(null);
        this.a = new ng4();
        eg6 eg6Var = eg6.b;
        this.b = eg6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(ng6Var);
        this.h = new akb(eg6Var);
    }

    @Override // fg6
    public final void a(mg6 mg6Var) {
        kg6 vh3Var;
        Object obj;
        ng6 ng6Var;
        d("addObserver");
        eg6 eg6Var = this.b;
        eg6 eg6Var2 = eg6.a;
        if (eg6Var != eg6Var2) {
            eg6Var2 = eg6.b;
        }
        og6 og6Var = new og6();
        HashMap hashMap = qg6.a;
        boolean z = mg6Var instanceof kg6;
        boolean z2 = mg6Var instanceof l44;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            vh3Var = new vh3((l44) mg6Var, (kg6) mg6Var, r6);
        } else if (z2) {
            vh3Var = new vh3((l44) mg6Var, obj2, r6);
        } else if (z) {
            vh3Var = (kg6) mg6Var;
        } else {
            Class<?> cls = mg6Var.getClass();
            if (qg6.b(cls) == 2) {
                Object obj3 = qg6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    qg6.a((Constructor) list.get(0), mg6Var);
                    throw null;
                }
                int size = list.size();
                d45[] d45VarArr = new d45[size];
                if (size > 0) {
                    qg6.a((Constructor) list.get(0), mg6Var);
                    throw null;
                }
                vh3Var = new rn9(d45VarArr, b);
            } else {
                vh3Var = new vh3(mg6Var);
            }
        }
        og6Var.b = vh3Var;
        og6Var.a = eg6Var2;
        ng4 ng4Var = this.a;
        laa c = ng4Var.c(mg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = ng4Var.e;
            laa laaVar = new laa(mg6Var, og6Var);
            ng4Var.d++;
            laa laaVar2 = ng4Var.b;
            if (laaVar2 == null) {
                ng4Var.a = laaVar;
                ng4Var.b = laaVar;
            } else {
                laaVar2.c = laaVar;
                laaVar.d = laaVar2;
                ng4Var.b = laaVar;
            }
            hashMap2.put(mg6Var, laaVar);
            obj = null;
        }
        if (((og6) obj) != null || (ng6Var = (ng6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        eg6 c2 = c(mg6Var);
        this.d++;
        while (og6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(mg6Var)) {
            eg6 eg6Var3 = og6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(eg6Var3);
            bg6 bg6Var = dg6.Companion;
            eg6 eg6Var4 = og6Var.a;
            bg6Var.getClass();
            eg6Var4.getClass();
            int ordinal = eg6Var4.ordinal();
            dg6 dg6Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : dg6.ON_RESUME : dg6.ON_START : dg6.ON_CREATE;
            if (dg6Var == null) {
                ff5.p(og6Var.a, "no event up from ");
                return;
            } else {
                og6Var.a(ng6Var, dg6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(mg6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // fg6
    public final void b(mg6 mg6Var) {
        mg6Var.getClass();
        d("removeObserver");
        this.a.g(mg6Var);
    }

    public final eg6 c(mg6 mg6Var) {
        HashMap hashMap = this.a.e;
        laa laaVar = hashMap.containsKey(mg6Var) ? ((laa) hashMap.get(mg6Var)).d : null;
        eg6 eg6Var = laaVar != null ? ((og6) laaVar.b).a : null;
        ArrayList arrayList = this.g;
        eg6 eg6Var2 = arrayList.isEmpty() ? null : (eg6) y50.g(1, arrayList);
        eg6 eg6Var3 = this.b;
        if (eg6Var == null || eg6Var.compareTo(eg6Var3) >= 0) {
            eg6Var = eg6Var3;
        }
        return (eg6Var2 == null || eg6Var2.compareTo(eg6Var) >= 0) ? eg6Var : eg6Var2;
    }

    public final void d(String str) {
        yt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(yz6.m("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(dg6 dg6Var) {
        dg6Var.getClass();
        d("handleLifecycleEvent");
        f(dg6Var.a());
    }

    public final void f(eg6 eg6Var) {
        eg6 eg6Var2 = this.b;
        if (eg6Var2 != eg6Var) {
            eg6 eg6Var3 = eg6.b;
            eg6 eg6Var4 = eg6.a;
            if (eg6Var2 == eg6Var3 && eg6Var == eg6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(eg6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = eg6Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == eg6Var4) {
                this.a = new ng4();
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
        ng6 ng6Var = (ng6) this.c.get();
        if (ng6Var == null) {
            w5c.h("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            ng4 ng4Var = this.a;
            if (ng4Var.d == 0) {
                break;
            }
            laa laaVar = ng4Var.a;
            laaVar.getClass();
            eg6 eg6Var = ((og6) laaVar.b).a;
            laa laaVar2 = this.a.b;
            laaVar2.getClass();
            eg6 eg6Var2 = ((og6) laaVar2.b).a;
            if (eg6Var == eg6Var2 && this.b == eg6Var2) {
                break;
            }
            this.f = false;
            eg6 eg6Var3 = this.b;
            laa laaVar3 = this.a.a;
            laaVar3.getClass();
            int compareTo = eg6Var3.compareTo(((og6) laaVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                ng4 ng4Var2 = this.a;
                kaa kaaVar = new kaa(ng4Var2.b, ng4Var2.a, (byte) 1);
                ng4Var2.c.put(kaaVar, Boolean.FALSE);
                while (kaaVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) kaaVar.next();
                    entry.getClass();
                    mg6 mg6Var = (mg6) entry.getKey();
                    og6 og6Var = (og6) entry.getValue();
                    while (og6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(mg6Var)) {
                        bg6 bg6Var = dg6.Companion;
                        eg6 eg6Var4 = og6Var.a;
                        bg6Var.getClass();
                        eg6Var4.getClass();
                        int ordinal = eg6Var4.ordinal();
                        dg6 dg6Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : dg6.ON_PAUSE : dg6.ON_STOP : dg6.ON_DESTROY;
                        if (dg6Var == null) {
                            ff5.p(og6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(dg6Var.a());
                            og6Var.a(ng6Var, dg6Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            laa laaVar4 = this.a.b;
            if (!this.f && laaVar4 != null && this.b.compareTo(((og6) laaVar4.b).a) > 0) {
                ng4 ng4Var3 = this.a;
                maa maaVar = new maa(ng4Var3);
                ng4Var3.c.put(maaVar, Boolean.FALSE);
                while (maaVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) maaVar.next();
                    mg6 mg6Var2 = (mg6) entry2.getKey();
                    og6 og6Var2 = (og6) entry2.getValue();
                    while (og6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(mg6Var2)) {
                        arrayList.add(og6Var2.a);
                        bg6 bg6Var2 = dg6.Companion;
                        eg6 eg6Var5 = og6Var2.a;
                        bg6Var2.getClass();
                        eg6Var5.getClass();
                        int ordinal2 = eg6Var5.ordinal();
                        dg6 dg6Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : dg6.ON_RESUME : dg6.ON_START : dg6.ON_CREATE;
                        if (dg6Var2 == null) {
                            ff5.p(og6Var2.a, "no event up from ");
                            return;
                        } else {
                            og6Var2.a(ng6Var, dg6Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
