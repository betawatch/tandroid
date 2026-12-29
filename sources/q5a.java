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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class q5a {
    public p5a a;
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
    public final sp6 f = new sp6();
    public final ArrayList g = new ArrayList();
    public final sp6 h = new sp6();
    public final sp6 i = new sp6();
    public final ArrayList j = new ArrayList();
    public final int m = t9f.w0;
    public boolean p = true;
    public boolean s = false;

    public q5a(boolean z) {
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
                o5a o5aVar = (o5a) this.r.get(charSequence2);
                if (o5aVar == null) {
                    o5aVar = new o5a();
                    o5aVar.a = charSequence2;
                    this.r.put(charSequence2, o5aVar);
                } else {
                    this.q.remove(o5aVar);
                }
                o5aVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, o5aVar);
                z = true;
            }
            if (z) {
                cn7.c0(this.m).a.b(new po9(this, this.q, (byte) 24));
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
        cn7.c0(this.m).a.b(new n5a(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        return this.b.size() > 0;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        bxb bxbVar;
        this.k = arrayList;
        this.l = arrayList2;
        sp6 sp6Var = this.f;
        if (sp6Var.m() != 0) {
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
                if (obj instanceof xo3) {
                    obj = ((xo3) obj).a;
                }
                if (obj instanceof coa) {
                    obj = ((coa) obj).b;
                }
                boolean z = obj instanceof k2d;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    k2d k2dVar = (k2d) obj;
                    k2d k2dVar2 = (k2d) sp6Var.f(k2dVar.id);
                    if (k2dVar2 != null) {
                        arrayList4.remove(k2dVar2);
                        arrayList3.remove(k2dVar2);
                        sp6Var.l(k2dVar2.id);
                    }
                    long j = k2dVar.id;
                    sp6 sp6Var2 = this.h;
                    TLObject tLObject = (TLObject) sp6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        sp6Var2.l(k2dVar.id);
                    }
                    long j2 = k2dVar.id;
                    sp6 sp6Var3 = this.i;
                    Object f = sp6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        sp6Var3.l(k2dVar.id);
                    }
                } else if ((obj instanceof bxb) && (bxbVar = (bxb) sp6Var.f(-((bxb) obj).id)) != null) {
                    arrayList4.remove(bxbVar);
                    arrayList3.remove(bxbVar);
                    sp6Var.l(-bxbVar.id);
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
        vwb axbVar;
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
        sp6 sp6Var = this.f;
        ArrayList arrayList3 = this.e;
        sp6 sp6Var2 = this.h;
        ArrayList arrayList4 = this.g;
        sp6 sp6Var3 = this.i;
        ArrayList arrayList5 = this.j;
        if (str == null) {
            arrayList4.clear();
            sp6Var2.b();
            arrayList3.clear();
            sp6Var.b();
            arrayList2.clear();
            arrayList5.clear();
            sp6Var3.b();
            this.a.q(i2);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        if (str.length() > 0) {
            if (j != 0) {
                utd utdVar = new utd();
                if (i == 1) {
                    axbVar = new wwb((byte) 0);
                    utdVar.filter = axbVar;
                } else if (i == 3) {
                    axbVar = new wwb((byte) 1);
                    utdVar.filter = axbVar;
                } else if (i == 0) {
                    axbVar = new wwb((byte) 2);
                    utdVar.filter = axbVar;
                } else {
                    axbVar = new axb();
                    utdVar.filter = axbVar;
                }
                axbVar.q = str;
                utdVar.limit = 50;
                utdVar.offset = 0;
                utdVar.channel = mk7.w1(i3).j1(j);
                arrayList6.add(new Pair(utdVar, new mk1((Object) this, (Object) str, z4, (byte) 14)));
            } else {
                this.n = str.toLowerCase();
            }
            z8 = false;
            z7 = true;
        } else {
            z7 = true;
            arrayList4.clear();
            sp6Var2.b();
            z8 = true;
        }
        if (!z) {
            z9 = z8;
        } else {
            if (str.length() <= 0) {
                arrayList3.clear();
                sp6Var.b();
                arrayList2.clear();
                z10 = false;
                if (!z5 && z6 && str.startsWith("+") && str.length() > 3) {
                    arrayList5.clear();
                    sp6Var3.b();
                    String i7 = kh8.i(str, false);
                    ArrayList arrayList7 = jx2.r(i3).i0;
                    size = arrayList7.size();
                    z11 = false;
                    for (i5 = 0; i5 < size; i5++) {
                        k2d b2 = mk7.w1(i3).b2(Long.valueOf(((zzb) arrayList7.get(i5)).user_id));
                        if (b2 != null && (str2 = b2.phone) != null && str2.startsWith(i7)) {
                            if (!z11) {
                                z11 = b2.phone.length() == i7.length() ? z7 : false;
                            }
                            arrayList5.add(b2);
                            sp6Var3.k(b2.id, b2);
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
                    atomicInteger2.set(ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate() { // from class: l5a
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            final q5a q5aVar = q5a.this;
                            final ArrayList arrayList11 = arrayList9;
                            final int i9 = i8;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            final AtomicInteger atomicInteger5 = atomicInteger3;
                            final ArrayList arrayList12 = arrayList10;
                            final int i10 = i2;
                            final Runnable runnable2 = runnable;
                            nm.h3(new Runnable() { // from class: m5a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Pair pair = new Pair(tLObject, tL_error);
                                    ArrayList arrayList13 = arrayList11;
                                    arrayList13.set(i9, pair);
                                    Integer valueOf = Integer.valueOf(atomicInteger4.get());
                                    q5a q5aVar2 = q5a.this;
                                    ArrayList arrayList14 = q5aVar2.b;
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
                                            q5aVar2.i();
                                            ArrayList arrayList16 = q5aVar2.k;
                                            if (arrayList16 != null) {
                                                q5aVar2.f(arrayList16, q5aVar2.l);
                                            }
                                            ArrayList arrayList17 = q5aVar2.d;
                                            ArrayList arrayList18 = q5aVar2.e;
                                            sp6 sp6Var4 = q5aVar2.f;
                                            p5a p5aVar = q5aVar2.a;
                                            if (p5aVar != null) {
                                                sp6 X0 = p5aVar.X0();
                                                if (X0 != null) {
                                                    int m = X0.m();
                                                    for (int i12 = 0; i12 < m; i12++) {
                                                        k2d k2dVar = (k2d) sp6Var4.f(X0.j(i12));
                                                        if (k2dVar != null) {
                                                            arrayList18.remove(k2dVar);
                                                            arrayList17.remove(k2dVar);
                                                            sp6Var4.l(k2dVar.id);
                                                        }
                                                    }
                                                }
                                                sp6 t0 = q5aVar2.a.t0();
                                                if (t0 != null) {
                                                    int m2 = t0.m();
                                                    for (int i13 = 0; i13 < m2; i13++) {
                                                        k2d k2dVar2 = (k2d) sp6Var4.f(t0.j(i13));
                                                        if (k2dVar2 != null) {
                                                            arrayList18.remove(k2dVar2);
                                                            arrayList17.remove(k2dVar2);
                                                            sp6Var4.l(k2dVar2.id);
                                                        }
                                                    }
                                                }
                                            }
                                            q5aVar2.a.q(i10);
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
            mwd mwdVar = new mwd();
            mwdVar.q = str;
            mwdVar.limit = 20;
            z9 = z8;
            arrayList6.add(new Pair(mwdVar, new RequestDelegate() { // from class: k5a
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    boolean z12;
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    sp6 sp6Var4;
                    bxb bxbVar;
                    k2d k2dVar;
                    dad dadVar;
                    sp6 sp6Var5;
                    ArrayList<ukc> arrayList11;
                    boolean z16;
                    bxb bxbVar2;
                    k2d k2dVar2;
                    sp6 sp6Var6;
                    q5a q5aVar = q5a.this;
                    boolean z17 = q5aVar.o;
                    int i9 = q5aVar.m;
                    ArrayList arrayList12 = q5aVar.d;
                    ArrayList arrayList13 = q5aVar.e;
                    sp6 sp6Var7 = q5aVar.f;
                    if (q5aVar.a.q1(i2) && tL_error == null) {
                        dad dadVar2 = (dad) tLObject;
                        arrayList13.clear();
                        sp6Var7.b();
                        arrayList12.clear();
                        mk7.w1(i9).h4(dadVar2.chats, false);
                        mk7.w1(i9).o4(dadVar2.users, false);
                        cn7.c0(i9).s1(dadVar2.users, dadVar2.chats, true, true);
                        sp6 sp6Var8 = new sp6();
                        sp6 sp6Var9 = new sp6();
                        for (int i10 = 0; i10 < dadVar2.chats.size(); i10++) {
                            bxb bxbVar3 = dadVar2.chats.get(i10);
                            sp6Var8.k(bxbVar3.id, bxbVar3);
                        }
                        for (int i11 = 0; i11 < dadVar2.users.size(); i11++) {
                            k2d k2dVar3 = dadVar2.users.get(i11);
                            sp6Var9.k(k2dVar3.id, k2dVar3);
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
                                arrayList11 = dadVar2.results;
                            } else if (z17) {
                                arrayList11 = dadVar2.my_results;
                            } else {
                                z16 = z17;
                                i12++;
                                sp6Var8 = sp6Var8;
                                z17 = z16;
                            }
                            z16 = z17;
                            int i13 = 0;
                            while (i13 < arrayList11.size()) {
                                ukc ukcVar = arrayList11.get(i13);
                                boolean z18 = z15;
                                int i14 = i13;
                                long j3 = ukcVar.user_id;
                                if (j3 != 0) {
                                    k2dVar2 = (k2d) sp6Var9.f(j3);
                                    bxbVar2 = null;
                                } else {
                                    long j4 = ukcVar.chat_id;
                                    if (j4 != 0) {
                                        bxbVar2 = (bxb) sp6Var8.f(j4);
                                    } else {
                                        long j5 = ukcVar.channel_id;
                                        if (j5 != 0) {
                                            bxbVar2 = (bxb) sp6Var8.f(j5);
                                        } else {
                                            bxbVar2 = null;
                                            k2dVar2 = null;
                                        }
                                    }
                                    k2dVar2 = null;
                                }
                                if (bxbVar2 != null) {
                                    if (z12 && ((!z13 || qe2.b(bxbVar2)) && ((q5aVar.p || !qe2.r0(bxbVar2)) && q5aVar.d(bxbVar2)))) {
                                        arrayList13.add(bxbVar2);
                                        sp6Var7.k(-bxbVar2.id, bxbVar2);
                                    }
                                } else if (k2dVar2 != null && !z13 && ((z14 || !k2dVar2.bot) && ((z18 || !k2dVar2.self) && ((q5aVar.p || i12 != 1 || k2dVar2.contact) && q5aVar.d(k2dVar2))))) {
                                    arrayList13.add(k2dVar2);
                                    sp6Var6 = sp6Var8;
                                    sp6Var7.k(k2dVar2.id, k2dVar2);
                                    sp6Var8 = sp6Var6;
                                    i13 = i14 + 1;
                                    z15 = z18;
                                }
                                sp6Var6 = sp6Var8;
                                sp6Var8 = sp6Var6;
                                i13 = i14 + 1;
                                z15 = z18;
                            }
                            i12++;
                            sp6Var8 = sp6Var8;
                            z17 = z16;
                        }
                        sp6 sp6Var10 = sp6Var8;
                        if (!z17) {
                            int i15 = 0;
                            while (i15 < dadVar2.my_results.size()) {
                                ukc ukcVar2 = dadVar2.my_results.get(i15);
                                long j6 = ukcVar2.user_id;
                                if (j6 != 0) {
                                    sp6Var4 = sp6Var10;
                                    k2dVar = (k2d) sp6Var9.f(j6);
                                    bxbVar = null;
                                } else {
                                    long j7 = ukcVar2.chat_id;
                                    if (j7 != 0) {
                                        sp6Var4 = sp6Var10;
                                        bxbVar = (bxb) sp6Var4.f(j7);
                                    } else {
                                        sp6Var4 = sp6Var10;
                                        long j8 = ukcVar2.channel_id;
                                        if (j8 != 0) {
                                            bxbVar = (bxb) sp6Var4.f(j8);
                                        } else {
                                            bxbVar = null;
                                            k2dVar = null;
                                        }
                                    }
                                    k2dVar = null;
                                }
                                long j9 = j2;
                                if (bxbVar == null) {
                                    dadVar = dadVar2;
                                    sp6Var5 = sp6Var9;
                                    if (k2dVar != null && !z13 && ((z14 || !k2dVar.bot) && ((z15 || !k2dVar.self) && k2dVar.id != j9 && q5aVar.d(k2dVar)))) {
                                        arrayList12.add(k2dVar);
                                        sp6Var7.k(k2dVar.id, k2dVar);
                                    }
                                } else if (!z12 || (z13 && !qe2.b(bxbVar))) {
                                    dadVar = dadVar2;
                                    sp6Var5 = sp6Var9;
                                } else {
                                    dadVar = dadVar2;
                                    sp6Var5 = sp6Var9;
                                    if ((-bxbVar.id) != j9 && q5aVar.d(bxbVar)) {
                                        arrayList12.add(bxbVar);
                                        sp6Var7.k(-bxbVar.id, bxbVar);
                                    }
                                }
                                i15++;
                                dadVar2 = dadVar;
                                sp6Var9 = sp6Var5;
                                sp6Var10 = sp6Var4;
                            }
                        }
                        q5aVar.c = str.toLowerCase();
                    }
                }
            }));
        }
        z10 = z9;
        if (!z5) {
            arrayList5.clear();
            sp6Var3.b();
            String i72 = kh8.i(str, false);
            ArrayList arrayList72 = jx2.r(i3).i0;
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
        sp6 sp6Var = this.f;
        if (sp6Var.m() != 0) {
            sp6 sp6Var2 = this.h;
            int m = sp6Var2.m();
            for (int i = 0; i < m; i++) {
                k2d k2dVar = (k2d) sp6Var.f(sp6Var2.j(i));
                if (k2dVar != null) {
                    this.e.remove(k2dVar);
                    this.d.remove(k2dVar);
                    sp6Var.l(k2dVar.id);
                }
            }
        }
    }
}
