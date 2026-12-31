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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class sz9 {
    public rz9 a;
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
    public final bm6 f = new bm6();
    public final ArrayList g = new ArrayList();
    public final bm6 h = new bm6();
    public final bm6 i = new bm6();
    public final ArrayList j = new ArrayList();
    public final int m = zhf.w0;
    public boolean p = true;
    public boolean s = false;

    public sz9(boolean z) {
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
                qz9 qz9Var = (qz9) this.r.get(charSequence2);
                if (qz9Var == null) {
                    qz9Var = new qz9();
                    qz9Var.a = charSequence2;
                    this.r.put(charSequence2, qz9Var);
                } else {
                    this.q.remove(qz9Var);
                }
                qz9Var.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, qz9Var);
                z = true;
            }
            if (z) {
                wi7.c0(this.m).a.b(new cj9(this, this.q, (byte) 24));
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
        wi7.c0(this.m).a.b(new pz9(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        return this.b.size() > 0;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        iqb iqbVar;
        this.k = arrayList;
        this.l = arrayList2;
        bm6 bm6Var = this.f;
        if (bm6Var.m() != 0) {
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
                if (obj instanceof hn3) {
                    obj = ((hn3) obj).a;
                }
                if (obj instanceof rha) {
                    obj = ((rha) obj).b;
                }
                boolean z = obj instanceof s8d;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    s8d s8dVar = (s8d) obj;
                    s8d s8dVar2 = (s8d) bm6Var.f(s8dVar.id);
                    if (s8dVar2 != null) {
                        arrayList4.remove(s8dVar2);
                        arrayList3.remove(s8dVar2);
                        bm6Var.l(s8dVar2.id);
                    }
                    long j = s8dVar.id;
                    bm6 bm6Var2 = this.h;
                    TLObject tLObject = (TLObject) bm6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        bm6Var2.l(s8dVar.id);
                    }
                    long j2 = s8dVar.id;
                    bm6 bm6Var3 = this.i;
                    Object f = bm6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        bm6Var3.l(s8dVar.id);
                    }
                } else if ((obj instanceof iqb) && (iqbVar = (iqb) bm6Var.f(-((iqb) obj).id)) != null) {
                    arrayList4.remove(iqbVar);
                    arrayList3.remove(iqbVar);
                    bm6Var.l(-iqbVar.id);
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
        cqb hqbVar;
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
        bm6 bm6Var = this.f;
        ArrayList arrayList3 = this.e;
        bm6 bm6Var2 = this.h;
        ArrayList arrayList4 = this.g;
        bm6 bm6Var3 = this.i;
        ArrayList arrayList5 = this.j;
        if (str == null) {
            arrayList4.clear();
            bm6Var2.b();
            arrayList3.clear();
            bm6Var.b();
            arrayList2.clear();
            arrayList5.clear();
            bm6Var3.b();
            this.a.r(i2);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        if (str.length() > 0) {
            if (j != 0) {
                w2e w2eVar = new w2e();
                if (i == 1) {
                    hqbVar = new dqb((byte) 0);
                    w2eVar.filter = hqbVar;
                } else if (i == 3) {
                    hqbVar = new dqb((byte) 1);
                    w2eVar.filter = hqbVar;
                } else if (i == 0) {
                    hqbVar = new dqb((byte) 2);
                    w2eVar.filter = hqbVar;
                } else {
                    hqbVar = new hqb();
                    w2eVar.filter = hqbVar;
                }
                hqbVar.q = str;
                w2eVar.limit = 50;
                w2eVar.offset = 0;
                w2eVar.channel = gg7.w1(i3).j1(j);
                arrayList6.add(new Pair(w2eVar, new vj1((Object) this, (Object) str, z4, (byte) 14)));
            } else {
                this.n = str.toLowerCase();
            }
            z8 = false;
            z7 = true;
        } else {
            z7 = true;
            arrayList4.clear();
            bm6Var2.b();
            z8 = true;
        }
        if (!z) {
            z9 = z8;
        } else {
            if (str.length() <= 0) {
                arrayList3.clear();
                bm6Var.b();
                arrayList2.clear();
                z10 = false;
                if (!z5 && z6 && str.startsWith("+") && str.length() > 3) {
                    arrayList5.clear();
                    bm6Var3.b();
                    String i7 = oc8.i(str, false);
                    ArrayList arrayList7 = uv2.r(i3).i0;
                    size = arrayList7.size();
                    z11 = false;
                    for (i5 = 0; i5 < size; i5++) {
                        s8d b2 = gg7.w1(i3).b2(Long.valueOf(((jub) arrayList7.get(i5)).user_id));
                        if (b2 != null && (str2 = b2.phone) != null && str2.startsWith(i7)) {
                            if (!z11) {
                                z11 = b2.phone.length() == i7.length() ? z7 : false;
                            }
                            arrayList5.add(b2);
                            bm6Var3.k(b2.id, b2);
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
                    atomicInteger2.set(ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate() { // from class: nz9
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final jxb jxbVar) {
                            final sz9 sz9Var = sz9.this;
                            final ArrayList arrayList11 = arrayList9;
                            final int i9 = i8;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            final AtomicInteger atomicInteger5 = atomicInteger3;
                            final ArrayList arrayList12 = arrayList10;
                            final int i10 = i2;
                            final Runnable runnable2 = runnable;
                            pm.h3(new Runnable() { // from class: oz9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Pair pair = new Pair(tLObject, jxbVar);
                                    ArrayList arrayList13 = arrayList11;
                                    arrayList13.set(i9, pair);
                                    Integer valueOf = Integer.valueOf(atomicInteger4.get());
                                    sz9 sz9Var2 = sz9.this;
                                    ArrayList arrayList14 = sz9Var2.b;
                                    if (arrayList14.contains(valueOf)) {
                                        arrayList14.remove(valueOf);
                                        int incrementAndGet = atomicInteger5.incrementAndGet();
                                        ArrayList arrayList15 = arrayList12;
                                        if (incrementAndGet == arrayList15.size()) {
                                            for (int i11 = 0; i11 < arrayList15.size(); i11++) {
                                                RequestDelegate requestDelegate = (RequestDelegate) ((Pair) arrayList15.get(i11)).second;
                                                Pair pair2 = (Pair) arrayList13.get(i11);
                                                if (pair2 != null) {
                                                    requestDelegate.run((TLObject) pair2.first, (jxb) pair2.second);
                                                }
                                            }
                                            sz9Var2.i();
                                            ArrayList arrayList16 = sz9Var2.k;
                                            if (arrayList16 != null) {
                                                sz9Var2.f(arrayList16, sz9Var2.l);
                                            }
                                            ArrayList arrayList17 = sz9Var2.d;
                                            ArrayList arrayList18 = sz9Var2.e;
                                            bm6 bm6Var4 = sz9Var2.f;
                                            rz9 rz9Var = sz9Var2.a;
                                            if (rz9Var != null) {
                                                bm6 o0 = rz9Var.o0();
                                                if (o0 != null) {
                                                    int m = o0.m();
                                                    for (int i12 = 0; i12 < m; i12++) {
                                                        s8d s8dVar = (s8d) bm6Var4.f(o0.j(i12));
                                                        if (s8dVar != null) {
                                                            arrayList18.remove(s8dVar);
                                                            arrayList17.remove(s8dVar);
                                                            bm6Var4.l(s8dVar.id);
                                                        }
                                                    }
                                                }
                                                bm6 V = sz9Var2.a.V();
                                                if (V != null) {
                                                    int m2 = V.m();
                                                    for (int i13 = 0; i13 < m2; i13++) {
                                                        s8d s8dVar2 = (s8d) bm6Var4.f(V.j(i13));
                                                        if (s8dVar2 != null) {
                                                            arrayList18.remove(s8dVar2);
                                                            arrayList17.remove(s8dVar2);
                                                            bm6Var4.l(s8dVar2.id);
                                                        }
                                                    }
                                                }
                                            }
                                            sz9Var2.a.r(i10);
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
                this.a.r(i2);
                return;
            }
            o5e o5eVar = new o5e();
            o5eVar.q = str;
            o5eVar.limit = 20;
            z9 = z8;
            arrayList6.add(new Pair(o5eVar, new RequestDelegate() { // from class: mz9
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, jxb jxbVar) {
                    boolean z12;
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    bm6 bm6Var4;
                    iqb iqbVar;
                    s8d s8dVar;
                    fid fidVar;
                    bm6 bm6Var5;
                    ArrayList<bnc> arrayList11;
                    boolean z16;
                    iqb iqbVar2;
                    s8d s8dVar2;
                    bm6 bm6Var6;
                    sz9 sz9Var = sz9.this;
                    boolean z17 = sz9Var.o;
                    int i9 = sz9Var.m;
                    ArrayList arrayList12 = sz9Var.d;
                    ArrayList arrayList13 = sz9Var.e;
                    bm6 bm6Var7 = sz9Var.f;
                    if (sz9Var.a.k1(i2) && jxbVar == null) {
                        fid fidVar2 = (fid) tLObject;
                        arrayList13.clear();
                        bm6Var7.b();
                        arrayList12.clear();
                        gg7.w1(i9).h4(fidVar2.chats, false);
                        gg7.w1(i9).o4(fidVar2.users, false);
                        wi7.c0(i9).s1(fidVar2.users, fidVar2.chats, true, true);
                        bm6 bm6Var8 = new bm6();
                        bm6 bm6Var9 = new bm6();
                        for (int i10 = 0; i10 < fidVar2.chats.size(); i10++) {
                            iqb iqbVar3 = fidVar2.chats.get(i10);
                            bm6Var8.k(iqbVar3.id, iqbVar3);
                        }
                        for (int i11 = 0; i11 < fidVar2.users.size(); i11++) {
                            s8d s8dVar3 = fidVar2.users.get(i11);
                            bm6Var9.k(s8dVar3.id, s8dVar3);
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
                                arrayList11 = fidVar2.results;
                            } else if (z17) {
                                arrayList11 = fidVar2.my_results;
                            } else {
                                z16 = z17;
                                i12++;
                                bm6Var8 = bm6Var8;
                                z17 = z16;
                            }
                            z16 = z17;
                            int i13 = 0;
                            while (i13 < arrayList11.size()) {
                                bnc bncVar = arrayList11.get(i13);
                                boolean z18 = z15;
                                int i14 = i13;
                                long j3 = bncVar.user_id;
                                if (j3 != 0) {
                                    s8dVar2 = (s8d) bm6Var9.f(j3);
                                    iqbVar2 = null;
                                } else {
                                    long j4 = bncVar.chat_id;
                                    if (j4 != 0) {
                                        iqbVar2 = (iqb) bm6Var8.f(j4);
                                    } else {
                                        long j5 = bncVar.channel_id;
                                        if (j5 != 0) {
                                            iqbVar2 = (iqb) bm6Var8.f(j5);
                                        } else {
                                            iqbVar2 = null;
                                            s8dVar2 = null;
                                        }
                                    }
                                    s8dVar2 = null;
                                }
                                if (iqbVar2 != null) {
                                    if (z12 && ((!z13 || gd2.b(iqbVar2)) && ((sz9Var.p || !gd2.r0(iqbVar2)) && sz9Var.d(iqbVar2)))) {
                                        arrayList13.add(iqbVar2);
                                        bm6Var7.k(-iqbVar2.id, iqbVar2);
                                    }
                                } else if (s8dVar2 != null && !z13 && ((z14 || !s8dVar2.bot) && ((z18 || !s8dVar2.self) && ((sz9Var.p || i12 != 1 || s8dVar2.contact) && sz9Var.d(s8dVar2))))) {
                                    arrayList13.add(s8dVar2);
                                    bm6Var6 = bm6Var8;
                                    bm6Var7.k(s8dVar2.id, s8dVar2);
                                    bm6Var8 = bm6Var6;
                                    i13 = i14 + 1;
                                    z15 = z18;
                                }
                                bm6Var6 = bm6Var8;
                                bm6Var8 = bm6Var6;
                                i13 = i14 + 1;
                                z15 = z18;
                            }
                            i12++;
                            bm6Var8 = bm6Var8;
                            z17 = z16;
                        }
                        bm6 bm6Var10 = bm6Var8;
                        if (!z17) {
                            int i15 = 0;
                            while (i15 < fidVar2.my_results.size()) {
                                bnc bncVar2 = fidVar2.my_results.get(i15);
                                long j6 = bncVar2.user_id;
                                if (j6 != 0) {
                                    bm6Var4 = bm6Var10;
                                    s8dVar = (s8d) bm6Var9.f(j6);
                                    iqbVar = null;
                                } else {
                                    long j7 = bncVar2.chat_id;
                                    if (j7 != 0) {
                                        bm6Var4 = bm6Var10;
                                        iqbVar = (iqb) bm6Var4.f(j7);
                                    } else {
                                        bm6Var4 = bm6Var10;
                                        long j8 = bncVar2.channel_id;
                                        if (j8 != 0) {
                                            iqbVar = (iqb) bm6Var4.f(j8);
                                        } else {
                                            iqbVar = null;
                                            s8dVar = null;
                                        }
                                    }
                                    s8dVar = null;
                                }
                                long j9 = j2;
                                if (iqbVar == null) {
                                    fidVar = fidVar2;
                                    bm6Var5 = bm6Var9;
                                    if (s8dVar != null && !z13 && ((z14 || !s8dVar.bot) && ((z15 || !s8dVar.self) && s8dVar.id != j9 && sz9Var.d(s8dVar)))) {
                                        arrayList12.add(s8dVar);
                                        bm6Var7.k(s8dVar.id, s8dVar);
                                    }
                                } else if (!z12 || (z13 && !gd2.b(iqbVar))) {
                                    fidVar = fidVar2;
                                    bm6Var5 = bm6Var9;
                                } else {
                                    fidVar = fidVar2;
                                    bm6Var5 = bm6Var9;
                                    if ((-iqbVar.id) != j9 && sz9Var.d(iqbVar)) {
                                        arrayList12.add(iqbVar);
                                        bm6Var7.k(-iqbVar.id, iqbVar);
                                    }
                                }
                                i15++;
                                fidVar2 = fidVar;
                                bm6Var9 = bm6Var5;
                                bm6Var10 = bm6Var4;
                            }
                        }
                        sz9Var.c = str.toLowerCase();
                    }
                }
            }));
        }
        z10 = z9;
        if (!z5) {
            arrayList5.clear();
            bm6Var3.b();
            String i72 = oc8.i(str, false);
            ArrayList arrayList72 = uv2.r(i3).i0;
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
        bm6 bm6Var = this.f;
        if (bm6Var.m() != 0) {
            bm6 bm6Var2 = this.h;
            int m = bm6Var2.m();
            for (int i = 0; i < m; i++) {
                s8d s8dVar = (s8d) bm6Var.f(bm6Var2.j(i));
                if (s8dVar != null) {
                    this.e.remove(s8dVar);
                    this.d.remove(s8dVar);
                    bm6Var.l(s8dVar.id);
                }
            }
        }
    }
}
