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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class v3a {
    public u3a a;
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
    public final xo6 f = new xo6();
    public final ArrayList g = new ArrayList();
    public final xo6 h = new xo6();
    public final xo6 i = new xo6();
    public final ArrayList j = new ArrayList();
    public final int m = b6f.w0;
    public boolean p = true;
    public boolean s = false;

    public v3a(boolean z) {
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
                t3a t3aVar = (t3a) this.r.get(charSequence2);
                if (t3aVar == null) {
                    t3aVar = new t3a();
                    t3aVar.a = charSequence2;
                    this.r.put(charSequence2, t3aVar);
                } else {
                    this.q.remove(t3aVar);
                }
                t3aVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, t3aVar);
                z = true;
            }
            if (z) {
                xl7.b0(this.m).a.b(new or9(this, this.q, (byte) 19));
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
        xl7.b0(this.m).a.b(new s3a(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        return this.b.size() > 0;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        tub tubVar;
        this.k = arrayList;
        this.l = arrayList2;
        xo6 xo6Var = this.f;
        if (xo6Var.m() != 0) {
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
                if (obj instanceof wo3) {
                    obj = ((wo3) obj).a;
                }
                if (obj instanceof gma) {
                    obj = ((gma) obj).b;
                }
                boolean z = obj instanceof qzc;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    qzc qzcVar = (qzc) obj;
                    qzc qzcVar2 = (qzc) xo6Var.f(qzcVar.id);
                    if (qzcVar2 != null) {
                        arrayList4.remove(qzcVar2);
                        arrayList3.remove(qzcVar2);
                        xo6Var.l(qzcVar2.id);
                    }
                    long j = qzcVar.id;
                    xo6 xo6Var2 = this.h;
                    TLObject tLObject = (TLObject) xo6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        xo6Var2.l(qzcVar.id);
                    }
                    long j2 = qzcVar.id;
                    xo6 xo6Var3 = this.i;
                    Object f = xo6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        xo6Var3.l(qzcVar.id);
                    }
                } else if ((obj instanceof tub) && (tubVar = (tub) xo6Var.f(-((tub) obj).id)) != null) {
                    arrayList4.remove(tubVar);
                    arrayList3.remove(tubVar);
                    xo6Var.l(-tubVar.id);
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
        nub subVar;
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
        xo6 xo6Var = this.f;
        ArrayList arrayList3 = this.e;
        xo6 xo6Var2 = this.h;
        ArrayList arrayList4 = this.g;
        xo6 xo6Var3 = this.i;
        ArrayList arrayList5 = this.j;
        if (str == null) {
            arrayList4.clear();
            xo6Var2.b();
            arrayList3.clear();
            xo6Var.b();
            arrayList2.clear();
            arrayList5.clear();
            xo6Var3.b();
            this.a.q(i2);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        if (str.length() > 0) {
            if (j != 0) {
                zqd zqdVar = new zqd();
                if (i == 1) {
                    subVar = new oub((byte) 0);
                    zqdVar.filter = subVar;
                } else if (i == 3) {
                    subVar = new oub((byte) 1);
                    zqdVar.filter = subVar;
                } else if (i == 0) {
                    subVar = new oub((byte) 2);
                    zqdVar.filter = subVar;
                } else {
                    subVar = new sub();
                    zqdVar.filter = subVar;
                }
                subVar.q = str;
                zqdVar.limit = 50;
                zqdVar.offset = 0;
                zqdVar.channel = gj7.w1(i3).j1(j);
                arrayList6.add(new Pair(zqdVar, new lk1((Object) this, (Object) str, z4, (byte) 14)));
            } else {
                this.n = str.toLowerCase();
            }
            z8 = false;
            z7 = true;
        } else {
            z7 = true;
            arrayList4.clear();
            xo6Var2.b();
            z8 = true;
        }
        if (!z) {
            z9 = z8;
        } else {
            if (str.length() <= 0) {
                arrayList3.clear();
                xo6Var.b();
                arrayList2.clear();
                z10 = false;
                if (!z5 && z6 && str.startsWith("+") && str.length() > 3) {
                    arrayList5.clear();
                    xo6Var3.b();
                    String i7 = sf8.i(str, false);
                    ArrayList arrayList7 = hx2.r(i3).i0;
                    size = arrayList7.size();
                    z11 = false;
                    for (i5 = 0; i5 < size; i5++) {
                        qzc b2 = gj7.w1(i3).b2(Long.valueOf(((rxb) arrayList7.get(i5)).user_id));
                        if (b2 != null && (str2 = b2.phone) != null && str2.startsWith(i7)) {
                            if (!z11) {
                                z11 = b2.phone.length() == i7.length() ? z7 : false;
                            }
                            arrayList5.add(b2);
                            xo6Var3.k(b2.id, b2);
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
                    atomicInteger2.set(ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate() { // from class: q3a
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            final v3a v3aVar = v3a.this;
                            final ArrayList arrayList11 = arrayList9;
                            final int i9 = i8;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            final AtomicInteger atomicInteger5 = atomicInteger3;
                            final ArrayList arrayList12 = arrayList10;
                            final int i10 = i2;
                            final Runnable runnable2 = runnable;
                            nm.h3(new Runnable() { // from class: r3a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Pair pair = new Pair(tLObject, tL_error);
                                    ArrayList arrayList13 = arrayList11;
                                    arrayList13.set(i9, pair);
                                    Integer valueOf = Integer.valueOf(atomicInteger4.get());
                                    v3a v3aVar2 = v3a.this;
                                    ArrayList arrayList14 = v3aVar2.b;
                                    if (arrayList14.contains(valueOf)) {
                                        arrayList14.remove(valueOf);
                                        int incrementAndGet = atomicInteger5.incrementAndGet();
                                        ArrayList arrayList15 = arrayList12;
                                        if (incrementAndGet == arrayList15.size()) {
                                            for (int i11 = 0; i11 < arrayList15.size(); i11++) {
                                                RequestDelegate requestDelegate = (RequestDelegate) ((Pair) arrayList15.get(i11)).second;
                                                Pair pair2 = (Pair) arrayList13.get(i11);
                                                if (pair2 != null) {
                                                    requestDelegate.run((TLObject) pair2.first, (TLRPC.TL_error) pair2.second);
                                                }
                                            }
                                            v3aVar2.i();
                                            ArrayList arrayList16 = v3aVar2.k;
                                            if (arrayList16 != null) {
                                                v3aVar2.f(arrayList16, v3aVar2.l);
                                            }
                                            ArrayList arrayList17 = v3aVar2.d;
                                            ArrayList arrayList18 = v3aVar2.e;
                                            xo6 xo6Var4 = v3aVar2.f;
                                            u3a u3aVar = v3aVar2.a;
                                            if (u3aVar != null) {
                                                xo6 L0 = u3aVar.L0();
                                                if (L0 != null) {
                                                    int m = L0.m();
                                                    for (int i12 = 0; i12 < m; i12++) {
                                                        qzc qzcVar = (qzc) xo6Var4.f(L0.j(i12));
                                                        if (qzcVar != null) {
                                                            arrayList18.remove(qzcVar);
                                                            arrayList17.remove(qzcVar);
                                                            xo6Var4.l(qzcVar.id);
                                                        }
                                                    }
                                                }
                                                xo6 r0 = v3aVar2.a.r0();
                                                if (r0 != null) {
                                                    int m2 = r0.m();
                                                    for (int i13 = 0; i13 < m2; i13++) {
                                                        qzc qzcVar2 = (qzc) xo6Var4.f(r0.j(i13));
                                                        if (qzcVar2 != null) {
                                                            arrayList18.remove(qzcVar2);
                                                            arrayList17.remove(qzcVar2);
                                                            xo6Var4.l(qzcVar2.id);
                                                        }
                                                    }
                                                }
                                            }
                                            v3aVar2.a.q(i10);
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
                this.a.q(i2);
                return;
            }
            rtd rtdVar = new rtd();
            rtdVar.q = str;
            rtdVar.limit = 20;
            z9 = z8;
            arrayList6.add(new Pair(rtdVar, new RequestDelegate() { // from class: p3a
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    boolean z12;
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    xo6 xo6Var4;
                    tub tubVar;
                    qzc qzcVar;
                    j7d j7dVar;
                    xo6 xo6Var5;
                    ArrayList<cic> arrayList11;
                    boolean z16;
                    tub tubVar2;
                    qzc qzcVar2;
                    xo6 xo6Var6;
                    v3a v3aVar = v3a.this;
                    boolean z17 = v3aVar.o;
                    int i9 = v3aVar.m;
                    ArrayList arrayList12 = v3aVar.d;
                    ArrayList arrayList13 = v3aVar.e;
                    xo6 xo6Var7 = v3aVar.f;
                    if (v3aVar.a.l1(i2) && tL_error == null) {
                        j7d j7dVar2 = (j7d) tLObject;
                        arrayList13.clear();
                        xo6Var7.b();
                        arrayList12.clear();
                        gj7.w1(i9).j4(j7dVar2.chats, false);
                        gj7.w1(i9).q4(j7dVar2.users, false);
                        xl7.b0(i9).r1(j7dVar2.users, j7dVar2.chats, true, true);
                        xo6 xo6Var8 = new xo6();
                        xo6 xo6Var9 = new xo6();
                        for (int i10 = 0; i10 < j7dVar2.chats.size(); i10++) {
                            tub tubVar3 = j7dVar2.chats.get(i10);
                            xo6Var8.k(tubVar3.id, tubVar3);
                        }
                        for (int i11 = 0; i11 < j7dVar2.users.size(); i11++) {
                            qzc qzcVar3 = j7dVar2.users.get(i11);
                            xo6Var9.k(qzcVar3.id, qzcVar3);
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
                                arrayList11 = j7dVar2.results;
                            } else if (z17) {
                                arrayList11 = j7dVar2.my_results;
                            } else {
                                z16 = z17;
                                i12++;
                                xo6Var8 = xo6Var8;
                                z17 = z16;
                            }
                            z16 = z17;
                            int i13 = 0;
                            while (i13 < arrayList11.size()) {
                                cic cicVar = arrayList11.get(i13);
                                boolean z18 = z15;
                                int i14 = i13;
                                long j3 = cicVar.user_id;
                                if (j3 != 0) {
                                    qzcVar2 = (qzc) xo6Var9.f(j3);
                                    tubVar2 = null;
                                } else {
                                    long j4 = cicVar.chat_id;
                                    if (j4 != 0) {
                                        tubVar2 = (tub) xo6Var8.f(j4);
                                    } else {
                                        long j5 = cicVar.channel_id;
                                        if (j5 != 0) {
                                            tubVar2 = (tub) xo6Var8.f(j5);
                                        } else {
                                            tubVar2 = null;
                                            qzcVar2 = null;
                                        }
                                    }
                                    qzcVar2 = null;
                                }
                                if (tubVar2 != null) {
                                    if (z12 && ((!z13 || pe2.b(tubVar2)) && ((v3aVar.p || !pe2.r0(tubVar2)) && v3aVar.d(tubVar2)))) {
                                        arrayList13.add(tubVar2);
                                        xo6Var7.k(-tubVar2.id, tubVar2);
                                    }
                                } else if (qzcVar2 != null && !z13 && ((z14 || !qzcVar2.bot) && ((z18 || !qzcVar2.self) && ((v3aVar.p || i12 != 1 || qzcVar2.contact) && v3aVar.d(qzcVar2))))) {
                                    arrayList13.add(qzcVar2);
                                    xo6Var6 = xo6Var8;
                                    xo6Var7.k(qzcVar2.id, qzcVar2);
                                    xo6Var8 = xo6Var6;
                                    i13 = i14 + 1;
                                    z15 = z18;
                                }
                                xo6Var6 = xo6Var8;
                                xo6Var8 = xo6Var6;
                                i13 = i14 + 1;
                                z15 = z18;
                            }
                            i12++;
                            xo6Var8 = xo6Var8;
                            z17 = z16;
                        }
                        xo6 xo6Var10 = xo6Var8;
                        if (!z17) {
                            int i15 = 0;
                            while (i15 < j7dVar2.my_results.size()) {
                                cic cicVar2 = j7dVar2.my_results.get(i15);
                                long j6 = cicVar2.user_id;
                                if (j6 != 0) {
                                    xo6Var4 = xo6Var10;
                                    qzcVar = (qzc) xo6Var9.f(j6);
                                    tubVar = null;
                                } else {
                                    long j7 = cicVar2.chat_id;
                                    if (j7 != 0) {
                                        xo6Var4 = xo6Var10;
                                        tubVar = (tub) xo6Var4.f(j7);
                                    } else {
                                        xo6Var4 = xo6Var10;
                                        long j8 = cicVar2.channel_id;
                                        if (j8 != 0) {
                                            tubVar = (tub) xo6Var4.f(j8);
                                        } else {
                                            tubVar = null;
                                            qzcVar = null;
                                        }
                                    }
                                    qzcVar = null;
                                }
                                long j9 = j2;
                                if (tubVar == null) {
                                    j7dVar = j7dVar2;
                                    xo6Var5 = xo6Var9;
                                    if (qzcVar != null && !z13 && ((z14 || !qzcVar.bot) && ((z15 || !qzcVar.self) && qzcVar.id != j9 && v3aVar.d(qzcVar)))) {
                                        arrayList12.add(qzcVar);
                                        xo6Var7.k(qzcVar.id, qzcVar);
                                    }
                                } else if (!z12 || (z13 && !pe2.b(tubVar))) {
                                    j7dVar = j7dVar2;
                                    xo6Var5 = xo6Var9;
                                } else {
                                    j7dVar = j7dVar2;
                                    xo6Var5 = xo6Var9;
                                    if ((-tubVar.id) != j9 && v3aVar.d(tubVar)) {
                                        arrayList12.add(tubVar);
                                        xo6Var7.k(-tubVar.id, tubVar);
                                    }
                                }
                                i15++;
                                j7dVar2 = j7dVar;
                                xo6Var9 = xo6Var5;
                                xo6Var10 = xo6Var4;
                            }
                        }
                        v3aVar.c = str.toLowerCase();
                    }
                }
            }));
        }
        z10 = z9;
        if (!z5) {
            arrayList5.clear();
            xo6Var3.b();
            String i72 = sf8.i(str, false);
            ArrayList arrayList72 = hx2.r(i3).i0;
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
        xo6 xo6Var = this.f;
        if (xo6Var.m() != 0) {
            xo6 xo6Var2 = this.h;
            int m = xo6Var2.m();
            for (int i = 0; i < m; i++) {
                qzc qzcVar = (qzc) xo6Var.f(xo6Var2.j(i));
                if (qzcVar != null) {
                    this.e.remove(qzcVar);
                    this.d.remove(qzcVar);
                    xo6Var.l(qzcVar.id);
                }
            }
        }
    }
}
