// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class g3b {
    public static HashMap B;
    public final int c;
    public final long d;
    public final byte e;
    public final int f;
    public final AbstractSet k;
    public final AbstractSet l;
    public boolean r;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final npa x;
    public f3b y;
    public boolean z;
    public int a = 0;
    public final ArrayList b = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final ArrayList i = new ArrayList();
    public final HashMap j = new HashMap();
    public final HashSet m = new HashSet();
    public boolean n = true;
    public boolean o = true;
    public final ArrayList p = new ArrayList();
    public final d3b q = new d3b(this, 3);
    public int s = -1;
    public int A = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public g3b(int i, long j, int i2, int i3, xjf xjfVar) {
        this.c = i;
        this.d = j;
        this.e = i2;
        this.f = i3;
        this.x = new npa((Object) this, (Object) xjfVar, (byte) 29);
        if (i2 != 0 || i3 <= 0) {
            this.k = new TreeSet(Comparator$-CC.reverseOrder());
            this.l = new TreeSet(Comparator$-CC.reverseOrder());
        } else {
            this.k = new LinkedHashSet();
            this.l = new LinkedHashSet();
        }
        s();
    }

    public static long b(n57 n57Var) {
        if (n57Var == null) {
            return 0L;
        }
        long j = n57Var.k.date;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j * 1000);
        return (calendar.get(2) * 100) + (calendar.get(1) * 10000) + calendar.get(5);
    }

    public static boolean e(n57 n57Var, boolean z, boolean z2) {
        if (n57Var == null || !n57Var.K4()) {
            return false;
        }
        if (z && n57.f4(n57Var.k)) {
            return true;
        }
        return (z2 && n57.Z4(n57Var.k)) || (kdi.a(n57Var.l) instanceof ffc);
    }

    public static void v(AbstractSet abstractSet, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            if (abstractSet.contains(num)) {
                linkedHashSet.add(num);
            }
        }
        Iterator it = abstractSet.iterator();
        while (it.hasNext()) {
            Integer num2 = (Integer) it.next();
            if (!linkedHashSet.contains(num2)) {
                linkedHashSet.add(num2);
            }
        }
        abstractSet.clear();
        abstractSet.addAll(linkedHashSet);
    }

    public final void A(List list) {
        StringBuilder sb = new StringBuilder("StoriesList ");
        sb.append((int) this.e);
        sb.append("{");
        sb.append(this.d);
        sb.append("} updateDeletedStories {");
        sb.append(o3b.j0(list));
        s98.q("}", sb);
        if (list != null) {
            boolean z = false;
            for (int i = 0; i < list.size(); i++) {
                i0d i0dVar = (i0d) list.get(i);
                if (i0dVar != null) {
                    Integer valueOf = Integer.valueOf(i0dVar.id);
                    AbstractSet abstractSet = this.l;
                    boolean contains = abstractSet.contains(valueOf);
                    AbstractSet abstractSet2 = this.k;
                    if (contains || abstractSet2.contains(Integer.valueOf(i0dVar.id))) {
                        abstractSet.remove(Integer.valueOf(i0dVar.id));
                        abstractSet2.remove(Integer.valueOf(i0dVar.id));
                        int i2 = this.s;
                        if (i2 != -1) {
                            this.s = i2 - 1;
                        }
                        z = true;
                    }
                    u(i0dVar.id, true);
                }
            }
            if (z) {
                d(true);
                x();
            }
        }
    }

    public final void B(ArrayList arrayList, boolean z) {
        v(this.k, arrayList);
        v(this.l, arrayList);
        d(false);
        if (z) {
            ine ineVar = new ine();
            int i = this.c;
            ineVar.peer = rd7.w1(i).n1(this.d);
            ineVar.album_id = this.f;
            ineVar.order = new ArrayList<>(arrayList);
            ConnectionsManager.getInstance(i).sendRequest(ineVar, null);
        }
    }

    public void C(ArrayList arrayList, boolean z) {
        if (this.f > 0) {
            B(arrayList, z);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int i = this.c;
        int f = rd7.w1(i).r4.H2.f();
        if (arrayList2.size() > f) {
            arrayList2.subList(f, arrayList2.size()).clear();
        }
        ArrayList arrayList3 = this.g;
        if (arrayList3.size() == arrayList2.size()) {
            for (int i2 = 0; i2 < arrayList3.size() && arrayList3.get(i2) == arrayList2.get(i2); i2++) {
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        d(false);
        if (z) {
            hne hneVar = new hne();
            hneVar.id.addAll(arrayList3);
            hneVar.peer = rd7.w1(i).n1(this.d);
            ConnectionsManager.getInstance(i).sendRequest(hneVar, new gf1((byte) 12));
        }
    }

    public final void D(List list, boolean z) {
        int i;
        n57 n57Var;
        i0d i0dVar;
        StringBuilder sb = new StringBuilder("StoriesList ");
        byte b = this.e;
        sb.append((int) b);
        sb.append("{");
        sb.append(this.d);
        sb.append("} updateStories {");
        sb.append(o3b.j0(list));
        s98.q("}", sb);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int size = list.size();
                i = this.f;
                if (i2 >= size) {
                    break;
                }
                i0d i0dVar2 = (i0d) list.get(i2);
                if (i0dVar2 != null) {
                    Integer valueOf = Integer.valueOf(i0dVar2.id);
                    AbstractSet abstractSet = this.l;
                    boolean contains = abstractSet.contains(valueOf);
                    AbstractSet abstractSet2 = this.k;
                    boolean z3 = contains || abstractSet2.contains(Integer.valueOf(i0dVar2.id));
                    boolean z4 = b == 1 || i0dVar2.pinned;
                    if (i > 0) {
                        ArrayList<Integer> arrayList2 = i0dVar2.albums;
                        z4 = arrayList2 != null && arrayList2.contains(Integer.valueOf(i));
                    }
                    if (i0dVar2 instanceof l0d) {
                        z4 = false;
                    }
                    HashMap hashMap = this.j;
                    if (z3 != z4) {
                        if (!z4) {
                            b50.q(i0dVar2.id, new StringBuilder("StoriesList remove story "));
                            u(i0dVar2.id, true);
                            int i3 = this.s;
                            if (i3 != -1) {
                                this.s = i3 - 1;
                            }
                        } else if (this.r) {
                            xc4.b("StoriesList put story " + i0dVar2.id);
                            t(y(i0dVar2), false);
                            arrayList.add(Integer.valueOf(i0dVar2.id));
                            int i4 = this.s;
                            if (i4 != -1) {
                                this.s = i4 + 1;
                            }
                        } else if (!this.u) {
                            xc4.b("StoriesList cannot put story " + i0dVar2.id + " -> reload");
                            if (this.A != -1) {
                                ConnectionsManager.getInstance(this.c).cancelRequest(this.A, true);
                                this.A = -1;
                            }
                            w();
                            int size2 = this.i.size();
                            hashMap.clear();
                            abstractSet.clear();
                            abstractSet2.clear();
                            j();
                            this.r = false;
                            this.w = false;
                            p(Utilities.j(size2, 50, 10), true);
                        }
                    } else if (z3 && z4 && ((n57Var = (n57) hashMap.get(Integer.valueOf(i0dVar2.id))) == null || z || (i0dVar = n57Var.l) == null || (i0dVar != i0dVar2 && (i0dVar.id != i0dVar2.id || kdi.a(i0dVar) != kdi.a(i0dVar2) || !TextUtils.equals(i0dVar.caption, i0dVar2.caption))))) {
                        b50.q(i0dVar2.id, new StringBuilder("StoriesList update story "));
                        hashMap.put(Integer.valueOf(i0dVar2.id), y(i0dVar2));
                    }
                    z2 = true;
                }
                i2++;
            }
            if (i > 0 && !arrayList.isEmpty()) {
                B(arrayList, false);
            }
            if (z2) {
                d(true);
                x();
            }
        }
    }

    public final void E(int i, ArrayList arrayList, boolean z) {
        i0d i0dVar;
        int size = arrayList.size();
        boolean z2 = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            num.getClass();
            n57 n57Var = (n57) this.j.get(num);
            if (n57Var != null && (i0dVar = n57Var.l) != null) {
                HashSet hashSet = i0dVar.albums != null ? new HashSet(i0dVar.albums) : new HashSet();
                Integer valueOf = Integer.valueOf(i);
                boolean remove = z ? hashSet.remove(valueOf) : hashSet.add(valueOf);
                i0dVar.albums = !hashSet.isEmpty() ? new ArrayList<>(hashSet) : null;
                z2 |= remove;
            }
        }
        if (z2) {
            d(true);
            x();
        }
    }

    public final boolean a() {
        Long l;
        return B == null || (l = (Long) B.get(Integer.valueOf(Objects.hash(Integer.valueOf(this.c), Integer.valueOf(this.e), Long.valueOf(this.d), Integer.valueOf(this.f))))) == null || System.currentTimeMillis() - l.longValue() > 120000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r9 >= r7) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(ArrayList arrayList, boolean z, boolean z2) {
        ArrayList arrayList2 = this.p;
        arrayList2.clear();
        HashMap hashMap = this.j;
        ArrayList arrayList3 = this.g;
        int i = this.f;
        byte b = this.e;
        if (b == 0 && i <= 0) {
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                Integer num = (Integer) obj;
                num.getClass();
                n57 n57Var = (n57) hashMap.get(num);
                if (e(n57Var, z, z2)) {
                    arrayList2.add(n57Var);
                }
            }
        }
        int i3 = Integer.MAX_VALUE;
        for (Integer num2 : this.l) {
            int intValue = num2.intValue();
            n57 n57Var2 = (n57) hashMap.get(num2);
            if (b != 0 || i > 0 || !arrayList3.contains(num2)) {
                if (e(n57Var2, z, z2)) {
                    arrayList2.add(n57Var2);
                }
                if (intValue < i3) {
                    i3 = intValue;
                }
            }
        }
        if (!this.r) {
            Iterator it = this.k.iterator();
            while (it.hasNext() && (this.s == -1 || arrayList2.size() < this.s)) {
                Integer num3 = (Integer) it.next();
                int intValue2 = num3.intValue();
                if (b != 0 || i > 0 || !arrayList3.contains(num3)) {
                    n57 n57Var3 = (n57) hashMap.get(num3);
                    if (e(n57Var3, z, z2)) {
                        arrayList2.add(n57Var3);
                    }
                }
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
    }

    public final void d(boolean z) {
        c(this.i, this.n, this.o);
        if (z) {
            d3b d3bVar = this.q;
            pm.r(d3bVar);
            pm.h3(d3bVar);
        }
    }

    public n57 f(int i) {
        return (n57) this.j.get(Integer.valueOf(i));
    }

    public int g() {
        boolean z = this.o;
        ArrayList arrayList = this.i;
        return (z && this.n) ? this.s < 0 ? arrayList.size() : Math.max(arrayList.size(), this.s) : arrayList.size();
    }

    public ArrayList h() {
        HashMap hashMap = this.h;
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList, new et9((byte) 18));
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = this.g;
        byte b = this.e;
        if (b == 0) {
            if (this.f > 0) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = this.i;
                int size = arrayList5.size();
                while (i < size) {
                    Object obj = arrayList5.get(i);
                    i++;
                    arrayList4.add(Integer.valueOf(((n57) obj).l.id));
                }
                arrayList2.add(arrayList4);
                return arrayList2;
            }
            if (!arrayList3.isEmpty()) {
                arrayList2.add(new ArrayList(arrayList3));
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            TreeSet treeSet = (TreeSet) hashMap.get((Long) obj2);
            if (treeSet != null) {
                ArrayList arrayList6 = new ArrayList(treeSet);
                if (b == 0 && !arrayList3.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        Integer num = (Integer) obj3;
                        num.getClass();
                        arrayList6.remove(num);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(arrayList6);
                }
            }
        }
        return arrayList2;
    }

    public int i() {
        return this.l.size();
    }

    public void j() {
        byte b = 1;
        if (this.t) {
            this.v = true;
            return;
        }
        w();
        hg7 c0 = hg7.c0(this.c);
        c0.a.b(new e3b(this, c0, b));
    }

    public boolean k() {
        return this.t || this.u;
    }

    public boolean l() {
        return this.l.isEmpty() && a();
    }

    public final boolean m(int i) {
        if (this.e != 0 || this.f > 0) {
            return false;
        }
        return this.g.contains(Integer.valueOf(i));
    }

    public final int n() {
        AbstractSet abstractSet = this.l;
        if (abstractSet.isEmpty()) {
            return -1;
        }
        ArrayList arrayList = new ArrayList(abstractSet);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Integer num = (Integer) arrayList.get(size);
            int intValue = num.intValue();
            if (!this.g.contains(num)) {
                return intValue;
            }
        }
        return -1;
    }

    public final int o() {
        int i = this.a;
        this.a = i + 1;
        this.b.add(Integer.valueOf(i));
        npa npaVar = this.x;
        if (npaVar != null) {
            pm.r(npaVar);
        }
        return i;
    }

    public final void p(int i, boolean z) {
        q(i, Collections.EMPTY_LIST, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean q(int i, List list, boolean z) {
        int n;
        sme smeVar;
        if (this.u || ((this.r || this.w || !a()) && !z)) {
            return false;
        }
        if (this.t) {
            this.y = new f3b(this, z, i, list);
            return false;
        }
        byte b = this.e;
        long j = this.d;
        int i2 = this.c;
        if (b == 0) {
            int i3 = this.f;
            if (i3 > 0) {
                mme mmeVar = new mme();
                mmeVar.album_id = i3;
                mmeVar.peer = rd7.w1(i2).n1(j);
                n = this.l.size();
                mmeVar.offset = n;
                mmeVar.limit = i;
                smeVar = mmeVar;
            } else {
                rme rmeVar = new rme();
                rmeVar.peer = rd7.w1(i2).n1(j);
                n = n();
                rmeVar.offset_id = n;
                rmeVar.limit = i;
                smeVar = rmeVar;
            }
        } else if (b == 2) {
            tme tmeVar = new tme();
            tmeVar.peer = rd7.w1(i2).n1(j);
            tmeVar.id.addAll(list);
            n = -1;
            smeVar = tmeVar;
        } else {
            sme smeVar2 = new sme();
            smeVar2.peer = rd7.w1(i2).n1(j);
            n = n();
            smeVar2.offset_id = n;
            smeVar2.limit = i;
            smeVar = smeVar2;
        }
        StringBuilder sb = new StringBuilder("StoriesList ");
        sb.append((int) b);
        sb.append("{");
        sb.append(j);
        s98.q("} load", sb);
        this.u = true;
        this.A = ConnectionsManager.getInstance(i2).sendRequest(smeVar, new s12(this, n, (byte) 8));
        return true;
    }

    public boolean r(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.m;
        if (hashSet.contains(valueOf)) {
            return false;
        }
        hashSet.add(Integer.valueOf(i));
        x();
        xme xmeVar = new xme();
        xmeVar.id = new ArrayList<>();
        int i2 = this.c;
        xmeVar.peer = rd7.w1(i2).n1(this.d);
        xmeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(xmeVar, new gf1((byte) 2));
        jq7.f(i2).k(jq7.O5, new Object[0]);
        return true;
    }

    public void s() {
        if (this.t || this.u || this.w) {
            return;
        }
        this.t = true;
        hg7 c0 = hg7.c0(this.c);
        c0.a.b(new e3b(this, c0, (byte) 0));
    }

    public final void t(n57 n57Var, boolean z) {
        if (n57Var == null) {
            return;
        }
        this.j.put(Integer.valueOf(n57Var.j1()), n57Var);
        (z ? this.k : this.l).add(Integer.valueOf(n57Var.j1()));
        long b = b(n57Var);
        Long valueOf = Long.valueOf(b);
        HashMap hashMap = this.h;
        TreeSet treeSet = (TreeSet) hashMap.get(valueOf);
        if (treeSet == null) {
            Long valueOf2 = Long.valueOf(b);
            TreeSet treeSet2 = new TreeSet(Comparator$-CC.reverseOrder());
            hashMap.put(valueOf2, treeSet2);
            treeSet = treeSet2;
        }
        treeSet.add(Integer.valueOf(n57Var.j1()));
    }

    public final void u(int i, boolean z) {
        n57 n57Var = (n57) this.j.remove(Integer.valueOf(i));
        if (z) {
            this.k.remove(Integer.valueOf(i));
        }
        this.l.remove(Integer.valueOf(i));
        this.g.remove(Integer.valueOf(i));
        if (n57Var != null) {
            long b = b(n57Var);
            Long valueOf = Long.valueOf(b);
            HashMap hashMap = this.h;
            Collection collection = (Collection) hashMap.get(valueOf);
            if (collection != null) {
                collection.remove(Integer.valueOf(i));
                if (collection.isEmpty()) {
                    hashMap.remove(Long.valueOf(b));
                }
            }
        }
    }

    public final void w() {
        HashMap hashMap = B;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(Objects.hash(Integer.valueOf(this.c), Integer.valueOf(this.e), Long.valueOf(this.d), Integer.valueOf(this.f))));
        }
    }

    public void x() {
        if (this.z) {
            return;
        }
        this.z = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.g);
        c(arrayList, true, true);
        hg7 c0 = hg7.c0(this.c);
        c0.a.b(new fqa((Object) this, (Object) arrayList, (Object) c0, (Object) arrayList2, (byte) 12));
    }

    public final n57 y(i0d i0dVar) {
        i0dVar.dialogId = this.d;
        i0dVar.messageId = i0dVar.id;
        n57 n57Var = new n57(this.c, i0dVar);
        n57Var.s0(false);
        return n57Var;
    }

    public final void z(int i) {
        npa npaVar;
        Integer valueOf = Integer.valueOf(i);
        ArrayList arrayList = this.b;
        arrayList.remove(valueOf);
        if (!arrayList.isEmpty() || (npaVar = this.x) == null) {
            return;
        }
        pm.r(npaVar);
        pm.i3(npaVar, 300000L);
    }
}
