// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jv9 {
    public iv9 a;
    public ArrayList k;
    public ArrayList l;
    public String n;
    public final boolean o;
    public ArrayList q;
    public HashMap r;
    public final ArrayList b = new ArrayList();
    public String c = null;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final xj6 f = new xj6();
    public final ArrayList g = new ArrayList();
    public final xj6 h = new xj6();
    public final xj6 i = new xj6();
    public final ArrayList j = new ArrayList();
    public final int m = yhf.w0;
    public boolean p = true;
    public boolean s = false;

    public jv9(boolean z) {
        this.o = z;
    }

    public final void a(CharSequence charSequence) {
        if (charSequence != null) {
            Matcher matcher = Pattern.compile("(^|\\s)#[^0-9][\\w@.]+").matcher(charSequence);
            boolean z = false;
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                if (charSequence.charAt(start) != '@' && charSequence.charAt(start) != '#') {
                    start++;
                }
                String charSequence2 = charSequence.subSequence(start, end).toString();
                if (this.r == null) {
                    this.r = new HashMap();
                    this.q = new ArrayList();
                }
                hv9 hv9Var = (hv9) this.r.get(charSequence2);
                if (hv9Var == null) {
                    hv9Var = new hv9();
                    hv9Var.a = charSequence2;
                    this.r.put(charSequence2, hv9Var);
                } else {
                    this.q.remove(hv9Var);
                }
                hv9Var.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, hv9Var);
                z = true;
            }
            if (z) {
                hg7.c0(this.m).a.b(new hf9(this, this.q, (byte) 24));
            }
        }
    }

    public final void b() {
        this.e.clear();
        this.f.b();
        this.d.clear();
    }

    public final void c() {
        this.q = new ArrayList();
        this.r = new HashMap();
        hg7.c0(this.m).a.b(new gv9(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        return this.b.size() > 0;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        jlb jlbVar;
        this.k = arrayList;
        this.l = arrayList2;
        xj6 xj6Var = this.f;
        if (xj6Var.m() != 0) {
            int i = 0;
            if (arrayList != null) {
                size = arrayList.size();
            } else if (arrayList2 == null) {
                return;
            } else {
                size = 0;
            }
            int size2 = (arrayList2 == null ? 0 : arrayList2.size()) + size;
            while (i < size2) {
                Object obj = i < size ? arrayList.get(i) : arrayList2.get(i - size);
                if (obj instanceof am3) {
                    obj = ((am3) obj).a;
                }
                if (obj instanceof bda) {
                    obj = ((bda) obj).b;
                }
                boolean z = obj instanceof w8d;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    w8d w8dVar = (w8d) obj;
                    w8d w8dVar2 = (w8d) xj6Var.f(w8dVar.id);
                    if (w8dVar2 != null) {
                        arrayList4.remove(w8dVar2);
                        arrayList3.remove(w8dVar2);
                        xj6Var.l(w8dVar2.id);
                    }
                    long j = w8dVar.id;
                    xj6 xj6Var2 = this.h;
                    TLObject tLObject = (TLObject) xj6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        xj6Var2.l(w8dVar.id);
                    }
                    long j2 = w8dVar.id;
                    xj6 xj6Var3 = this.i;
                    Object f = xj6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        xj6Var3.l(w8dVar.id);
                    }
                } else if ((obj instanceof jlb) && (jlbVar = (jlb) xj6Var.f(-((jlb) obj).id)) != null) {
                    arrayList4.remove(jlbVar);
                    arrayList3.remove(jlbVar);
                    xj6Var.l(-jlbVar.id);
                }
                i++;
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0199 A[LOOP:2: B:55:0x0193->B:57:0x0199, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final String str, boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, long j, boolean z6, int i, final int i2, final long j2, final Runnable runnable) {
        int i3;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i4;
        int size;
        boolean z11;
        int i5;
        String str2;
        dlb ilbVar;
        ArrayList arrayList = this.b;
        int size2 = arrayList.size();
        int i6 = 0;
        while (true) {
            i3 = this.m;
            if (i6 >= size2) {
                break;
            }
            Object obj = arrayList.get(i6);
            i6++;
            ConnectionsManager.getInstance(i3).cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        xj6 xj6Var = this.f;
        ArrayList arrayList3 = this.e;
        xj6 xj6Var2 = this.h;
        ArrayList arrayList4 = this.g;
        xj6 xj6Var3 = this.i;
        ArrayList arrayList5 = this.j;
        if (str == null) {
            arrayList4.clear();
            xj6Var2.b();
            arrayList3.clear();
            xj6Var.b();
            arrayList2.clear();
            arrayList5.clear();
            xj6Var3.b();
            this.a.x(i2);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        if (str.length() > 0) {
            if (j != 0) {
                b3e b3eVar = new b3e();
                if (i == 1) {
                    ilbVar = new elb((byte) 0);
                    b3eVar.filter = ilbVar;
                } else if (i == 3) {
                    ilbVar = new elb((byte) 1);
                    b3eVar.filter = ilbVar;
                } else if (i == 0) {
                    ilbVar = new elb((byte) 2);
                    b3eVar.filter = ilbVar;
                } else {
                    ilbVar = new ilb();
                    b3eVar.filter = ilbVar;
                }
                ilbVar.q = str;
                b3eVar.limit = 50;
                b3eVar.offset = 0;
                b3eVar.channel = rd7.w1(i3).j1(j);
                arrayList6.add(new Pair(b3eVar, new oj1((Object) this, (Object) str, z4, (byte) 14)));
            } else {
                this.n = str.toLowerCase();
            }
            z8 = false;
            z7 = true;
        } else {
            z7 = true;
            arrayList4.clear();
            xj6Var2.b();
            z8 = true;
        }
        if (!z) {
            z9 = z8;
        } else {
            if (str.length() <= 0) {
                arrayList3.clear();
                xj6Var.b();
                arrayList2.clear();
                z10 = false;
                if (!z5 && z6 && str.startsWith("+") && str.length() > 3) {
                    arrayList5.clear();
                    xj6Var3.b();
                    String i7 = x98.i(str, false);
                    ArrayList arrayList7 = wu2.r(i3).i0;
                    size = arrayList7.size();
                    z11 = false;
                    for (i5 = 0; i5 < size; i5++) {
                        w8d b2 = rd7.w1(i3).b2(Long.valueOf(((ppb) arrayList7.get(i5)).user_id));
                        if (b2 != null && (str2 = b2.phone) != null && str2.startsWith(i7)) {
                            if (!z11) {
                                z11 = b2.phone.length() == i7.length() ? z7 : false;
                            }
                            arrayList5.add(b2);
                            xj6Var3.k(b2.id, b2);
                        }
                    }
                    if (!z11) {
                        arrayList5.add("section");
                        arrayList5.add(i7);
                    }
                    z10 = false;
                }
                AtomicInteger atomicInteger = new AtomicInteger(0);
                ArrayList arrayList8 = new ArrayList();
                i4 = 0;
                while (i4 < arrayList6.size()) {
                    TLMethod<?> tLMethod = (TLMethod) ((Pair) arrayList6.get(i4)).first;
                    arrayList8.add(null);
                    final AtomicInteger atomicInteger2 = new AtomicInteger();
                    final AtomicInteger atomicInteger3 = atomicInteger;
                    final ArrayList arrayList9 = arrayList8;
                    final int i8 = i4;
                    final ArrayList arrayList10 = arrayList6;
                    atomicInteger2.set(ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate() { // from class: ev9
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final bvb bvbVar) {
                            final jv9 jv9Var = jv9.this;
                            final ArrayList arrayList11 = arrayList9;
                            final int i9 = i8;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            final AtomicInteger atomicInteger5 = atomicInteger3;
                            final ArrayList arrayList12 = arrayList10;
                            final int i10 = i2;
                            final Runnable runnable2 = runnable;
                            pm.h3(new Runnable() { // from class: fv9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Pair pair = new Pair(tLObject, bvbVar);
                                    ArrayList arrayList13 = arrayList11;
                                    arrayList13.set(i9, pair);
                                    Integer valueOf = Integer.valueOf(atomicInteger4.get());
                                    jv9 jv9Var2 = jv9.this;
                                    ArrayList arrayList14 = jv9Var2.b;
                                    if (arrayList14.contains(valueOf)) {
                                        arrayList14.remove(valueOf);
                                        int incrementAndGet = atomicInteger5.incrementAndGet();
                                        ArrayList arrayList15 = arrayList12;
                                        if (incrementAndGet == arrayList15.size()) {
                                            for (int i11 = 0; i11 < arrayList15.size(); i11++) {
                                                RequestDelegate requestDelegate = (RequestDelegate) ((Pair) arrayList15.get(i11)).second;
                                                Pair pair2 = (Pair) arrayList13.get(i11);
                                                if (pair2 != null) {
                                                    requestDelegate.run((TLObject) pair2.first, (bvb) pair2.second);
                                                }
                                            }
                                            jv9Var2.i();
                                            ArrayList arrayList16 = jv9Var2.k;
                                            if (arrayList16 != null) {
                                                jv9Var2.f(arrayList16, jv9Var2.l);
                                            }
                                            ArrayList arrayList17 = jv9Var2.d;
                                            ArrayList arrayList18 = jv9Var2.e;
                                            xj6 xj6Var4 = jv9Var2.f;
                                            iv9 iv9Var = jv9Var2.a;
                                            if (iv9Var != null) {
                                                xj6 o1 = iv9Var.o1();
                                                if (o1 != null) {
                                                    int m = o1.m();
                                                    for (int i12 = 0; i12 < m; i12++) {
                                                        w8d w8dVar = (w8d) xj6Var4.f(o1.j(i12));
                                                        if (w8dVar != null) {
                                                            arrayList18.remove(w8dVar);
                                                            arrayList17.remove(w8dVar);
                                                            xj6Var4.l(w8dVar.id);
                                                        }
                                                    }
                                                }
                                                xj6 J0 = jv9Var2.a.J0();
                                                if (J0 != null) {
                                                    int m2 = J0.m();
                                                    for (int i13 = 0; i13 < m2; i13++) {
                                                        w8d w8dVar2 = (w8d) xj6Var4.f(J0.j(i13));
                                                        if (w8dVar2 != null) {
                                                            arrayList18.remove(w8dVar2);
                                                            arrayList17.remove(w8dVar2);
                                                            xj6Var4.l(w8dVar2.id);
                                                        }
                                                    }
                                                }
                                            }
                                            jv9Var2.a.x(i10);
                                            Runnable runnable3 = runnable2;
                                            if (runnable3 != null) {
                                                runnable3.run();
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    }));
                    arrayList.add(Integer.valueOf(atomicInteger2.get()));
                    i4 = i8 + 1;
                    arrayList6 = arrayList10;
                    atomicInteger = atomicInteger3;
                    arrayList8 = arrayList9;
                }
                if (z10) {
                    return;
                }
                this.a.x(i2);
                return;
            }
            t5e t5eVar = new t5e();
            t5eVar.q = str;
            t5eVar.limit = 20;
            z9 = z8;
            arrayList6.add(new Pair(t5eVar, new RequestDelegate() { // from class: dv9
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, bvb bvbVar) {
                    boolean z12;
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    xj6 xj6Var4;
                    jlb jlbVar;
                    w8d w8dVar;
                    jid jidVar;
                    xj6 xj6Var5;
                    ArrayList<ylc> arrayList11;
                    boolean z16;
                    jlb jlbVar2;
                    w8d w8dVar2;
                    xj6 xj6Var6;
                    jv9 jv9Var = jv9.this;
                    boolean z17 = jv9Var.o;
                    int i9 = jv9Var.m;
                    ArrayList arrayList12 = jv9Var.d;
                    ArrayList arrayList13 = jv9Var.e;
                    xj6 xj6Var7 = jv9Var.f;
                    if (jv9Var.a.X1(i2) && bvbVar == null) {
                        jid jidVar2 = (jid) tLObject;
                        arrayList13.clear();
                        xj6Var7.b();
                        arrayList12.clear();
                        rd7.w1(i9).h4(jidVar2.chats, false);
                        rd7.w1(i9).o4(jidVar2.users, false);
                        hg7.c0(i9).s1(jidVar2.users, jidVar2.chats, true, true);
                        xj6 xj6Var8 = new xj6();
                        xj6 xj6Var9 = new xj6();
                        for (int i10 = 0; i10 < jidVar2.chats.size(); i10++) {
                            jlb jlbVar3 = jidVar2.chats.get(i10);
                            xj6Var8.k(jlbVar3.id, jlbVar3);
                        }
                        for (int i11 = 0; i11 < jidVar2.users.size(); i11++) {
                            w8d w8dVar3 = jidVar2.users.get(i11);
                            xj6Var9.k(w8dVar3.id, w8dVar3);
                        }
                        int i12 = 0;
                        while (true) {
                            z12 = z2;
                            z13 = z5;
                            z14 = z3;
                            z15 = z4;
                            if (i12 >= 2) {
                                break;
                            }
                            if (i12 != 0) {
                                arrayList11 = jidVar2.results;
                            } else if (z17) {
                                arrayList11 = jidVar2.my_results;
                            } else {
                                z16 = z17;
                                i12++;
                                xj6Var8 = xj6Var8;
                                z17 = z16;
                            }
                            z16 = z17;
                            int i13 = 0;
                            while (i13 < arrayList11.size()) {
                                ylc ylcVar = arrayList11.get(i13);
                                boolean z18 = z15;
                                int i14 = i13;
                                long j3 = ylcVar.user_id;
                                if (j3 != 0) {
                                    w8dVar2 = (w8d) xj6Var9.f(j3);
                                    jlbVar2 = null;
                                } else {
                                    long j4 = ylcVar.chat_id;
                                    if (j4 != 0) {
                                        jlbVar2 = (jlb) xj6Var8.f(j4);
                                    } else {
                                        long j5 = ylcVar.channel_id;
                                        if (j5 != 0) {
                                            jlbVar2 = (jlb) xj6Var8.f(j5);
                                        } else {
                                            jlbVar2 = null;
                                            w8dVar2 = null;
                                        }
                                    }
                                    w8dVar2 = null;
                                }
                                if (jlbVar2 != null) {
                                    if (z12 && ((!z13 || lc2.b(jlbVar2)) && ((jv9Var.p || !lc2.r0(jlbVar2)) && jv9Var.d(jlbVar2)))) {
                                        arrayList13.add(jlbVar2);
                                        xj6Var7.k(-jlbVar2.id, jlbVar2);
                                    }
                                } else if (w8dVar2 != null && !z13 && ((z14 || !w8dVar2.bot) && ((z18 || !w8dVar2.self) && ((jv9Var.p || i12 != 1 || w8dVar2.contact) && jv9Var.d(w8dVar2))))) {
                                    arrayList13.add(w8dVar2);
                                    xj6Var6 = xj6Var8;
                                    xj6Var7.k(w8dVar2.id, w8dVar2);
                                    xj6Var8 = xj6Var6;
                                    i13 = i14 + 1;
                                    z15 = z18;
                                }
                                xj6Var6 = xj6Var8;
                                xj6Var8 = xj6Var6;
                                i13 = i14 + 1;
                                z15 = z18;
                            }
                            i12++;
                            xj6Var8 = xj6Var8;
                            z17 = z16;
                        }
                        xj6 xj6Var10 = xj6Var8;
                        if (!z17) {
                            int i15 = 0;
                            while (i15 < jidVar2.my_results.size()) {
                                ylc ylcVar2 = jidVar2.my_results.get(i15);
                                long j6 = ylcVar2.user_id;
                                if (j6 != 0) {
                                    xj6Var4 = xj6Var10;
                                    w8dVar = (w8d) xj6Var9.f(j6);
                                    jlbVar = null;
                                } else {
                                    long j7 = ylcVar2.chat_id;
                                    if (j7 != 0) {
                                        xj6Var4 = xj6Var10;
                                        jlbVar = (jlb) xj6Var4.f(j7);
                                    } else {
                                        xj6Var4 = xj6Var10;
                                        long j8 = ylcVar2.channel_id;
                                        if (j8 != 0) {
                                            jlbVar = (jlb) xj6Var4.f(j8);
                                        } else {
                                            jlbVar = null;
                                            w8dVar = null;
                                        }
                                    }
                                    w8dVar = null;
                                }
                                long j9 = j2;
                                if (jlbVar == null) {
                                    jidVar = jidVar2;
                                    xj6Var5 = xj6Var9;
                                    if (w8dVar != null && !z13 && ((z14 || !w8dVar.bot) && ((z15 || !w8dVar.self) && w8dVar.id != j9 && jv9Var.d(w8dVar)))) {
                                        arrayList12.add(w8dVar);
                                        xj6Var7.k(w8dVar.id, w8dVar);
                                    }
                                } else if (!z12 || (z13 && !lc2.b(jlbVar))) {
                                    jidVar = jidVar2;
                                    xj6Var5 = xj6Var9;
                                } else {
                                    jidVar = jidVar2;
                                    xj6Var5 = xj6Var9;
                                    if ((-jlbVar.id) != j9 && jv9Var.d(jlbVar)) {
                                        arrayList12.add(jlbVar);
                                        xj6Var7.k(-jlbVar.id, jlbVar);
                                    }
                                }
                                i15++;
                                jidVar2 = jidVar;
                                xj6Var9 = xj6Var5;
                                xj6Var10 = xj6Var4;
                            }
                        }
                        jv9Var.c = str.toLowerCase();
                    }
                }
            }));
        }
        z10 = z9;
        if (!z5) {
            arrayList5.clear();
            xj6Var3.b();
            String i72 = x98.i(str, false);
            ArrayList arrayList72 = wu2.r(i3).i0;
            size = arrayList72.size();
            z11 = false;
            while (i5 < size) {
            }
            if (!z11) {
            }
            z10 = false;
        }
        AtomicInteger atomicInteger4 = new AtomicInteger(0);
        ArrayList arrayList82 = new ArrayList();
        i4 = 0;
        while (i4 < arrayList6.size()) {
        }
        if (z10) {
        }
    }

    public final void i() {
        xj6 xj6Var = this.f;
        if (xj6Var.m() != 0) {
            xj6 xj6Var2 = this.h;
            int m = xj6Var2.m();
            for (int i = 0; i < m; i++) {
                w8d w8dVar = (w8d) xj6Var.f(xj6Var2.j(i));
                if (w8dVar != null) {
                    this.e.remove(w8dVar);
                    this.d.remove(w8dVar);
                    xj6Var.l(w8dVar.id);
                }
            }
        }
    }
}
