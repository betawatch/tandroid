// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o3b {
    public static final Comparator X = Comparator$-CC.comparingInt(new vn(20));
    public f0d B;
    public final ff7 K;
    public int N;
    public boolean R;
    public dz S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final z3b k;
    public final SharedPreferences l;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final HashSet t;
    public int u;
    public int v;
    public final rr3 w;
    public String y;
    public final xj6 b = new xj6();
    public final xj6 c = new xj6();
    public int d = 0;
    public final xj6 e = new xj6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final xj6 i = new xj6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final xj6 m = new xj6();
    public final xj6 x = new xj6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final xj6 E = new xj6();
    public final xj6 F = new xj6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final l01 J = new l01(this, 11);
    public final HashSet L = new HashSet();
    public final xj6 M = new xj6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public o3b(int i) {
        this.o = "";
        byte b = 1;
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        arrayList.add(new a3c());
        this.U = false;
        this.V = false;
        this.W = new HashSet();
        this.a = i;
        z3b z3bVar = new z3b();
        z3bVar.a = i;
        z3bVar.b = hg7.c0(i);
        this.k = z3bVar;
        SharedPreferences sharedPreferences = rd7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        f0d f0dVar = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                f0dVar = f0d.a(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        this.B = f0dVar;
        z3b z3bVar2 = this.k;
        z3bVar2.b.a.b(new l3b(z3bVar2, new u2b(this, b), (byte) 4));
        this.K = new ff7((Object) this, i, (byte) 26);
        this.w = new rr3(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
    
        if (r6 >= (r4 << 2)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0099, code lost:
    
        if ((r6 * 0.6d) >= r4) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dsb B(int i, i0d i0dVar) {
        dsb b = qvd.b(kdi.a(i0dVar));
        if (b == null || kdi.a(i0dVar).alt_documents == null) {
            return b;
        }
        ArrayList<dsb> arrayList = kdi.a(i0dVar).alt_documents;
        int size = arrayList.size();
        boolean z = false;
        dsb dsbVar = b;
        int i2 = 0;
        while (i2 < size) {
            dsb dsbVar2 = arrayList.get(i2);
            i2++;
            dsb dsbVar3 = dsbVar2;
            if (dsbVar3 != null && n57.Y4(dsbVar3)) {
                long j = dsbVar3.size;
                if (j > 0 && j < dsbVar.size) {
                    dsbVar = dsbVar3;
                }
            }
        }
        if (dsbVar != b) {
            double K0 = n57.K0(b);
            double d = b.size << 3;
            if (K0 <= 0.0d) {
                K0 = 15.0d;
            }
            long max = (long) (d / Math.max(1.0d, K0));
            long c = gr3.c();
            if (!a.p() && !a.s()) {
                if (!O(i, b)) {
                    if (!O(i, dsbVar)) {
                        if (F(i, b) != F(i, dsbVar)) {
                            z = F(i, b);
                        }
                    }
                }
                z = true;
            }
            if (!z) {
                return dsbVar;
            }
        }
        return b;
    }

    public static boolean F(int i, dsb dsbVar) {
        String t = sc4.t(null, dsbVar);
        int lastIndexOf = t.lastIndexOf(46);
        if (sc4.I(i).V(t)) {
            return true;
        }
        File B = sc4.B(4);
        if (lastIndexOf > 0) {
            t = t.substring(0, lastIndexOf);
        }
        return new File(B, t.concat(".temp")).exists();
    }

    public static boolean O(int i, dsb dsbVar) {
        if (!new File(sc4.B(6), sc4.t(null, dsbVar)).exists()) {
            sc4.I(i);
            if (!sc4.M(dsbVar, null, true, true).exists()) {
                return false;
            }
        }
        return true;
    }

    public static i0d e(i0d i0dVar, i0d i0dVar2) {
        if (i0dVar2 == null) {
            return i0dVar;
        }
        if (i0dVar == null || !i0dVar2.min) {
            return i0dVar2;
        }
        i0dVar.pinned = i0dVar2.pinned;
        i0dVar.isPublic = i0dVar2.isPublic;
        i0dVar.close_friends = i0dVar2.close_friends;
        int i = i0dVar2.date;
        if (i != 0) {
            i0dVar.date = i;
        }
        int i2 = i0dVar2.expire_date;
        if (i2 != 0) {
            i0dVar.expire_date = i2;
        }
        i0dVar.caption = i0dVar2.caption;
        i0dVar.entities = i0dVar2.entities;
        if (kdi.a(i0dVar2) != null) {
            i0dVar.media = i0dVar2.media;
        }
        return i0dVar;
    }

    public static String j0(List list) {
        if (list == null) {
            return "null";
        }
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                str = str + ((i0d) list.get(i)).id + "@" + ((i0d) list.get(i)).dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public static String k0(ArrayList arrayList) {
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                i0d i0dVar = ((n57) arrayList.get(i)).l;
                str = i0dVar == null ? str + "null" : str + i0dVar.id + "@" + i0dVar.dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public final c3b A(long j, boolean z) {
        xj6 xj6Var = this.F;
        c3b c3bVar = (c3b) xj6Var.f(j);
        if (c3bVar != null || !z) {
            return c3bVar;
        }
        c3b c3bVar2 = new c3b(this.a, j, this);
        xj6Var.k(j, c3bVar2);
        return c3bVar2;
    }

    public final int C(boolean z) {
        return z ? this.z ? Math.max(1, this.v) : this.h.size() : this.p ? Math.max(1, this.u) : this.g.size();
    }

    public final int D(int i, long j) {
        if (j == 0) {
            return 0;
        }
        nmc nmcVar = (nmc) this.i.f(j);
        if (nmcVar == null) {
            nmcVar = y(j);
        }
        if (nmcVar == null) {
            return 0;
        }
        if (j == yhf.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(nmcVar.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < nmcVar.stories.size(); i2++) {
            if (kdi.a(nmcVar.stories.get(i2)) instanceof hfc) {
                return 3;
            }
            if ((i == 0 || nmcVar.stories.get(i2).id == i) && nmcVar.stories.get(i2).id > max) {
                if (nmcVar.stories.get(i2).close_friends) {
                    return 2;
                }
                z = true;
            }
        }
        return (!P(j) && z) ? 1 : 0;
    }

    public final ArrayList E(long j) {
        return (ArrayList) this.b.f(j);
    }

    public final boolean G(long j) {
        nmc nmcVar = (nmc) this.i.f(j);
        if (nmcVar == null) {
            nmcVar = y(j);
        }
        if (nmcVar == null) {
            return false;
        }
        for (int size = nmcVar.stories.size() - 1; size >= 0; size--) {
            i0d i0dVar = nmcVar.stories.get(size);
            if (i0dVar != null && (kdi.a(i0dVar) instanceof hfc)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && pth.n(((nmc) arrayList.get(0)).peer) == yhf.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = yhf.h(this.a).n;
        nmc nmcVar = (nmc) this.i.f(j);
        return ((nmcVar == null || nmcVar.stories.isEmpty()) && Utilities.y((Collection) this.b.f(j))) ? false : true;
    }

    public final boolean J(long j) {
        if (j == 0) {
            return false;
        }
        if (L(j) || P(j)) {
            return true;
        }
        nmc nmcVar = (nmc) this.i.f(j);
        if (nmcVar == null) {
            nmcVar = y(j);
        }
        return (nmcVar == null || nmcVar.stories.isEmpty()) ? false : true;
    }

    public final boolean K(long j) {
        nmc nmcVar = (nmc) this.i.f(j);
        if (nmcVar == null) {
            nmcVar = y(j);
        }
        if (nmcVar == null) {
            return false;
        }
        if (j == yhf.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < nmcVar.stories.size(); i++) {
            i0d i0dVar = nmcVar.stories.get(i);
            if (i0dVar != null && i0dVar.id > nmcVar.max_read_id) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        HashMap hashMap = (HashMap) this.e.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            return (hashMap == null || hashMap.isEmpty()) ? false : true;
        }
        return true;
    }

    public final boolean M(x0d x0dVar) {
        if (x0dVar == null) {
            return false;
        }
        long j = x0dVar.user_id;
        xj6 xj6Var = this.M;
        if (xj6Var.d(j)) {
            return ((Boolean) xj6Var.f(x0dVar.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            return x0dVar.blocked_my_stories_from || x0dVar.blocked;
        }
        return this.L.contains(Long.valueOf(x0dVar.user_id)) || x0dVar.blocked_my_stories_from || x0dVar.blocked;
    }

    public final boolean N(w8d w8dVar) {
        if (w8dVar != null) {
            return w8dVar.contact || w8dVar.id == rd7.w1(this.a).r4.u3.f();
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return ((n3b) b50.g(1, arrayList)).M;
    }

    public final void Q(long j) {
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.C;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Long.valueOf(j));
        xc4.b("StoriesController loadAllStoriesForDialog " + j);
        qme qmeVar = new qme();
        int i = this.a;
        qmeVar.peer = rd7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(qmeVar, new ju2(this, j, (byte) 8));
    }

    public final void R() {
        if (this.P || this.O) {
            return;
        }
        this.P = true;
        h5e h5eVar = new h5e();
        h5eVar.my_stories_from = true;
        h5eVar.offset = this.L.size();
        h5eVar.limit = 25;
        ConnectionsManager.getInstance(this.a).sendRequest(h5eVar, new t2b(this, (byte) 1));
    }

    public final void S(boolean z) {
        String str;
        boolean z2;
        if (z) {
            if (this.r) {
                return;
            }
        } else if (this.q) {
            return;
        }
        if (this.n) {
            return;
        }
        boolean z3 = true;
        if (z) {
            this.r = true;
        } else {
            this.q = true;
        }
        ome omeVar = new ome();
        if (z) {
            str = this.y;
            z2 = this.z;
        } else {
            str = this.o;
            z2 = this.p;
        }
        if (!TextUtils.isEmpty(str)) {
            omeVar.state = str;
        }
        if (!z2 || TextUtils.isEmpty(str)) {
            z3 = false;
        } else {
            omeVar.next = true;
        }
        omeVar.hidden = z;
        ConnectionsManager.getInstance(this.a).sendRequest(omeVar, new x2b(this, z, omeVar, z3));
    }

    public final void T() {
        if (this.U || this.V) {
            return;
        }
        this.U = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new j9e((byte) 9), new t2b(this, (byte) 0));
    }

    public final void U(final nmc nmcVar, final boolean z) {
        if (nmcVar != null) {
            final long n = pth.n(nmcVar.peer);
            final long j = n * (z ? -1 : 1);
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.D;
            if (hashSet.contains(valueOf)) {
                return;
            }
            ArrayList<Integer> arrayList = null;
            for (int i = 0; i < nmcVar.stories.size(); i++) {
                if (nmcVar.stories.get(i) instanceof m0d) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(Integer.valueOf(nmcVar.stories.get(i).id));
                }
                if (arrayList != null && arrayList.size() > 14) {
                    break;
                }
            }
            if (arrayList != null) {
                hashSet.add(Long.valueOf(j));
                tme tmeVar = new tme();
                tmeVar.id = arrayList;
                int i2 = this.a;
                tmeVar.peer = rd7.w1(i2).n1(n);
                ConnectionsManager.getInstance(i2).sendRequest(tmeVar, new RequestDelegate() { // from class: w2b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        pm.h3(new gc4(o3b.this, j, z, nmcVar, n, tLObject));
                    }
                });
            }
        }
    }

    public final void V() {
        if (this.A) {
            this.n = true;
            u2b u2bVar = new u2b(this, (byte) 2);
            z3b z3bVar = this.k;
            z3bVar.b.a.b(new l3b(z3bVar, u2bVar, (byte) 6));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        pm.h3(new tx1((Object) this, j, i, (byte) 8));
    }

    public final boolean X(nmc nmcVar, i0d i0dVar, boolean z) {
        if (i0dVar != null && nmcVar != null) {
            long n = pth.n(nmcVar.peer);
            if (i0dVar.justUploaded) {
                i0dVar.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(nmcVar.max_read_id, Math.max(i, i0dVar.id));
            int i2 = this.a;
            is7.o0.b(new zr7(is7.o(i2), n, max, (byte) 1));
            nmcVar.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                yme ymeVar = new yme();
                ymeVar.peer = rd7.w1(i2).n1(n);
                ymeVar.max_id = i0dVar.id;
                ConnectionsManager.getInstance(i2).sendRequest(ymeVar, null);
                jq7.f(i2).k(jq7.O5, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Y(long j, i0d i0dVar) {
        ArrayList<qnc> arrayList;
        if (i0dVar.attachPath == null) {
            int i = this.a;
            if (cr3.q(i).f()) {
                boolean z = kdi.a(i0dVar) != null && n57.Y4(qvd.b(kdi.a(i0dVar)));
                i0dVar.dialogId = j;
                if (z) {
                    qnc y = sc4.y(qvd.b(kdi.a(i0dVar)).thumbs, 1000, false, null, false);
                    sc4.I(i).a0(B(i, i0dVar), i0dVar, 0, 1);
                    sc4.I(i).Y(vo5.c(y, qvd.b(kdi.a(i0dVar))), i0dVar, "jpg", 0, 1);
                } else {
                    TLRPC.Photo photo = kdi.a(i0dVar) == null ? null : kdi.a(i0dVar).photo;
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        sc4.I(i).Y(vo5.h(sc4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), i0dVar, "jpg", 0, 1);
                    }
                }
                if (i0dVar.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, i0dVar.media_areas.size()); i2++) {
                        if (i0dVar.media_areas.get(i2) instanceof w8c) {
                            a69 e = a69.e(((w8c) i0dVar.media_areas.get(i2)).reaction);
                            if (e.f != null) {
                                tfb tfbVar = (tfb) ut6.e0(i).r.get(e.f);
                                if (tfbVar != null) {
                                    sc4.I(i).a0(tfbVar.select_animation, e, 0, 0);
                                }
                            } else {
                                en enVar = new en(1, i, e.g);
                                enVar.m = true;
                                enVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(nmc nmcVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= nmcVar.stories.size()) {
                break;
            }
            if (nmcVar.stories.get(i2).id > nmcVar.max_read_id) {
                i = i2;
                break;
            }
            i2++;
        }
        if (nmcVar.stories.isEmpty()) {
            return;
        }
        long n = pth.n(nmcVar.peer);
        Y(n, nmcVar.stories.get(i));
        if (i > 0) {
            Y(n, nmcVar.stories.get(i - 1));
        }
        if (i < nmcVar.stories.size() - 1) {
            Y(n, nmcVar.stories.get(i + 1));
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        c3b A = A(j, true);
        A.getClass();
        o3b o3bVar = A.j;
        ine ineVar = new ine();
        int i2 = A.a;
        ineVar.peer = rd7.w1(i2).n1(A.b);
        ineVar.album_id = i;
        ineVar.add_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ineVar.add_stories.add(Integer.valueOf(((i0d) obj).id));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            i0d i0dVar = (i0d) obj2;
            ArrayList<Integer> arrayList2 = i0dVar.albums;
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                i0dVar.albums = arrayList3;
                arrayList3.add(Integer.valueOf(i));
            } else if (!arrayList2.contains(Integer.valueOf(i))) {
                i0dVar.albums.add(Integer.valueOf(i));
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(ineVar, null);
        g3b z = o3bVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            g3b z2 = o3bVar.z(0, ((h3b) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, ineVar.add_stories, false);
            }
        }
    }

    public final void a0(itd itdVar, boolean z, boolean z2, boolean z3) {
        ArrayList<i0d> arrayList;
        ArrayList arrayList2 = this.h;
        ArrayList arrayList3 = this.g;
        if (!z3) {
            if (z) {
                arrayList2.clear();
            } else {
                arrayList3.clear();
            }
        }
        if (i21.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < itdVar.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(pth.n(itdVar.peer_stories.get(i).peer));
            }
            xc4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        rd7.w1(i2).o4(itdVar.users, z2);
        rd7.w1(i2).h4(itdVar.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < itdVar.peer_stories.size(); i3++) {
            nmc nmcVar = itdVar.peer_stories.get(i3);
            long n = pth.n(nmcVar.peer);
            int i4 = 0;
            while (true) {
                int size = nmcVar.stories.size();
                arrayList = nmcVar.stories;
                if (i4 >= size) {
                    break;
                }
                i0d i0dVar = arrayList.get(i4);
                if ((i0dVar instanceof l0d) || ((i0dVar instanceof k0d) && currentTime > i0dVar.expire_date && !(kdi.a(i0dVar) instanceof hfc))) {
                    is7.o0.b(new zr7(is7.o(i2), n, i0dVar.id, (byte) 0));
                    nmcVar.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.isEmpty()) {
                this.i.l(n);
            } else {
                d0(n, nmcVar);
                int i5 = 0;
                while (i5 < 2) {
                    ArrayList arrayList4 = i5 == 0 ? arrayList2 : arrayList3;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList4.size()) {
                            break;
                        }
                        if (pth.n(((nmc) arrayList4.get(i6)).peer) == n) {
                            arrayList4.remove(i6);
                            break;
                        }
                        i6++;
                    }
                    i5++;
                }
                if (n > 0) {
                    w8d b2 = rd7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(nmcVar);
                        } else {
                            arrayList3.add(nmcVar);
                            Z(nmcVar);
                        }
                    }
                } else {
                    jlb O0 = rd7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(nmcVar);
                        } else {
                            arrayList3.add(nmcVar);
                            Z(nmcVar);
                        }
                    }
                }
            }
        }
        if (!z2) {
            ArrayList<nmc> arrayList5 = itdVar.peer_stories;
            ud udVar = new ud((byte) 10);
            z3b z3bVar = this.k;
            z3bVar.b.a.b(new vz6(z3bVar, arrayList5, z3, z, udVar, (byte) 6));
        }
        ff7 ff7Var = this.K;
        pm.r(ff7Var);
        ff7Var.run();
    }

    public final void b(int i, long j, i0d i0dVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(i0dVar);
        a(i, j, arrayList);
    }

    public final void b0(q7d q7dVar) {
        w8d w8dVar;
        if (q7dVar.story == null) {
            return;
        }
        long n = pth.n(q7dVar.peer);
        if (n == 0) {
            xc4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        byte b = 8;
        z3b z3bVar = this.k;
        if (n > 0) {
            w8dVar = rd7.w1(this.a).b2(Long.valueOf(n));
            if (w8dVar != null && (N(w8dVar) || w8dVar.self)) {
                z3bVar.b.a.b(new l3b(z3bVar, q7dVar, b));
            }
        } else {
            z3bVar.b.a.b(new l3b(z3bVar, q7dVar, b));
            w8dVar = null;
        }
        pm.h3(new n29((Object) this, n, (Object) q7dVar, (Object) w8dVar, (byte) 10));
    }

    public final void c(long j, n3b n3bVar, xj6 xj6Var, boolean z) {
        ArrayList arrayList = (ArrayList) xj6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = tm6.t(xj6Var, j);
        }
        arrayList.add(n3bVar);
    }

    public final void c0(long j, nmc nmcVar) {
        d0(j, nmcVar);
        byte b = 1;
        z3b z3bVar = this.k;
        int i = this.a;
        if (j <= 0) {
            if (lc2.j0(rd7.w1(i).O0(Long.valueOf(-j)))) {
                z3bVar.b.a.b(new y3b(z3bVar, nmcVar, b));
            }
        } else {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                z3bVar.b.a.b(new y3b(z3bVar, nmcVar, b));
            }
        }
    }

    public final void d(nmc nmcVar) {
        ArrayList arrayList;
        long n = pth.n(nmcVar.peer);
        int i = this.a;
        if (n == yhf.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (pth.n(((nmc) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(nmcVar);
        }
        rd7.w1(i).B();
    }

    public final void d0(long j, nmc nmcVar) {
        ArrayList<i0d> arrayList;
        ArrayList<i0d> arrayList2;
        xj6 xj6Var = this.i;
        nmc nmcVar2 = (nmc) xj6Var.f(j);
        if (nmcVar2 != null && (arrayList = nmcVar2.stories) != null && !arrayList.isEmpty() && nmcVar != null && (arrayList2 = nmcVar.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < nmcVar.stories.size(); i++) {
                if (nmcVar.stories.get(i) instanceof m0d) {
                    int i2 = nmcVar.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= nmcVar2.stories.size()) {
                            break;
                        }
                        if (nmcVar2.stories.get(i3).id == i2 && (nmcVar2.stories.get(i3) instanceof k0d)) {
                            nmcVar.stories.set(i, nmcVar2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        xj6Var.k(j, nmcVar);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        c3b A = A(j, true);
        A.getClass();
        o3b o3bVar = A.j;
        ine ineVar = new ine();
        int i2 = A.a;
        ineVar.peer = rd7.w1(i2).n1(A.b);
        ineVar.album_id = i;
        ineVar.delete_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ineVar.delete_stories.add(Integer.valueOf(((i0d) obj).id));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            i0d i0dVar = (i0d) obj2;
            ArrayList<Integer> arrayList2 = i0dVar.albums;
            if (arrayList2 != null) {
                arrayList2.remove(Integer.valueOf(i));
                if (i0dVar.albums.isEmpty()) {
                    i0dVar.albums = null;
                }
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(ineVar, null);
        g3b z = o3bVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            g3b z2 = o3bVar.z(0, ((h3b) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, ineVar.delete_stories, true);
            }
        }
    }

    public final void f(nmc nmcVar) {
        jlb O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = pth.n(nmcVar.peer);
        w8d w8dVar = null;
        int i = this.a;
        if (n > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(n));
            if (b2 == null) {
                xc4.b("StoriesController can't apply story user == null");
                return;
            } else {
                w8dVar = b2;
                O0 = null;
            }
        } else {
            O0 = rd7.w1(i).O0(Long.valueOf(-n));
            if (O0 == null) {
                xc4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i2 >= arrayList.size()) {
                z2 = false;
                break;
            } else {
                if (pth.n(((nmc) arrayList.get(i2)).peer) == n) {
                    arrayList.remove(i2);
                    z2 = true;
                    break;
                }
                i2++;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList2 = this.h;
            if (i3 >= arrayList2.size()) {
                break;
            }
            if (pth.n(((nmc) arrayList2.get(i3)).peer) == n) {
                arrayList2.remove(i3);
                z2 = true;
                break;
            }
            i3++;
        }
        if ((w8dVar == null || !w8dVar.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (i21.a) {
            xc4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, nmcVar);
        } else {
            arrayList.add(0, nmcVar);
        }
        if (!z2) {
            Q(n);
        }
        rd7.w1(i).B();
    }

    public final void f0(int i, long j, xjf xjfVar) {
        nmc x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof m0d)) {
                    xjfVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        i0d i0dVar = (i0d) this.E.f(j2);
        if (i0dVar != null) {
            xjfVar.a(i0dVar);
            return;
        }
        tme tmeVar = new tme();
        tmeVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        tmeVar.peer = rd7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(tmeVar, new y2b(this, j2, xjfVar, (byte) 1));
    }

    public final boolean g(long j) {
        jlb O0;
        if (j >= 0 || (O0 = rd7.w1(this.a).O0(Long.valueOf(-j))) == null) {
            return false;
        }
        if (O0.creator) {
            return true;
        }
        klb klbVar = O0.admin_rights;
        return klbVar != null && klbVar.edit_stories;
    }

    public final void g0(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.j;
        if (z) {
            longSparseIntArray.put(j, 1);
        } else {
            longSparseIntArray.delete(j);
        }
    }

    public final boolean h(long j) {
        return yhf.h(this.a).e() == j || g(j);
    }

    public final void h0(f0d f0dVar) {
        this.B = f0dVar;
        int i = this.a;
        jq7.f(i).k(jq7.M5, new Object[0]);
        SharedPreferences.Editor edit = rd7.w1(i).d4.edit();
        if (f0dVar == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(f0dVar.getObjectSize());
        f0dVar.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        w8d b2;
        klb klbVar;
        int i = this.a;
        if (j >= 0) {
            return j > 0 && (b2 = rd7.w1(i).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit;
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !lc2.R(O0)) {
            return false;
        }
        return O0.creator || ((klbVar = O0.admin_rights) != null && klbVar.post_stories);
    }

    public final void i0(long j, i0d i0dVar, a69 a69Var) {
        if (i0dVar == null) {
            return;
        }
        cne cneVar = new cne();
        cneVar.story_id = i0dVar.id;
        int i = this.a;
        cneVar.peer = rd7.w1(i).n1(j);
        if (a69Var == null) {
            cneVar.reaction = new fqc();
            i0dVar.flags &= -32769;
            i0dVar.sent_reaction = null;
        } else if (a69Var.g != 0) {
            dqc dqcVar = new dqc();
            dqcVar.document_id = a69Var.g;
            cneVar.reaction = dqcVar;
            i0dVar.flags |= 32768;
            i0dVar.sent_reaction = dqcVar;
        } else if (a69Var.f != null) {
            eqc eqcVar = new eqc();
            eqcVar.emoticon = a69Var.f;
            cneVar.reaction = eqcVar;
            i0dVar.flags |= 32768;
            i0dVar.sent_reaction = eqcVar;
        }
        s0(j, i0dVar, false);
        ConnectionsManager.getInstance(i).sendRequest(cneVar, new gf1((byte) 2));
    }

    public final void j(long j, xjf xjfVar, boolean z, ave aveVar) {
        gme gmeVar = new gme();
        int i = this.a;
        gmeVar.peer = rd7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(gmeVar, new vt0((Object) this, z, j, (Object) xjfVar, (Object) aveVar, (byte) 4), 1024);
    }

    public final void k(nmc nmcVar) {
        if (nmcVar == null || nmcVar.stories == null) {
            return;
        }
        int i = 0;
        while (i < nmcVar.stories.size()) {
            if (c4b.w(this.a, nmcVar.stories.get(i))) {
                nmcVar.stories.remove(i);
                i--;
            }
            i++;
        }
        nmcVar.checkedExpired = true;
    }

    public final void l(ArrayList arrayList) {
        int i;
        ArrayList<i0d> arrayList2;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int size = arrayList.size();
            i = this.a;
            if (i2 >= size) {
                break;
            }
            nmc nmcVar = (nmc) arrayList.get(i2);
            long n = pth.n(nmcVar.peer);
            int i3 = 0;
            while (true) {
                int size2 = nmcVar.stories.size();
                arrayList2 = nmcVar.stories;
                if (i3 >= size2) {
                    break;
                }
                if (c4b.w(i, arrayList2.get(i3))) {
                    nmcVar.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(nmcVar);
                z = true;
            }
            i2++;
        }
        if (z) {
            jq7.f(i).k(jq7.E5, new Object[0]);
        }
    }

    public final void l0(long j, boolean z, boolean z2) {
        nmc nmcVar;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                nmcVar = null;
                break;
            } else {
                if (pth.n(((nmc) arrayList.get(i)).peer) == j) {
                    nmcVar = (nmc) arrayList.remove(i);
                    break;
                }
                i++;
            }
        }
        if (nmcVar != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    arrayList2.add(0, nmcVar);
                    ff7 ff7Var = this.K;
                    pm.r(ff7Var);
                    ff7Var.run();
                    break;
                }
                if (pth.n(((nmc) arrayList2.get(i2)).peer) == j) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        int i3 = this.a;
        jq7.f(i3).k(jq7.E5, new Object[0]);
        rd7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                w8d b2 = rd7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                hg7.c0(i3).s1(Collections.singletonList(b2), null, false, true);
                rd7.w1(i3).n4(b2, false, false);
            } else {
                jlb O0 = rd7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                hg7.c0(i3).s1(null, Collections.singletonList(O0), false, true);
                rd7.w1(i3).f4(false, O0);
            }
            fne fneVar = new fne();
            fneVar.peer = rd7.w1(i3).n1(j);
            fneVar.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(fneVar, new gf1((byte) 2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(bvb bvbVar) {
        boolean z;
        String str;
        int i = this.a;
        if (bvbVar != null && (str = bvbVar.text) != null) {
            long j = 0;
            z = true;
            if (str.startsWith("STORY_SEND_FLOOD_WEEKLY_")) {
                try {
                    j = Long.parseLong(bvbVar.text.substring(24));
                } catch (Exception unused) {
                }
                this.S = new dz(2, 0, j);
            } else if (bvbVar.text.startsWith("STORY_SEND_FLOOD_MONTHLY_")) {
                try {
                    j = Long.parseLong(bvbVar.text.substring(25));
                } catch (Exception unused2) {
                }
                this.S = new dz(3, 0, j);
            } else if (bvbVar.text.equals("STORIES_TOO_MUCH")) {
                this.S = new dz(1, 0, 0L);
            } else if (bvbVar.text.equals("PREMIUM_ACCOUNT_REQUIRED")) {
                rd7 w1 = rd7.w1(i);
                if ("enabled".equals(w1.X3)) {
                    SharedPreferences.Editor edit = w1.d4.edit();
                    w1.X3 = "premium";
                    edit.putString("storiesPosting", "premium").apply();
                    jq7.f(i).k(jq7.c3, new Object[0]);
                }
            }
            if (z) {
                jq7.f(i).k(jq7.e3, new Object[0]);
            }
            return z;
        }
        z = false;
        if (z) {
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(long j, boolean z, boolean z2) {
        w5e w5eVar;
        int i = this.a;
        r2c n1 = rd7.w1(i).n1(j);
        if (n1 instanceof z2c) {
            return;
        }
        this.M.k(j, Boolean.valueOf(z));
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf) != z) {
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.N++;
            } else {
                hashSet.remove(Long.valueOf(j));
                this.N--;
            }
        }
        if (z2) {
            if (z) {
                c5e c5eVar = new c5e();
                c5eVar.my_stories_from = true;
                c5eVar.id = n1;
                w5eVar = c5eVar;
            } else {
                w5e w5eVar2 = new w5e();
                w5eVar2.my_stories_from = true;
                w5eVar2.id = n1;
                w5eVar = w5eVar2;
            }
            ConnectionsManager.getInstance(i).sendRequest(w5eVar, null);
        }
        jq7.f(i).k(jq7.d3, new Object[0]);
    }

    public final dz n() {
        ArrayList<i0d> arrayList;
        int i = this.a;
        int f = yhf.h(i).p() ? rd7.w1(i).r4.O1.f() : rd7.w1(i).r4.N1.f();
        ArrayList arrayList2 = (ArrayList) this.c.f(yhf.h(i).e());
        int size = arrayList2 == null ? 0 : arrayList2.size();
        nmc x = x(yhf.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new dz(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        gme gmeVar = new gme();
        gmeVar.peer = rd7.w1(i).n1(yhf.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(gmeVar, new t2b(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = qm8.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        xc4.b(o.toString());
        g3b z = z(0, -1, j, false);
        g3b z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        c3b A = A(j, false);
        if (A == null || (arrayList = A.h) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g3b z3 = z(0, ((h3b) obj).a, j, false);
            if (z3 != null) {
                z3.A(list);
            }
        }
    }

    public final void o(int i, long j) {
        String str = "240:" + j + ":" + i;
        HashSet hashSet = this.W;
        if (hashSet.contains(str) || this.t.contains(str)) {
            return;
        }
        hashSet.add(str);
        tme tmeVar = new tme();
        int i2 = this.a;
        tmeVar.peer = rd7.w1(i2).n1(j);
        tmeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(tmeVar, new bi((Object) this, i, (Object) str, j, (byte) 8));
    }

    public final void o0(long j, List list, boolean z) {
        nmc nmcVar;
        boolean z2;
        int i = this.a;
        if (j > 0) {
            x8d c2 = rd7.w1(i).c2(j);
            if (c2 == null) {
                return;
            }
            if (c2.stories == null) {
                if (!z) {
                    return;
                }
                omc omcVar = new omc();
                c2.stories = omcVar;
                omcVar.peer = rd7.w1(i).C1(j);
                c2.stories.max_read_id = w(j);
            }
            nmcVar = c2.stories;
        } else {
            nlb P0 = rd7.w1(i).P0(-j);
            if (P0 == null) {
                return;
            }
            if (P0.stories == null) {
                if (!z) {
                    return;
                }
                omc omcVar2 = new omc();
                P0.stories = omcVar2;
                omcVar2.peer = rd7.w1(i).C1(j);
                P0.stories.max_read_id = w(j);
            }
            nmcVar = P0.stories;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            i0d i0dVar = (i0d) list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= nmcVar.stories.size()) {
                    z2 = false;
                    break;
                }
                if (nmcVar.stories.get(i3).id == i0dVar.id) {
                    boolean z3 = i0dVar instanceof l0d;
                    ArrayList<i0d> arrayList = nmcVar.stories;
                    z2 = true;
                    if (z3) {
                        arrayList.remove(i3);
                    } else {
                        i0d i0dVar2 = arrayList.get(i3);
                        i0dVar = e(i0dVar2, i0dVar);
                        nmcVar.stories.set(i3, i0dVar);
                        if (i0dVar.attachPath == null) {
                            i0dVar.attachPath = i0dVar2.attachPath;
                        }
                        if (i0dVar.firstFramePath == null) {
                            i0dVar.firstFramePath = i0dVar2.firstFramePath;
                        }
                        b50.q(i0dVar.id, new StringBuilder("StoriesController update story for full peer storyId="));
                    }
                } else {
                    i3++;
                }
            }
            if (!z2) {
                if (i0dVar instanceof l0d) {
                    b50.q(i0dVar.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    b50.q(i0dVar.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    nmcVar.stories.add(i0dVar);
                    nmcVar.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        rr3 rr3Var = this.w;
        Objects.requireNonNull(rr3Var);
        pm.h3(new kqa((Object) rr3Var, (byte) 18));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new j9e((byte) 8), new t2b(this, (byte) 4));
    }

    public final void p0(long j, nmc nmcVar) {
        nmc nmcVar2;
        if (nmcVar == null || (nmcVar2 = (nmc) this.i.f(j)) == null) {
            return;
        }
        xc4.b("StoriesController update stories from full peer " + j);
        for (int i = 0; i < nmcVar2.stories.size(); i++) {
            if (nmcVar2.stories.get(i) instanceof m0d) {
                int i2 = nmcVar2.stories.get(i).id;
                int i3 = 0;
                while (true) {
                    if (i3 >= nmcVar.stories.size()) {
                        break;
                    }
                    if (nmcVar.stories.get(i3).id == i2 && (nmcVar.stories.get(i3) instanceof k0d)) {
                        nmcVar2.stories.set(i, nmcVar.stories.get(i3));
                        break;
                    }
                    i3++;
                }
            }
        }
    }

    public final void q(long j, String str, xjf xjfVar) {
        c3b A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        hme hmeVar = new hme();
        hmeVar.stories = new ArrayList<>();
        hmeVar.peer = rd7.w1(i).n1(A.b);
        hmeVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(hmeVar, new fja(A, xjfVar, (byte) 14));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = qm8.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        xc4.b(o.toString());
        g3b z2 = z(0, -1, j, false);
        g3b z3 = z(1, -1, j, false);
        if (z2 != null) {
            z2.D(list, z);
        }
        if (z3 != null) {
            z3.D(list, z);
        }
        ArrayList arrayList2 = this.I;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((b3b) obj).D(list, z);
        }
        c3b A = A(j, false);
        if (A == null || (arrayList = A.h) == null) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            g3b z4 = z(0, ((h3b) obj2).a, j, false);
            if (z4 != null) {
                z4.D(list, z);
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        nlb P0;
        nmc nmcVar;
        x8d c2;
        jme jmeVar = new jme();
        int i = this.a;
        jmeVar.peer = rd7.w1(i).n1(j);
        xj6 xj6Var = this.i;
        nmc nmcVar2 = (nmc) xj6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i0d i0dVar = (i0d) arrayList.get(i2);
            if (!(i0dVar instanceof l0d)) {
                if (nmcVar2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= nmcVar2.stories.size()) {
                            break;
                        }
                        if (nmcVar2.stories.get(i3).id == i0dVar.id) {
                            nmcVar2.stories.remove(i3);
                            if (nmcVar2.stories.isEmpty()) {
                                xj6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                jmeVar.id.add(Integer.valueOf(i0dVar.id));
            }
        }
        if (j < 0 ? !((P0 = rd7.w1(i).P0(-j)) == null || (nmcVar = P0.stories) == null) : !((c2 = rd7.w1(i).c2(j)) == null || (nmcVar = c2.stories) == null)) {
            nmcVar2 = nmcVar;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            i0d i0dVar2 = (i0d) arrayList.get(i4);
            if (!(i0dVar2 instanceof l0d) && nmcVar2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= nmcVar2.stories.size()) {
                        break;
                    }
                    if (nmcVar2.stories.get(i5).id == i0dVar2.id) {
                        nmcVar2.stories.remove(i5);
                        break;
                    }
                    i5++;
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(jmeVar, new t2b(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = jmeVar.id;
        z3b z3bVar = this.k;
        z3bVar.b.a.b(new ft9((Object) z3bVar, (Object) arrayList2, j, (byte) 9));
        jq7.f(i).k(jq7.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, jv1 jv1Var) {
        gne gneVar = new gne();
        gneVar.id = new ArrayList<>();
        nmc x = x(j);
        for (int i = 0; i < arrayList.size(); i++) {
            i0d i0dVar = (i0d) arrayList.get(i);
            if (!(i0dVar instanceof l0d)) {
                i0dVar.pinned = z;
                gneVar.id.add(Integer.valueOf(i0dVar.id));
                if (x != null) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == i0dVar.id) {
                            x.stories.get(i2).pinned = z;
                            this.k.k(j, i0dVar);
                        }
                    }
                }
            }
        }
        xc4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        gneVar.pinned = z;
        int i3 = this.a;
        gneVar.peer = rd7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(gneVar, new xfa(jv1Var, (byte) 6));
    }

    public final n3b s(long j, i0d i0dVar) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap == null || hashMap.isEmpty()) {
            return null;
        }
        return (n3b) hashMap.get(Integer.valueOf(i0dVar.id));
    }

    public final void s0(long j, i0d i0dVar, boolean z) {
        String str;
        StringBuilder o = qm8.o(j, "StoriesController updateStoryItem ", " ");
        if (i0dVar == null) {
            str = "null";
        } else {
            str = i0dVar.id + "@" + i0dVar.dialogId;
        }
        o.append(str);
        xc4.b(o.toString());
        q0(j, Collections.singletonList(i0dVar), z);
        this.k.k(j, i0dVar);
        o0(j, Collections.singletonList(i0dVar), false);
    }

    public final i0d t(int i, long j) {
        nmc nmcVar = (nmc) this.i.f(j);
        if (nmcVar == null) {
            return null;
        }
        for (int i2 = 0; i2 < nmcVar.stories.size(); i2++) {
            if (nmcVar.stories.get(i2).id == i) {
                return nmcVar.stories.get(i2);
            }
        }
        return null;
    }

    public final void t0(long j, int i, zpc zpcVar) {
        i0d t = t(i, j);
        if (t != null) {
            t.sent_reaction = zpcVar;
            int i2 = t.flags;
            if (zpcVar != null) {
                t.flags = i2 | 32768;
            } else {
                t.flags = i2 & (-32769);
            }
            s0(j, t, false);
        }
    }

    public final void u(ArrayList arrayList) {
        boolean z;
        w8d b2;
        int i = 0;
        while (i < arrayList.size()) {
            nmc nmcVar = (nmc) arrayList.get(i);
            long n = pth.n(nmcVar.peer);
            if (n <= 0 || (b2 = rd7.w1(this.a).b2(Long.valueOf(n))) == null || N(b2)) {
                z = false;
            } else {
                arrayList.remove(i);
                i--;
                z = true;
            }
            int i2 = 0;
            while (i2 < nmcVar.stories.size()) {
                if (nmcVar.stories.get(i2) instanceof l0d) {
                    nmcVar.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && nmcVar.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        h3b b;
        c3b A = A(j, false);
        if (A == null || (b = A.b(i)) == null) {
            return null;
        }
        return b.b;
    }

    public final int w(long j) {
        nmc x = x(j);
        if (x == null) {
            x = y(j);
        }
        return x != null ? Math.max(x.max_read_id, this.f.get(j, 0)) : this.f.get(j, 0);
    }

    public final nmc x(long j) {
        return (nmc) this.i.f(j);
    }

    public final nmc y(long j) {
        nmc nmcVar;
        nmc nmcVar2;
        int i = this.a;
        if (j > 0) {
            x8d c2 = rd7.w1(i).c2(j);
            if (c2 != null && (nmcVar2 = c2.stories) != null && !nmcVar2.checkedExpired) {
                k(nmcVar2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        nlb P0 = rd7.w1(i).P0(-j);
        if (P0 != null && (nmcVar = P0.stories) != null && !nmcVar.checkedExpired) {
            k(nmcVar);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final g3b z(int i, int i2, long j, boolean z) {
        byte b = 0;
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            g3b g3bVar = (g3b) hashMap3.get(Integer.valueOf(i2));
            if (g3bVar != null || !z) {
                return g3bVar;
            }
            g3b g3bVar2 = new g3b(this.a, j, i, i2, new u2b(this, b));
            hashMap3.put(Integer.valueOf(i2), g3bVar2);
            return g3bVar2;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        g3b g3bVar3 = (g3b) hashMapArr[i].get(Long.valueOf(j));
        if (g3bVar3 != null || !z) {
            return g3bVar3;
        }
        if (i == 4) {
            HashMap hashMap4 = hashMapArr[i];
            Long valueOf2 = Long.valueOf(j);
            a3b a3bVar = new a3b(this.a, j, null, new u2b(this, b));
            hashMap4.put(valueOf2, a3bVar);
            return a3bVar;
        }
        HashMap hashMap5 = hashMapArr[i];
        Long valueOf3 = Long.valueOf(j);
        g3b g3bVar4 = new g3b(this.a, j, i, i2, new u2b(this, b));
        hashMap5.put(valueOf3, g3bVar4);
        return g3bVar4;
    }
}
