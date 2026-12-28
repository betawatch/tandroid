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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ne2 {
    public static int R;
    public oe2 A;
    public boolean B;
    public j5 C;
    public boolean E;
    public int F;
    public long I;
    public cic J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public a1c b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public oe2 z;
    public xo6 d = new xo6();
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
    public final ie2 D = new ie2(this, 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final xo6 P = new xo6();
    public final o1 Q = new o1(this, 21);

    public static boolean E(d1c d1cVar, boolean z, ne2 ne2Var) {
        VoIPService sharedInstance;
        oe2 oe2Var;
        if (d1cVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (d1cVar.self) {
            return sharedInstance.getVideoState(z) == 2;
        }
        oe2 oe2Var2 = ne2Var.A;
        if ((oe2Var2 != null && oe2Var2.a == d1cVar) || (((oe2Var = ne2Var.z) != null && oe2Var.a == d1cVar) || ne2Var.d.f(xa7.G1(d1cVar.peer)) != null)) {
            if (z) {
                return d1cVar.presentation != null;
            }
            if (d1cVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(e1c e1cVar, e1c e1cVar2) {
        if (e1cVar == null) {
            return e1cVar2 == null;
        }
        if (e1cVar2 != null && TextUtils.equals(e1cVar.endpoint, e1cVar2.endpoint) && e1cVar.source_groups.size() == e1cVar2.source_groups.size()) {
            int size = e1cVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                f1c f1cVar = e1cVar.source_groups.get(i);
                f1c f1cVar2 = e1cVar2.source_groups.get(i);
                if (TextUtils.equals(f1cVar.semantics, f1cVar2.semantics) && f1cVar.sources.size() == f1cVar2.sources.size()) {
                    int size2 = f1cVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (f1cVar2.sources.contains(f1cVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        a1c a1cVar = this.b;
        return a1cVar.participants_count > 0 || a1cVar.rtmp_stream || k();
    }

    public final void B() {
        ArrayList<d1c> arrayList;
        ArrayList arrayList2;
        int i;
        int size;
        oe2 oe2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        tub O0 = gj7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = pe2.w(14, O0);
        oe2 oe2Var2 = this.A;
        if (oe2Var2 != null) {
            arrayList3.add(oe2Var2);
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
            d1c d1cVar = arrayList.get(i5);
            boolean E = E(d1cVar, false, this);
            boolean E2 = E(d1cVar, true, this);
            if (!d1cVar.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(fj3.n(d1cVar.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (E || E2) {
                if (!this.x) {
                    d1cVar.videoIndex = 0;
                } else if (d1cVar.videoIndex == 0) {
                    if (d1cVar.self) {
                        d1cVar.videoIndex = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    } else {
                        int i6 = R + 1;
                        R = i6;
                        d1cVar.videoIndex = i6;
                    }
                }
                z2 = true;
            } else if (d1cVar.self || !this.x || (d1cVar.video == null && d1cVar.presentation == null)) {
                d1cVar.videoIndex = 0;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() { // from class: le2
                /* JADX WARN: Code restructure failed: missing block: B:35:0x005a, code lost:
                
                    if (r6 != 0) goto L36;
                 */
                @Override // java.util.Comparator
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final int compare(Object obj, Object obj2) {
                    d1c d1cVar2 = (d1c) obj;
                    d1c d1cVar3 = (d1c) obj2;
                    int i7 = d1cVar2.videoIndex;
                    boolean z3 = i7 > 0;
                    int i8 = d1cVar3.videoIndex;
                    boolean z4 = i8 > 0;
                    if (z3) {
                        if (z4) {
                            return i8 - i7;
                        }
                        return -1;
                    }
                    if (!z4) {
                        int i9 = d1cVar2.active_date;
                        int i10 = d1cVar3.active_date;
                        if (i9 != 0) {
                            if (i10 != 0) {
                                return Integer.compare(i10, i9);
                            }
                            return -1;
                        }
                        if (i10 == 0) {
                            long G1 = xa7.G1(d1cVar2.peer);
                            long j = i3;
                            if (G1 == j) {
                                return -1;
                            }
                            if (xa7.G1(d1cVar3.peer) != j) {
                                if (w) {
                                    long j2 = d1cVar2.raise_hand_rating;
                                    long j3 = d1cVar3.raise_hand_rating;
                                    if (j2 != 0) {
                                        if (j3 != 0) {
                                            return Long.compare(j3, j2);
                                        }
                                        return -1;
                                    }
                                }
                                return ne2.this.b.join_date_asc ? Integer.compare(d1cVar2.date, d1cVar3.date) : Integer.compare(d1cVar3.date, d1cVar2.date);
                            }
                        }
                    }
                    return 1;
                }
            });
        } catch (Exception unused) {
        }
        d1c d1cVar2 = arrayList.isEmpty() ? null : (d1c) h50.g(1, arrayList);
        char c2 = 2;
        if ((E(d1cVar2, false, this) || E(d1cVar2, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!pe2.w(14, O0) || d1cVar2.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                d1c d1cVar3 = arrayList.get(i7);
                char c3 = c2;
                if (d1cVar3.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(d1cVar3, false);
                    c = c3;
                    z = z2;
                    this.d.l(xa7.G1(d1cVar3.peer));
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
        if (!this.x && z3 && (oe2Var = this.z) != null) {
            arrayList3.add(oe2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            d1c d1cVar4 = arrayList.get(i10);
            if (!this.x || d1cVar4.videoIndex == 0) {
                arrayList4.add(d1cVar4);
            } else {
                boolean z4 = d1cVar4.self;
                HashMap hashMap = this.i;
                if (!z4 && E(d1cVar4, true, this) && E(d1cVar4, false, this)) {
                    oe2 oe2Var3 = (oe2) hashMap.get(d1cVar4.videoEndpoint);
                    if (oe2Var3 == null) {
                        oe2Var3 = new oe2(d1cVar4, false);
                        hashMap.put(d1cVar4.videoEndpoint, oe2Var3);
                    } else {
                        oe2Var3.a = d1cVar4;
                        oe2Var3.b = false;
                    }
                    oe2 oe2Var4 = (oe2) hashMap.get(d1cVar4.presentationEndpoint);
                    if (oe2Var4 == null) {
                        oe2Var4 = new oe2(d1cVar4, true);
                    } else {
                        oe2Var4.a = d1cVar4;
                        oe2Var4.b = true;
                    }
                    arrayList3.add(oe2Var3);
                    if (oe2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(oe2Var4);
                    if (oe2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (d1cVar4.self) {
                    if (E(d1cVar4, true, this)) {
                        arrayList3.add(new oe2(d1cVar4, true));
                    }
                    if (E(d1cVar4, false, this)) {
                        arrayList3.add(new oe2(d1cVar4, false));
                    }
                } else {
                    boolean E3 = E(d1cVar4, true, this);
                    oe2 oe2Var5 = (oe2) hashMap.get(E3 ? d1cVar4.presentationEndpoint : d1cVar4.videoEndpoint);
                    if (oe2Var5 == null) {
                        oe2Var5 = new oe2(d1cVar4, E3);
                        hashMap.put(E3 ? d1cVar4.presentationEndpoint : d1cVar4.videoEndpoint, oe2Var5);
                    } else {
                        oe2Var5.a = d1cVar4;
                        oe2Var5.b = E3;
                    }
                    arrayList3.add(oe2Var5);
                    if (oe2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            d1c d1cVar5 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(fj3.n(d1cVar5.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                d1c d1cVar6 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(fj3.n(d1cVar6.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                d1c d1cVar7 = arrayList.get(i4);
                i4++;
                long n = fj3.n(d1cVar7.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (mg5.t5 || arrayList3.size() % 2 != 1) {
            return;
        }
        arrayList3.add((oe2) arrayList3.remove(i9));
    }

    public final void C(int i, String str) {
        this.w = !this.w;
        x8e x8eVar = new x8e();
        x8eVar.call = h(this.a);
        x8eVar.start = this.w;
        byte b = 2;
        if (str != null) {
            x8eVar.title = str;
            x8eVar.flags |= 2;
        }
        if (i == 1 || i == 2) {
            x8eVar.flags |= 4;
            x8eVar.video = true;
            x8eVar.video_portrait = i == 1;
        }
        ConnectionsManager.getInstance(this.C.a).sendRequest(x8eVar, new je2(this, b));
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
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
            yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void b(boolean z) {
        long i = i();
        if (this.d.h(i) < 0) {
            g1c g1cVar = new g1c();
            g1cVar.peer = this.J;
            g1cVar.muted = true;
            g1cVar.self = true;
            g1cVar.video_joined = this.b.can_start_video;
            tub O0 = gj7.w1(this.C.a).O0(Long.valueOf(this.c));
            g1cVar.can_self_unmute = !this.b.join_muted || pe2.w(14, O0);
            g1cVar.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (pe2.w(14, O0) || !pe2.T(O0) || O0.megagroup || g1cVar.can_self_unmute) {
                g1cVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            j5 j5Var = this.C;
            if (i > 0) {
                rzc c2 = gj7.w1(j5Var.a).c2(i);
                if (c2 != null) {
                    g1cVar.about = c2.about;
                }
            } else {
                vub P0 = gj7.w1(j5Var.a).P0(-i);
                if (P0 != null) {
                    g1cVar.about = P0.about;
                }
            }
            this.d.k(i, g1cVar);
            this.e.add(g1cVar);
            B();
            if (z) {
                yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final boolean c() {
        VoIPService sharedInstance;
        return this.x && (((sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) || this.y < this.b.unmuted_video_limit);
    }

    public final void d() {
        boolean z = this.E;
        ie2 ie2Var = this.D;
        if (z) {
            nm.r(ie2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            d1c d1cVar = (d1c) arrayList.get(i2);
            int i3 = currentTime - d1cVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(d1cVar.date, d1cVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            nm.i3(ie2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (y21.a) {
                tg4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (this.H.isEmpty()) {
            return;
        }
        ie2 ie2Var = new ie2(this, (byte) 3);
        this.M = ie2Var;
        nm.i3(ie2Var, 1000L);
    }

    public final void f() {
        if (this.z != null) {
            return;
        }
        g1c g1cVar = new g1c();
        pic picVar = new pic();
        g1cVar.peer = picVar;
        picVar.channel_id = this.c;
        g1cVar.muted = true;
        e1c e1cVar = new e1c();
        g1cVar.video = e1cVar;
        e1cVar.paused = true;
        e1cVar.endpoint = "";
        this.z = new oe2(g1cVar, false);
    }

    public final void g(List list) {
        if (!this.B || this.A == null) {
            oe2 oe2Var = this.A;
            d1c g1cVar = oe2Var != null ? oe2Var.a : new g1c();
            ric ricVar = new ric();
            g1cVar.peer = ricVar;
            ricVar.channel_id = this.c;
            g1cVar.video = new e1c();
            f1c f1cVar = new f1c();
            f1cVar.semantics = "SIM";
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f1cVar.sources.add(Integer.valueOf(((i1c) it.next()).channel));
            }
            g1cVar.video.source_groups.add(f1cVar);
            g1cVar.video.endpoint = "unified";
            g1cVar.videoEndpoint = "unified";
            this.A = new oe2(g1cVar, false);
            B();
            nm.h3(new ie2(this, (byte) 0));
        }
    }

    public final h4c h(boolean z) {
        a1c a1cVar = this.b;
        if (a1cVar == null) {
            return null;
        }
        if (z) {
            if (a1cVar.invite_link == null) {
                return null;
            }
            k4c k4cVar = new k4c();
            k4cVar.slug = (String) mq1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return k4cVar;
        }
        i4c i4cVar = new i4c();
        a1c a1cVar2 = this.b;
        i4cVar.id = a1cVar2.id;
        i4cVar.access_hash = a1cVar2.access_hash;
        return i4cVar;
    }

    public final long i() {
        cic cicVar = this.J;
        return cicVar != null ? xa7.G1(cicVar) : b6f.h(this.C.a).e();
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
        e8e e8eVar = new e8e();
        e8eVar.call = h(this.a);
        String str = this.s;
        if (str == null) {
            str = "";
        }
        e8eVar.offset = str;
        e8eVar.limit = this.a ? gj7.w1(this.C.a).r4.M3.f() : 20;
        ConnectionsManager.getInstance(this.C.a).sendRequest(e8eVar, new lk1(this, z, e8eVar, b));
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
        e8e e8eVar = new e8e();
        e8eVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                e8eVar.ids.add(gj7.w1(this.C.a).n1(longValue));
            } else {
                e8eVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        e8eVar.offset = "";
        e8eVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(e8eVar, new vv0((Object) this, i2, (Object) hu0Var, (Object) arrayList, (Object) hashSet, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        d1c d1cVar;
        boolean z2;
        d1c d1cVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        d1c d1cVar3 = (d1c) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        xo6 xo6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            xo6 xo6Var2 = this.d;
            if (m != 0) {
                this.d = new xo6();
                xo6Var = xo6Var2;
            } else {
                xo6Var2.b();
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
            a1c a1cVar = this.b;
            a1cVar.version = i;
            a1cVar.participants_count = i2;
            if (y21.a) {
                h50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        yv7.f(this.C.a).k(yv7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 != size) {
                d1cVar = (d1c) arrayList.get(i3);
                z4 = z4;
                if (d1cVar.self) {
                    z4 = true;
                }
            } else if (!z || d1cVar3 == null || z4) {
                z2 = z3;
                i3++;
                z3 = z2;
                z4 = z4;
            } else {
                d1cVar = d1cVar3;
                z4 = z4;
            }
            d1c d1cVar4 = (d1c) this.d.f(xa7.G1(d1cVar.peer));
            if (d1cVar4 != null) {
                arrayList2.remove(d1cVar4);
                o(d1cVar4, z3);
                if (d1cVar4.self) {
                    max2 = d1cVar4.active_date;
                    d1cVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(d1cVar.active_date, d1cVar4.active_date);
                    d1cVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != d1cVar.lastVisibleDate) {
                    d1cVar.active_date = max2;
                }
            } else if (xo6Var != null && (d1cVar2 = (d1c) xo6Var.f(xa7.G1(d1cVar.peer))) != null) {
                if (d1cVar2.self) {
                    max = d1cVar2.active_date;
                    d1cVar.lastTypingDate = max;
                } else {
                    max = Math.max(d1cVar.active_date, d1cVar2.active_date);
                    d1cVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != d1cVar.lastVisibleDate) {
                    d1cVar.active_date = max;
                } else {
                    d1cVar.active_date = d1cVar2.active_date;
                }
                this.d.k(xa7.G1(d1cVar.peer), d1cVar);
                arrayList2.add(d1cVar);
                o(d1cVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(xa7.G1(d1cVar.peer), d1cVar);
            arrayList2.add(d1cVar);
            o(d1cVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        yv7 f = yv7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(yv7.x2, objArr);
        x();
    }

    public final void o(d1c d1cVar, boolean z) {
        int i;
        int i2 = d1cVar.source;
        SparseArray sparseArray = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray.put(i2, d1cVar);
            } else {
                sparseArray.remove(i2);
            }
        }
        int i3 = 0;
        while (i3 < 2) {
            e1c e1cVar = i3 == 0 ? d1cVar.video : d1cVar.presentation;
            if (e1cVar != null) {
                if ((e1cVar.flags & 2) != 0 && (i = e1cVar.audio_source) != 0) {
                    if (z) {
                        sparseArray.put(i, d1cVar);
                    } else {
                        sparseArray.remove(i);
                    }
                }
                SparseArray sparseArray2 = i3 == 0 ? this.q : this.r;
                int size = e1cVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    f1c f1cVar = e1cVar.source_groups.get(i4);
                    int size2 = f1cVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = f1cVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray2.put(intValue, d1cVar);
                        } else {
                            sparseArray2.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = e1cVar.endpoint;
                    if (i3 == 0) {
                        d1cVar.videoEndpoint = str;
                    } else {
                        d1cVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    d1cVar.videoEndpoint = null;
                } else {
                    d1cVar.presentationEndpoint = null;
                }
            }
            i3++;
        }
    }

    public final void p(a1c a1cVar) {
        if (this.b.version < a1cVar.version) {
            this.s = null;
            l(true);
        }
        goe.a(this.b, a1cVar);
        this.b = a1cVar;
        this.w = this.b.record_start_date != 0;
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(mvc mvcVar, boolean z) {
        long j;
        e1c e1cVar;
        byte b = 2;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = mvcVar.participants.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (mvcVar.participants.get(i).versioned) {
                    int i2 = this.b.version;
                    int i3 = i2 + 1;
                    int i4 = mvcVar.version;
                    if (i3 < i4) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (y21.a) {
                            h50.q(mvcVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(mvcVar);
                        if (this.M == null) {
                            ie2 ie2Var = new ie2(this, b);
                            this.M = ie2Var;
                            nm.i3(ie2Var, 1500L);
                            return;
                        }
                        return;
                    }
                    if (i4 < i2) {
                        if (y21.a) {
                            tg4.b("ignore processParticipantsUpdate because of version");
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
        int i6 = !arrayList.isEmpty() ? ((d1c) h50.g(1, arrayList)).date : 0;
        yv7.f(this.C.a).k(yv7.C2, Long.valueOf(elapsedRealtime));
        int size2 = mvcVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            d1c d1cVar = mvcVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = xa7.G1(d1cVar.peer);
            if (y21.a) {
                StringBuilder o = vs8.o(G1, "process participant ", " left = ");
                o.append(d1cVar.left);
                o.append(" versioned ");
                o.append(d1cVar.versioned);
                o.append(" flags = ");
                o.append(d1cVar.flags);
                o.append(" self = ");
                o.append(i5);
                o.append(" volume = ");
                h50.q(d1cVar.volume, o);
            }
            d1c d1cVar2 = (d1c) this.d.f(G1);
            boolean z9 = d1cVar.left;
            int i8 = size2;
            long j5 = i5;
            xo6 xo6Var = this.P;
            if (z9) {
                if (d1cVar2 == null && mvcVar.version == this.b.version) {
                    if (y21.a) {
                        tg4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (d1cVar2 != null) {
                    this.d.l(G1);
                    o(d1cVar2, false);
                    arrayList.remove(d1cVar2);
                    this.g.remove(d1cVar2);
                    if (xo6Var.g(G1, null) != null) {
                        j5 j5Var = this.C;
                        if (G1 > j4) {
                            j = elapsedRealtime;
                            qzc b2 = gj7.w1(j5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = vs8.o(G1, "left remove from speaking ", " ");
                            o2.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = vs8.o(G1, "left remove from speaking ", " ");
                            o3.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o3.toString());
                        }
                        xo6Var.l(G1);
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
                        if (xa7.G1(((oe2) arrayList2.get(i9)).a.peer) == xa7.G1(d1cVar2.peer)) {
                            arrayList2.remove(i9);
                            i9--;
                        }
                        i9++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                a1c a1cVar = this.b;
                int i10 = a1cVar.participants_count - 1;
                a1cVar.participants_count = i10;
                if (i10 < 0) {
                    a1cVar.participants_count = 0;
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
                if (d1cVar2 != null) {
                    if (y21.a) {
                        tg4.b("new participant, update old");
                    }
                    d1cVar2.muted = d1cVar.muted;
                    if (d1cVar.muted && xo6Var.g(G1, null) != null) {
                        xo6Var.l(G1);
                        j5 j5Var2 = this.C;
                        if (G1 > j4) {
                            qzc b22 = gj7.w1(j5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = vs8.o(G1, "muted remove from speaking ", " ");
                            o4.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            tub O02 = gj7.w1(j5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = vs8.o(G1, "muted remove from speaking ", " ");
                            o5.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o5.toString());
                        }
                        z6 = z8;
                    }
                    if (d1cVar.min) {
                        int i11 = d1cVar.flags;
                        if ((i11 & 128) != 0 && (d1cVar2.flags & 128) == 0) {
                            d1cVar.flags = i11 & (-129);
                        }
                        if (d1cVar.volume_by_admin && d1cVar2.volume_by_admin) {
                            d1cVar2.volume = d1cVar.volume;
                        }
                    } else {
                        d1cVar2.volume = d1cVar.volume;
                        d1cVar2.muted_by_you = d1cVar.muted_by_you;
                    }
                    d1cVar2.flags = d1cVar.flags;
                    d1cVar2.can_self_unmute = d1cVar.can_self_unmute;
                    d1cVar2.video_joined = d1cVar.video_joined;
                    if (d1cVar2.raise_hand_rating == j4 && d1cVar.raise_hand_rating != j4) {
                        d1cVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    d1cVar2.raise_hand_rating = d1cVar.raise_hand_rating;
                    d1cVar2.date = d1cVar.date;
                    int max = Math.max(d1cVar2.active_date, d1cVar.active_date);
                    d1cVar2.lastTypingDate = max;
                    if (j != d1cVar2.lastVisibleDate) {
                        d1cVar2.active_date = max;
                    }
                    if (d1cVar2.source == d1cVar.source && j(d1cVar2.video, d1cVar.video) && j(d1cVar2.presentation, d1cVar.presentation)) {
                        e1c e1cVar2 = d1cVar2.video;
                        if (e1cVar2 != null && (e1cVar = d1cVar.video) != null) {
                            e1cVar2.paused = e1cVar.paused;
                        }
                    } else {
                        o(d1cVar2, false);
                        d1cVar2.video = d1cVar.video;
                        d1cVar2.presentation = d1cVar.presentation;
                        d1cVar2.source = d1cVar.source;
                        o(d1cVar2, z8);
                        d1cVar.presentationEndpoint = d1cVar2.presentationEndpoint;
                        d1cVar.videoEndpoint = d1cVar2.videoEndpoint;
                        d1cVar.videoIndex = d1cVar2.videoIndex;
                    }
                } else {
                    if (d1cVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        a1c a1cVar2 = this.b;
                        a1cVar2.participants_count++;
                        if (mvcVar.version == a1cVar2.version) {
                            if (y21.a) {
                                tg4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (y21.a) {
                            tg4.b("new participant, just joined");
                        }
                    }
                    if (d1cVar.raise_hand_rating != j4) {
                        d1cVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || d1cVar.date <= i6 || d1cVar.active_date != 0 || d1cVar.can_self_unmute || !d1cVar.muted || !d1cVar.min || this.t) {
                        arrayList.add(d1cVar);
                    }
                    this.d.k(G1, d1cVar);
                    o(d1cVar, true);
                }
                if (G1 == j5 && d1cVar.active_date == 0 && (d1cVar.can_self_unmute || !d1cVar.muted)) {
                    d1cVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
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
        int i12 = mvcVar.version;
        a1c a1cVar3 = this.b;
        if (i12 > a1cVar3.version) {
            a1cVar3.version = i12;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (y21.a) {
            h50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            e8e e8eVar = new e8e();
            e8eVar.call = h(this.a);
            e8eVar.offset = "";
            e8eVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(e8eVar, new je2(this, (byte) 0));
        }
        if (z4) {
            if (z5) {
                B();
            }
            yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            yv7.f(this.C.a).k(yv7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        yv7.f(this.C.a).k(yv7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            d1c d1cVar = (d1c) this.d.f(l.longValue());
            if (d1cVar == null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(l);
            } else if (i - d1cVar.lastTypingDate > 10) {
                if (d1cVar.lastVisibleDate != i) {
                    d1cVar.active_date = i;
                }
                d1cVar.lastTypingDate = i;
                z = true;
            }
        }
        if (arrayList2 != null) {
            m(arrayList2, true, null);
        }
        if (z) {
            B();
            yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        ua uaVar = new ua((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, uaVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                mvc mvcVar = (mvc) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = mvcVar.version;
                char c = (i2 == i3 || i == i3) ? (char) 0 : i < i3 ? (char) 1 : (char) 2;
                if (c == 0) {
                    q(mvcVar, true);
                    arrayList.remove(0);
                    z = true;
                } else {
                    if (c == 1) {
                        if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                            if (y21.a) {
                                tg4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                            }
                            if (z) {
                                this.I = System.currentTimeMillis();
                                return;
                            }
                            return;
                        }
                        if (y21.a) {
                            tg4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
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
            if (y21.a) {
                tg4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        y7e y7eVar = new y7e();
        y7eVar.call = h(this.a);
        y7eVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(y7eVar, new je2(this, (byte) 3));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(j5 j5Var, long j, ogd ogdVar) {
        this.c = j;
        this.C = j5Var;
        a1c a1cVar = this.b;
        a1c a1cVar2 = ogdVar.call;
        goe.a(a1cVar, a1cVar2);
        this.b = a1cVar2;
        int i = a1cVar2.record_start_date;
        this.w = i != 0;
        int size = ogdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            d1c d1cVar = ogdVar.participants.get(i2);
            this.d.k(xa7.G1(d1cVar.peer), d1cVar);
            this.e.add(d1cVar);
            o(d1cVar, true);
        }
        B();
        this.s = ogdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(j5 j5Var, a1c a1cVar) {
        this.c = 0L;
        this.C = j5Var;
        goe.a(this.b, a1cVar);
        this.b = a1cVar;
        this.w = a1cVar.record_start_date != 0;
        B();
        l(true);
        f();
        if (a1cVar.rtmp_stream) {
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

    public final void y(p5c p5cVar) {
        if (p5cVar == null) {
            this.J = null;
            return;
        }
        if (p5cVar instanceof y5c) {
            tic ticVar = new tic();
            this.J = ticVar;
            ticVar.user_id = b6f.h(this.C.a).e();
        } else if (p5cVar instanceof z5c) {
            tic ticVar2 = new tic();
            this.J = ticVar2;
            ticVar2.user_id = p5cVar.user_id;
        } else if (p5cVar instanceof v5c) {
            ric ricVar = new ric();
            this.J = ricVar;
            ricVar.chat_id = p5cVar.chat_id;
        } else {
            pic picVar = new pic();
            this.J = picVar;
            picVar.channel_id = p5cVar.channel_id;
        }
    }

    public final void z(String str) {
        w7e w7eVar = new w7e();
        w7eVar.call = h(this.a);
        w7eVar.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(w7eVar, new je2(this, (byte) 1));
    }
}
