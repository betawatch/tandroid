// default package

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oe2 {
    public static int R;
    public pe2 A;
    public boolean B;
    public j5 C;
    public boolean E;
    public int F;
    public long I;
    public ukc J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public r3c b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public pe2 z;
    public sp6 d = new sp6();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final HashSet n = new HashSet();
    public final ArrayList o = new ArrayList();
    public final SparseArray p = new SparseArray();
    public final SparseArray q = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final je2 D = new je2(this, 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final sp6 P = new sp6();
    public final o1 Q = new o1(this, 21);

    public static boolean E(u3c u3cVar, boolean z, oe2 oe2Var) {
        VoIPService sharedInstance;
        pe2 pe2Var;
        if (u3cVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (u3cVar.self) {
            return sharedInstance.getVideoState(z) == 2;
        }
        pe2 pe2Var2 = oe2Var.A;
        if ((pe2Var2 != null && pe2Var2.a == u3cVar) || (((pe2Var = oe2Var.z) != null && pe2Var.a == u3cVar) || oe2Var.d.f(dc7.G1(u3cVar.peer)) != null)) {
            if (z) {
                return u3cVar.presentation != null;
            }
            if (u3cVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(v3c v3cVar, v3c v3cVar2) {
        if (v3cVar == null) {
            return v3cVar2 == null;
        }
        if (v3cVar2 != null && TextUtils.equals(v3cVar.endpoint, v3cVar2.endpoint) && v3cVar.source_groups.size() == v3cVar2.source_groups.size()) {
            int size = v3cVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                w3c w3cVar = v3cVar.source_groups.get(i);
                w3c w3cVar2 = v3cVar2.source_groups.get(i);
                if (TextUtils.equals(w3cVar.semantics, w3cVar2.semantics) && w3cVar.sources.size() == w3cVar2.sources.size()) {
                    int size2 = w3cVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (w3cVar2.sources.contains(w3cVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        r3c r3cVar = this.b;
        return r3cVar.participants_count > 0 || r3cVar.rtmp_stream || k();
    }

    public final void B() {
        ArrayList<u3c> arrayList;
        ArrayList arrayList2;
        int i;
        int size;
        pe2 pe2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        bxb O0 = mk7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = qe2.w(14, O0);
        pe2 pe2Var2 = this.A;
        if (pe2Var2 != null) {
            arrayList3.add(pe2Var2);
        }
        final long i3 = i();
        VoIPService.getSharedInstance();
        this.x = true;
        int i4 = 0;
        this.y = 0;
        int i5 = 0;
        boolean z2 = false;
        while (true) {
            arrayList = this.e;
            int size2 = arrayList.size();
            arrayList2 = this.o;
            if (i5 >= size2) {
                break;
            }
            u3c u3cVar = arrayList.get(i5);
            boolean E = E(u3cVar, false, this);
            boolean E2 = E(u3cVar, true, this);
            if (!u3cVar.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(gj3.n(u3cVar.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (E || E2) {
                if (!this.x) {
                    u3cVar.videoIndex = 0;
                } else if (u3cVar.videoIndex == 0) {
                    if (u3cVar.self) {
                        u3cVar.videoIndex = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    } else {
                        int i6 = R + 1;
                        R = i6;
                        u3cVar.videoIndex = i6;
                    }
                }
                z2 = true;
            } else if (u3cVar.self || !this.x || (u3cVar.video == null && u3cVar.presentation == null)) {
                u3cVar.videoIndex = 0;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() { // from class: me2
                /* JADX WARN: Code restructure failed: missing block: B:35:0x005a, code lost:
                
                    if (r6 != 0) goto L36;
                 */
                @Override // java.util.Comparator
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final int compare(Object obj, Object obj2) {
                    u3c u3cVar2 = (u3c) obj;
                    u3c u3cVar3 = (u3c) obj2;
                    int i7 = u3cVar2.videoIndex;
                    boolean z3 = i7 > 0;
                    int i8 = u3cVar3.videoIndex;
                    boolean z4 = i8 > 0;
                    if (z3) {
                        if (z4) {
                            return i8 - i7;
                        }
                        return -1;
                    }
                    if (!z4) {
                        int i9 = u3cVar2.active_date;
                        int i10 = u3cVar3.active_date;
                        if (i9 != 0) {
                            if (i10 != 0) {
                                return Integer.compare(i10, i9);
                            }
                            return -1;
                        }
                        if (i10 == 0) {
                            long G1 = dc7.G1(u3cVar2.peer);
                            long j = i3;
                            if (G1 == j) {
                                return -1;
                            }
                            if (dc7.G1(u3cVar3.peer) != j) {
                                if (w) {
                                    long j2 = u3cVar2.raise_hand_rating;
                                    long j3 = u3cVar3.raise_hand_rating;
                                    if (j2 != 0) {
                                        if (j3 != 0) {
                                            return Long.compare(j3, j2);
                                        }
                                        return -1;
                                    }
                                }
                                return oe2.this.b.join_date_asc ? Integer.compare(u3cVar2.date, u3cVar3.date) : Integer.compare(u3cVar3.date, u3cVar2.date);
                            }
                        }
                    }
                    return 1;
                }
            });
        } catch (Exception unused) {
        }
        u3c u3cVar2 = arrayList.isEmpty() ? null : (u3c) h50.g(1, arrayList);
        char c2 = 2;
        if ((E(u3cVar2, false, this) || E(u3cVar2, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!qe2.w(14, O0) || u3cVar2.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                u3c u3cVar3 = arrayList.get(i7);
                char c3 = c2;
                if (u3cVar3.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(u3cVar3, false);
                    c = c3;
                    z = z2;
                    this.d.l(dc7.G1(u3cVar3.peer));
                    i2 = 5000;
                    arrayList.remove(5000);
                }
                i8++;
                z2 = z;
                i7 = i2;
                c2 = c;
            }
        }
        boolean z3 = z2;
        d();
        if (!this.x && z3 && (pe2Var = this.z) != null) {
            arrayList3.add(pe2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            u3c u3cVar4 = arrayList.get(i10);
            if (!this.x || u3cVar4.videoIndex == 0) {
                arrayList4.add(u3cVar4);
            } else {
                boolean z4 = u3cVar4.self;
                HashMap hashMap = this.i;
                if (!z4 && E(u3cVar4, true, this) && E(u3cVar4, false, this)) {
                    pe2 pe2Var3 = (pe2) hashMap.get(u3cVar4.videoEndpoint);
                    if (pe2Var3 == null) {
                        pe2Var3 = new pe2(u3cVar4, false);
                        hashMap.put(u3cVar4.videoEndpoint, pe2Var3);
                    } else {
                        pe2Var3.a = u3cVar4;
                        pe2Var3.b = false;
                    }
                    pe2 pe2Var4 = (pe2) hashMap.get(u3cVar4.presentationEndpoint);
                    if (pe2Var4 == null) {
                        pe2Var4 = new pe2(u3cVar4, true);
                    } else {
                        pe2Var4.a = u3cVar4;
                        pe2Var4.b = true;
                    }
                    arrayList3.add(pe2Var3);
                    if (pe2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(pe2Var4);
                    if (pe2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (u3cVar4.self) {
                    if (E(u3cVar4, true, this)) {
                        arrayList3.add(new pe2(u3cVar4, true));
                    }
                    if (E(u3cVar4, false, this)) {
                        arrayList3.add(new pe2(u3cVar4, false));
                    }
                } else {
                    boolean E3 = E(u3cVar4, true, this);
                    pe2 pe2Var5 = (pe2) hashMap.get(E3 ? u3cVar4.presentationEndpoint : u3cVar4.videoEndpoint);
                    if (pe2Var5 == null) {
                        pe2Var5 = new pe2(u3cVar4, E3);
                        hashMap.put(E3 ? u3cVar4.presentationEndpoint : u3cVar4.videoEndpoint, pe2Var5);
                    } else {
                        pe2Var5.a = u3cVar4;
                        pe2Var5.b = E3;
                    }
                    arrayList3.add(pe2Var5);
                    if (pe2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            u3c u3cVar5 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(gj3.n(u3cVar5.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                u3c u3cVar6 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(gj3.n(u3cVar6.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                u3c u3cVar7 = arrayList.get(i4);
                i4++;
                long n = gj3.n(u3cVar7.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (og5.t5 || arrayList3.size() % 2 != 1) {
            return;
        }
        arrayList3.add((pe2) arrayList3.remove(i9));
    }

    public final void C(int i, String str) {
        this.w = !this.w;
        ube ubeVar = new ube();
        ubeVar.call = h(this.a);
        ubeVar.start = this.w;
        byte b = 2;
        if (str != null) {
            ubeVar.title = str;
            ubeVar.flags |= 2;
        }
        if (i == 1 || i == 2) {
            ubeVar.flags |= 4;
            ubeVar.video = true;
            ubeVar.video_portrait = i == 1;
        }
        ConnectionsManager.getInstance(this.C.a).sendRequest(ubeVar, new ke2(this, b));
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
    }

    public final void a(long j) {
        if (this.d.f(j) == null) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.n;
            if (hashSet.contains(valueOf)) {
                return;
            }
            hashSet.add(Long.valueOf(j));
            this.j.add(Long.valueOf(j));
            this.o.remove(Long.valueOf(j));
            B();
            ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void b(boolean z) {
        long i = i();
        if (this.d.h(i) < 0) {
            x3c x3cVar = new x3c();
            x3cVar.peer = this.J;
            x3cVar.muted = true;
            x3cVar.self = true;
            x3cVar.video_joined = this.b.can_start_video;
            bxb O0 = mk7.w1(this.C.a).O0(Long.valueOf(this.c));
            x3cVar.can_self_unmute = !this.b.join_muted || qe2.w(14, O0);
            x3cVar.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (qe2.w(14, O0) || !qe2.T(O0) || O0.megagroup || x3cVar.can_self_unmute) {
                x3cVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            j5 j5Var = this.C;
            if (i > 0) {
                l2d c2 = mk7.w1(j5Var.a).c2(i);
                if (c2 != null) {
                    x3cVar.about = c2.about;
                }
            } else {
                dxb P0 = mk7.w1(j5Var.a).P0(-i);
                if (P0 != null) {
                    x3cVar.about = P0.about;
                }
            }
            this.d.k(i, x3cVar);
            this.e.add(x3cVar);
            B();
            if (z) {
                ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final boolean c() {
        VoIPService sharedInstance;
        return this.x && (((sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) || this.y < this.b.unmuted_video_limit);
    }

    public final void d() {
        boolean z = this.E;
        je2 je2Var = this.D;
        if (z) {
            nm.r(je2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            u3c u3cVar = (u3c) arrayList.get(i2);
            int i3 = currentTime - u3cVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(u3cVar.date, u3cVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            nm.i3(je2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (z21.a) {
                ug4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (this.H.isEmpty()) {
            return;
        }
        je2 je2Var = new je2(this, (byte) 3);
        this.M = je2Var;
        nm.i3(je2Var, 1000L);
    }

    public final void f() {
        if (this.z != null) {
            return;
        }
        x3c x3cVar = new x3c();
        hlc hlcVar = new hlc();
        x3cVar.peer = hlcVar;
        hlcVar.channel_id = this.c;
        x3cVar.muted = true;
        v3c v3cVar = new v3c();
        x3cVar.video = v3cVar;
        v3cVar.paused = true;
        v3cVar.endpoint = "";
        this.z = new pe2(x3cVar, false);
    }

    public final void g(List list) {
        if (!this.B || this.A == null) {
            pe2 pe2Var = this.A;
            u3c x3cVar = pe2Var != null ? pe2Var.a : new x3c();
            jlc jlcVar = new jlc();
            x3cVar.peer = jlcVar;
            jlcVar.channel_id = this.c;
            x3cVar.video = new v3c();
            w3c w3cVar = new w3c();
            w3cVar.semantics = "SIM";
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w3cVar.sources.add(Integer.valueOf(((z3c) it.next()).channel));
            }
            x3cVar.video.source_groups.add(w3cVar);
            x3cVar.video.endpoint = "unified";
            x3cVar.videoEndpoint = "unified";
            this.A = new pe2(x3cVar, false);
            B();
            nm.h3(new je2(this, (byte) 0));
        }
    }

    public final y6c h(boolean z) {
        r3c r3cVar = this.b;
        if (r3cVar == null) {
            return null;
        }
        if (z) {
            if (r3cVar.invite_link == null) {
                return null;
            }
            b7c b7cVar = new b7c();
            b7cVar.slug = (String) oq1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return b7cVar;
        }
        z6c z6cVar = new z6c();
        r3c r3cVar2 = this.b;
        z6cVar.id = r3cVar2.id;
        z6cVar.access_hash = r3cVar2.access_hash;
        return z6cVar;
    }

    public final long i() {
        ukc ukcVar = this.J;
        return ukcVar != null ? dc7.G1(ukcVar) : t9f.h(this.C.a).e();
    }

    public final boolean k() {
        return (this.b.flags & 128) != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.v) {
                return;
            }
            this.t = false;
            this.s = null;
        }
        if (this.t || this.e.size() > 5000) {
            return;
        }
        byte b = 1;
        if (z) {
            this.v = true;
        }
        this.u = true;
        bbe bbeVar = new bbe();
        bbeVar.call = h(this.a);
        String str = this.s;
        if (str == null) {
            str = "";
        }
        bbeVar.offset = str;
        bbeVar.limit = this.a ? mk7.w1(this.C.a).r4.O3.f() : 20;
        ConnectionsManager.getInstance(this.C.a).sendRequest(bbeVar, new mk1(this, z, bbeVar, b));
    }

    public final void m(ArrayList arrayList, boolean z, hu0 hu0Var) {
        HashSet hashSet = z ? this.K : this.L;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (hashSet.contains(arrayList.get(i))) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = this.F + 1;
        this.F = i2;
        this.G.add(Integer.valueOf(i2));
        hashSet.addAll(arrayList);
        bbe bbeVar = new bbe();
        bbeVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                bbeVar.ids.add(mk7.w1(this.C.a).n1(longValue));
            } else {
                bbeVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        bbeVar.offset = "";
        bbeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(bbeVar, new vv0((Object) this, i2, (Object) hu0Var, (Object) arrayList, (Object) hashSet, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        u3c u3cVar;
        boolean z2;
        u3c u3cVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        u3c u3cVar3 = (u3c) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        sp6 sp6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            sp6 sp6Var2 = this.d;
            if (m != 0) {
                this.d = new sp6();
                sp6Var = sp6Var2;
            } else {
                sp6Var2.b();
            }
            arrayList2.clear();
            this.p.clear();
            this.q.clear();
            this.r.clear();
            this.G.clear();
        }
        this.s = str2;
        if (arrayList.isEmpty() || TextUtils.isEmpty(this.s)) {
            this.t = true;
        }
        if (TextUtils.isEmpty(str)) {
            r3c r3cVar = this.b;
            r3cVar.version = i;
            r3cVar.participants_count = i2;
            if (z21.a) {
                h50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        ex7.f(this.C.a).k(ex7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 != size) {
                u3cVar = (u3c) arrayList.get(i3);
                z4 = z4;
                if (u3cVar.self) {
                    z4 = true;
                }
            } else if (!z || u3cVar3 == null || z4) {
                z2 = z3;
                i3++;
                z3 = z2;
                z4 = z4;
            } else {
                u3cVar = u3cVar3;
                z4 = z4;
            }
            u3c u3cVar4 = (u3c) this.d.f(dc7.G1(u3cVar.peer));
            if (u3cVar4 != null) {
                arrayList2.remove(u3cVar4);
                o(u3cVar4, z3);
                if (u3cVar4.self) {
                    max2 = u3cVar4.active_date;
                    u3cVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(u3cVar.active_date, u3cVar4.active_date);
                    u3cVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != u3cVar.lastVisibleDate) {
                    u3cVar.active_date = max2;
                }
            } else if (sp6Var != null && (u3cVar2 = (u3c) sp6Var.f(dc7.G1(u3cVar.peer))) != null) {
                if (u3cVar2.self) {
                    max = u3cVar2.active_date;
                    u3cVar.lastTypingDate = max;
                } else {
                    max = Math.max(u3cVar.active_date, u3cVar2.active_date);
                    u3cVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != u3cVar.lastVisibleDate) {
                    u3cVar.active_date = max;
                } else {
                    u3cVar.active_date = u3cVar2.active_date;
                }
                this.d.k(dc7.G1(u3cVar.peer), u3cVar);
                arrayList2.add(u3cVar);
                o(u3cVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(dc7.G1(u3cVar.peer), u3cVar);
            arrayList2.add(u3cVar);
            o(u3cVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        ex7 f = ex7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(ex7.x2, objArr);
        x();
    }

    public final void o(u3c u3cVar, boolean z) {
        int i;
        int i2 = u3cVar.source;
        SparseArray sparseArray = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray.put(i2, u3cVar);
            } else {
                sparseArray.remove(i2);
            }
        }
        int i3 = 0;
        while (i3 < 2) {
            v3c v3cVar = i3 == 0 ? u3cVar.video : u3cVar.presentation;
            if (v3cVar != null) {
                if ((v3cVar.flags & 2) != 0 && (i = v3cVar.audio_source) != 0) {
                    if (z) {
                        sparseArray.put(i, u3cVar);
                    } else {
                        sparseArray.remove(i);
                    }
                }
                SparseArray sparseArray2 = i3 == 0 ? this.q : this.r;
                int size = v3cVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    w3c w3cVar = v3cVar.source_groups.get(i4);
                    int size2 = w3cVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = w3cVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray2.put(intValue, u3cVar);
                        } else {
                            sparseArray2.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = v3cVar.endpoint;
                    if (i3 == 0) {
                        u3cVar.videoEndpoint = str;
                    } else {
                        u3cVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    u3cVar.videoEndpoint = null;
                } else {
                    u3cVar.presentationEndpoint = null;
                }
            }
            i3++;
        }
    }

    public final void p(r3c r3cVar) {
        if (this.b.version < r3cVar.version) {
            this.s = null;
            l(true);
        }
        hre.a(this.b, r3cVar);
        this.b = r3cVar;
        this.w = this.b.record_start_date != 0;
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(fyc fycVar, boolean z) {
        long j;
        v3c v3cVar;
        byte b = 2;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = fycVar.participants.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (fycVar.participants.get(i).versioned) {
                    int i2 = this.b.version;
                    int i3 = i2 + 1;
                    int i4 = fycVar.version;
                    if (i3 < i4) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (z21.a) {
                            h50.q(fycVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(fycVar);
                        if (this.M == null) {
                            je2 je2Var = new je2(this, b);
                            this.M = je2Var;
                            nm.i3(je2Var, 1500L);
                            return;
                        }
                        return;
                    }
                    if (i4 < i2) {
                        if (z21.a) {
                            ug4.b("ignore processParticipantsUpdate because of version");
                            return;
                        }
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
        long i5 = i();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = this.e;
        int i6 = !arrayList.isEmpty() ? ((u3c) h50.g(1, arrayList)).date : 0;
        ex7.f(this.C.a).k(ex7.C2, Long.valueOf(elapsedRealtime));
        int size2 = fycVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            u3c u3cVar = fycVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = dc7.G1(u3cVar.peer);
            if (z21.a) {
                StringBuilder o = nu8.o(G1, "process participant ", " left = ");
                o.append(u3cVar.left);
                o.append(" versioned ");
                o.append(u3cVar.versioned);
                o.append(" flags = ");
                o.append(u3cVar.flags);
                o.append(" self = ");
                o.append(i5);
                o.append(" volume = ");
                h50.q(u3cVar.volume, o);
            }
            u3c u3cVar2 = (u3c) this.d.f(G1);
            boolean z9 = u3cVar.left;
            int i8 = size2;
            long j5 = i5;
            sp6 sp6Var = this.P;
            if (z9) {
                if (u3cVar2 == null && fycVar.version == this.b.version) {
                    if (z21.a) {
                        ug4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (u3cVar2 != null) {
                    this.d.l(G1);
                    o(u3cVar2, false);
                    arrayList.remove(u3cVar2);
                    this.g.remove(u3cVar2);
                    if (sp6Var.g(G1, null) != null) {
                        j5 j5Var = this.C;
                        if (G1 > j4) {
                            j = elapsedRealtime;
                            k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = nu8.o(G1, "left remove from speaking ", " ");
                            o2.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = nu8.o(G1, "left remove from speaking ", " ");
                            o3.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o3.toString());
                        }
                        sp6Var.l(G1);
                        z6 = z8;
                    } else {
                        j = elapsedRealtime;
                    }
                    int i9 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.f;
                        if (i9 >= arrayList2.size()) {
                            break;
                        }
                        if (dc7.G1(((pe2) arrayList2.get(i9)).a.peer) == dc7.G1(u3cVar2.peer)) {
                            arrayList2.remove(i9);
                            i9--;
                        }
                        i9++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                r3c r3cVar = this.b;
                int i10 = r3cVar.participants_count - 1;
                r3cVar.participants_count = i10;
                if (i10 < 0) {
                    r3cVar.participants_count = 0;
                }
            } else {
                j = elapsedRealtime;
                Long valueOf = Long.valueOf(G1);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    Long valueOf2 = Long.valueOf(G1);
                    hashSet.remove(valueOf2);
                    this.j.remove(valueOf2);
                }
                if (u3cVar2 != null) {
                    if (z21.a) {
                        ug4.b("new participant, update old");
                    }
                    u3cVar2.muted = u3cVar.muted;
                    if (u3cVar.muted && sp6Var.g(G1, null) != null) {
                        sp6Var.l(G1);
                        j5 j5Var2 = this.C;
                        if (G1 > j4) {
                            k2d b22 = mk7.w1(j5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = nu8.o(G1, "muted remove from speaking ", " ");
                            o4.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            bxb O02 = mk7.w1(j5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = nu8.o(G1, "muted remove from speaking ", " ");
                            o5.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o5.toString());
                        }
                        z6 = z8;
                    }
                    if (u3cVar.min) {
                        int i11 = u3cVar.flags;
                        if ((i11 & 128) != 0 && (u3cVar2.flags & 128) == 0) {
                            u3cVar.flags = i11 & (-129);
                        }
                        if (u3cVar.volume_by_admin && u3cVar2.volume_by_admin) {
                            u3cVar2.volume = u3cVar.volume;
                        }
                    } else {
                        u3cVar2.volume = u3cVar.volume;
                        u3cVar2.muted_by_you = u3cVar.muted_by_you;
                    }
                    u3cVar2.flags = u3cVar.flags;
                    u3cVar2.can_self_unmute = u3cVar.can_self_unmute;
                    u3cVar2.video_joined = u3cVar.video_joined;
                    if (u3cVar2.raise_hand_rating == j4 && u3cVar.raise_hand_rating != j4) {
                        u3cVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    u3cVar2.raise_hand_rating = u3cVar.raise_hand_rating;
                    u3cVar2.date = u3cVar.date;
                    int max = Math.max(u3cVar2.active_date, u3cVar.active_date);
                    u3cVar2.lastTypingDate = max;
                    if (j != u3cVar2.lastVisibleDate) {
                        u3cVar2.active_date = max;
                    }
                    if (u3cVar2.source == u3cVar.source && j(u3cVar2.video, u3cVar.video) && j(u3cVar2.presentation, u3cVar.presentation)) {
                        v3c v3cVar2 = u3cVar2.video;
                        if (v3cVar2 != null && (v3cVar = u3cVar.video) != null) {
                            v3cVar2.paused = v3cVar.paused;
                        }
                    } else {
                        o(u3cVar2, false);
                        u3cVar2.video = u3cVar.video;
                        u3cVar2.presentation = u3cVar.presentation;
                        u3cVar2.source = u3cVar.source;
                        o(u3cVar2, z8);
                        u3cVar.presentationEndpoint = u3cVar2.presentationEndpoint;
                        u3cVar.videoEndpoint = u3cVar2.videoEndpoint;
                        u3cVar.videoIndex = u3cVar2.videoIndex;
                    }
                } else {
                    if (u3cVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        r3c r3cVar2 = this.b;
                        r3cVar2.participants_count++;
                        if (fycVar.version == r3cVar2.version) {
                            if (z21.a) {
                                ug4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (z21.a) {
                            ug4.b("new participant, just joined");
                        }
                    }
                    if (u3cVar.raise_hand_rating != j4) {
                        u3cVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || u3cVar.date <= i6 || u3cVar.active_date != 0 || u3cVar.can_self_unmute || !u3cVar.muted || !u3cVar.min || this.t) {
                        arrayList.add(u3cVar);
                    }
                    this.d.k(G1, u3cVar);
                    o(u3cVar, true);
                }
                if (G1 == j5 && u3cVar.active_date == 0 && (u3cVar.can_self_unmute || !u3cVar.muted)) {
                    u3cVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
                }
                z5 = true;
            }
            if (G1 == j5) {
                z7 = true;
            }
            i7++;
            j2 = j4;
            size2 = i8;
            i5 = j5;
            elapsedRealtime = j;
            z2 = true;
            z4 = true;
        }
        int i12 = fycVar.version;
        r3c r3cVar3 = this.b;
        if (i12 > r3cVar3.version) {
            r3cVar3.version = i12;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (z21.a) {
            h50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            bbe bbeVar = new bbe();
            bbeVar.call = h(this.a);
            bbeVar.offset = "";
            bbeVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(bbeVar, new ke2(this, (byte) 0));
        }
        if (z4) {
            if (z5) {
                B();
            }
            ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            ex7.f(this.C.a).k(ex7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        ex7.f(this.C.a).k(ex7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            u3c u3cVar = (u3c) this.d.f(l.longValue());
            if (u3cVar == null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(l);
            } else if (i - u3cVar.lastTypingDate > 10) {
                if (u3cVar.lastVisibleDate != i) {
                    u3cVar.active_date = i;
                }
                u3cVar.lastTypingDate = i;
                z = true;
            }
        }
        if (arrayList2 != null) {
            m(arrayList2, true, null);
        }
        if (z) {
            B();
            ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        ua uaVar = new ua((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, uaVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                fyc fycVar = (fyc) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = fycVar.version;
                char c = (i2 == i3 || i == i3) ? (char) 0 : i < i3 ? (char) 1 : (char) 2;
                if (c == 0) {
                    q(fycVar, true);
                    arrayList.remove(0);
                    z = true;
                } else {
                    if (c == 1) {
                        if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                            if (z21.a) {
                                ug4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                            }
                            if (z) {
                                this.I = System.currentTimeMillis();
                                return;
                            }
                            return;
                        }
                        if (z21.a) {
                            ug4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
                        }
                        this.I = 0L;
                        arrayList.clear();
                        this.s = null;
                        l(true);
                        return;
                    }
                    arrayList.remove(0);
                }
            }
            arrayList.clear();
            if (z21.a) {
                ug4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        vae vaeVar = new vae();
        vaeVar.call = h(this.a);
        vaeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(vaeVar, new ke2(this, (byte) 3));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(j5 j5Var, long j, ijd ijdVar) {
        this.c = j;
        this.C = j5Var;
        r3c r3cVar = this.b;
        r3c r3cVar2 = ijdVar.call;
        hre.a(r3cVar, r3cVar2);
        this.b = r3cVar2;
        int i = r3cVar2.record_start_date;
        this.w = i != 0;
        int size = ijdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            u3c u3cVar = ijdVar.participants.get(i2);
            this.d.k(dc7.G1(u3cVar.peer), u3cVar);
            this.e.add(u3cVar);
            o(u3cVar, true);
        }
        B();
        this.s = ijdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(j5 j5Var, r3c r3cVar) {
        this.c = 0L;
        this.C = j5Var;
        hre.a(this.b, r3cVar);
        this.b = r3cVar;
        this.w = r3cVar.record_start_date != 0;
        B();
        l(true);
        f();
        if (r3cVar.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void x() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.C.a || sharedInstance.getChat() == null || sharedInstance.getChat().id != (-this.c)) {
            return;
        }
        sharedInstance.setParticipantsVolume();
    }

    public final void y(g8c g8cVar) {
        if (g8cVar == null) {
            this.J = null;
            return;
        }
        if (g8cVar instanceof p8c) {
            llc llcVar = new llc();
            this.J = llcVar;
            llcVar.user_id = t9f.h(this.C.a).e();
        } else if (g8cVar instanceof q8c) {
            llc llcVar2 = new llc();
            this.J = llcVar2;
            llcVar2.user_id = g8cVar.user_id;
        } else if (g8cVar instanceof m8c) {
            jlc jlcVar = new jlc();
            this.J = jlcVar;
            jlcVar.chat_id = g8cVar.chat_id;
        } else {
            hlc hlcVar = new hlc();
            this.J = hlcVar;
            hlcVar.channel_id = g8cVar.channel_id;
        }
    }

    public final void z(String str) {
        tae taeVar = new tae();
        taeVar.call = h(this.a);
        taeVar.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(taeVar, new ke2(this, (byte) 1));
    }
}
