// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mg6 extends cg6 {
    public lg4 a;
    public bg6 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final bjb h;

    public mg6(kg6 kg6Var) {
        new AtomicReference(null);
        this.a = new lg4();
        bg6 bg6Var = bg6.b;
        this.b = bg6Var;
        this.g = new ArrayList();
        this.c = new WeakReference(kg6Var);
        this.h = new bjb(bg6Var);
    }

    @Override // cg6
    public final void a(jg6 jg6Var) {
        hg6 th3Var;
        Object obj;
        kg6 kg6Var;
        d("addObserver");
        bg6 bg6Var = this.b;
        bg6 bg6Var2 = bg6.a;
        if (bg6Var != bg6Var2) {
            bg6Var2 = bg6.b;
        }
        lg6 lg6Var = new lg6();
        HashMap hashMap = ng6.a;
        boolean z = jg6Var instanceof hg6;
        boolean z2 = jg6Var instanceof j44;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            th3Var = new th3((j44) jg6Var, (hg6) jg6Var, r6);
        } else if (z2) {
            th3Var = new th3((j44) jg6Var, obj2, r6);
        } else if (z) {
            th3Var = (hg6) jg6Var;
        } else {
            Class<?> cls = jg6Var.getClass();
            if (ng6.b(cls) == 2) {
                Object obj3 = ng6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    ng6.a((Constructor) list.get(0), jg6Var);
                    throw null;
                }
                int size = list.size();
                b45[] b45VarArr = new b45[size];
                if (size > 0) {
                    ng6.a((Constructor) list.get(0), jg6Var);
                    throw null;
                }
                th3Var = new rm9(b45VarArr, b);
            } else {
                th3Var = new th3(jg6Var);
            }
        }
        lg6Var.b = th3Var;
        lg6Var.a = bg6Var2;
        lg4 lg4Var = this.a;
        l9a c = lg4Var.c(jg6Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = lg4Var.e;
            l9a l9aVar = new l9a(jg6Var, lg6Var);
            lg4Var.d++;
            l9a l9aVar2 = lg4Var.b;
            if (l9aVar2 == null) {
                lg4Var.a = l9aVar;
                lg4Var.b = l9aVar;
            } else {
                l9aVar2.c = l9aVar;
                l9aVar.d = l9aVar2;
                lg4Var.b = l9aVar;
            }
            hashMap2.put(jg6Var, l9aVar);
            obj = null;
        }
        if (((lg6) obj) != null || (kg6Var = (kg6) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        bg6 c2 = c(jg6Var);
        this.d++;
        while (lg6Var.a.compareTo(c2) < 0 && this.a.e.containsKey(jg6Var)) {
            bg6 bg6Var3 = lg6Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(bg6Var3);
            yf6 yf6Var = ag6.Companion;
            bg6 bg6Var4 = lg6Var.a;
            yf6Var.getClass();
            bg6Var4.getClass();
            int ordinal = bg6Var4.ordinal();
            ag6 ag6Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : ag6.ON_RESUME : ag6.ON_START : ag6.ON_CREATE;
            if (ag6Var == null) {
                bf5.o(lg6Var.a, "no event up from ");
                return;
            } else {
                lg6Var.a(kg6Var, ag6Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(jg6Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // cg6
    public final void b(jg6 jg6Var) {
        jg6Var.getClass();
        d("removeObserver");
        this.a.g(jg6Var);
    }

    public final bg6 c(jg6 jg6Var) {
        HashMap hashMap = this.a.e;
        l9a l9aVar = hashMap.containsKey(jg6Var) ? ((l9a) hashMap.get(jg6Var)).d : null;
        bg6 bg6Var = l9aVar != null ? ((lg6) l9aVar.b).a : null;
        ArrayList arrayList = this.g;
        bg6 bg6Var2 = arrayList.isEmpty() ? null : (bg6) y50.g(1, arrayList);
        bg6 bg6Var3 = this.b;
        if (bg6Var == null || bg6Var.compareTo(bg6Var3) >= 0) {
            bg6Var = bg6Var3;
        }
        return (bg6Var2 == null || bg6Var2.compareTo(bg6Var) >= 0) ? bg6Var : bg6Var2;
    }

    public final void d(String str) {
        yt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(jz6.n("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(ag6 ag6Var) {
        ag6Var.getClass();
        d("handleLifecycleEvent");
        f(ag6Var.a());
    }

    public final void f(bg6 bg6Var) {
        bg6 bg6Var2 = this.b;
        if (bg6Var2 != bg6Var) {
            bg6 bg6Var3 = bg6.b;
            bg6 bg6Var4 = bg6.a;
            if (bg6Var2 == bg6Var3 && bg6Var == bg6Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(bg6Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = bg6Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == bg6Var4) {
                this.a = new lg4();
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
        kg6 kg6Var = (kg6) this.c.get();
        if (kg6Var == null) {
            qac.g("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            lg4 lg4Var = this.a;
            if (lg4Var.d == 0) {
                break;
            }
            l9a l9aVar = lg4Var.a;
            l9aVar.getClass();
            bg6 bg6Var = ((lg6) l9aVar.b).a;
            l9a l9aVar2 = this.a.b;
            l9aVar2.getClass();
            bg6 bg6Var2 = ((lg6) l9aVar2.b).a;
            if (bg6Var == bg6Var2 && this.b == bg6Var2) {
                break;
            }
            this.f = false;
            bg6 bg6Var3 = this.b;
            l9a l9aVar3 = this.a.a;
            l9aVar3.getClass();
            int compareTo = bg6Var3.compareTo(((lg6) l9aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                lg4 lg4Var2 = this.a;
                k9a k9aVar = new k9a(lg4Var2.b, lg4Var2.a, (byte) 1);
                lg4Var2.c.put(k9aVar, Boolean.FALSE);
                while (k9aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) k9aVar.next();
                    entry.getClass();
                    jg6 jg6Var = (jg6) entry.getKey();
                    lg6 lg6Var = (lg6) entry.getValue();
                    while (lg6Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(jg6Var)) {
                        yf6 yf6Var = ag6.Companion;
                        bg6 bg6Var4 = lg6Var.a;
                        yf6Var.getClass();
                        bg6Var4.getClass();
                        int ordinal = bg6Var4.ordinal();
                        ag6 ag6Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : ag6.ON_PAUSE : ag6.ON_STOP : ag6.ON_DESTROY;
                        if (ag6Var == null) {
                            bf5.o(lg6Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(ag6Var.a());
                            lg6Var.a(kg6Var, ag6Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            l9a l9aVar4 = this.a.b;
            if (!this.f && l9aVar4 != null && this.b.compareTo(((lg6) l9aVar4.b).a) > 0) {
                lg4 lg4Var3 = this.a;
                m9a m9aVar = new m9a(lg4Var3);
                lg4Var3.c.put(m9aVar, Boolean.FALSE);
                while (m9aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) m9aVar.next();
                    jg6 jg6Var2 = (jg6) entry2.getKey();
                    lg6 lg6Var2 = (lg6) entry2.getValue();
                    while (lg6Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(jg6Var2)) {
                        arrayList.add(lg6Var2.a);
                        yf6 yf6Var2 = ag6.Companion;
                        bg6 bg6Var5 = lg6Var2.a;
                        yf6Var2.getClass();
                        bg6Var5.getClass();
                        int ordinal2 = bg6Var5.ordinal();
                        ag6 ag6Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : ag6.ON_RESUME : ag6.ON_START : ag6.ON_CREATE;
                        if (ag6Var2 == null) {
                            bf5.o(lg6Var2.a, "no event up from ");
                            return;
                        } else {
                            lg6Var2.a(kg6Var, ag6Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
