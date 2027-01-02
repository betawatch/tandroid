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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jc2 {
    public static int R;
    public kc2 A;
    public boolean B;
    public l5 C;
    public boolean E;
    public int F;
    public long I;
    public ylc J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public lwb b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public kc2 z;
    public xj6 d = new xj6();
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
    public final ec2 D = new ec2(this, 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final xj6 P = new xj6();
    public final o1 Q = new o1(this, 21);

    public static boolean E(pwb pwbVar, boolean z, jc2 jc2Var) {
        VoIPService sharedInstance;
        kc2 kc2Var;
        if (pwbVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (pwbVar.self) {
            return sharedInstance.getVideoState(z) == 2;
        }
        kc2 kc2Var2 = jc2Var.A;
        if ((kc2Var2 != null && kc2Var2.a == pwbVar) || (((kc2Var = jc2Var.z) != null && kc2Var.a == pwbVar) || jc2Var.d.f(n57.G1(pwbVar.peer)) != null)) {
            if (z) {
                return pwbVar.presentation != null;
            }
            if (pwbVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(qwb qwbVar, qwb qwbVar2) {
        if (qwbVar == null) {
            return qwbVar2 == null;
        }
        if (qwbVar2 != null && TextUtils.equals(qwbVar.endpoint, qwbVar2.endpoint) && qwbVar.source_groups.size() == qwbVar2.source_groups.size()) {
            int size = qwbVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                rwb rwbVar = qwbVar.source_groups.get(i);
                rwb rwbVar2 = qwbVar2.source_groups.get(i);
                if (TextUtils.equals(rwbVar.semantics, rwbVar2.semantics) && rwbVar.sources.size() == rwbVar2.sources.size()) {
                    int size2 = rwbVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (rwbVar2.sources.contains(rwbVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        lwb lwbVar = this.b;
        return lwbVar.participants_count > 0 || lwbVar.rtmp_stream || k();
    }

    public final void B() {
        ArrayList<pwb> arrayList;
        ArrayList arrayList2;
        int i;
        int size;
        kc2 kc2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        jlb O0 = rd7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = lc2.w(14, O0);
        kc2 kc2Var2 = this.A;
        if (kc2Var2 != null) {
            arrayList3.add(kc2Var2);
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
            pwb pwbVar = arrayList.get(i5);
            boolean E = E(pwbVar, false, this);
            boolean E2 = E(pwbVar, true, this);
            if (!pwbVar.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(pth.n(pwbVar.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (E || E2) {
                if (!this.x) {
                    pwbVar.videoIndex = 0;
                } else if (pwbVar.videoIndex == 0) {
                    if (pwbVar.self) {
                        pwbVar.videoIndex = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    } else {
                        int i6 = R + 1;
                        R = i6;
                        pwbVar.videoIndex = i6;
                    }
                }
                z2 = true;
            } else if (pwbVar.self || !this.x || (pwbVar.video == null && pwbVar.presentation == null)) {
                pwbVar.videoIndex = 0;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() { // from class: hc2
                /* JADX WARN: Code restructure failed: missing block: B:35:0x005a, code lost:
                
                    if (r6 != 0) goto L36;
                 */
                @Override // java.util.Comparator
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final int compare(Object obj, Object obj2) {
                    pwb pwbVar2 = (pwb) obj;
                    pwb pwbVar3 = (pwb) obj2;
                    int i7 = pwbVar2.videoIndex;
                    boolean z3 = i7 > 0;
                    int i8 = pwbVar3.videoIndex;
                    boolean z4 = i8 > 0;
                    if (z3) {
                        if (z4) {
                            return i8 - i7;
                        }
                        return -1;
                    }
                    if (!z4) {
                        int i9 = pwbVar2.active_date;
                        int i10 = pwbVar3.active_date;
                        if (i9 != 0) {
                            if (i10 != 0) {
                                return Integer.compare(i10, i9);
                            }
                            return -1;
                        }
                        if (i10 == 0) {
                            long G1 = n57.G1(pwbVar2.peer);
                            long j = i3;
                            if (G1 == j) {
                                return -1;
                            }
                            if (n57.G1(pwbVar3.peer) != j) {
                                if (w) {
                                    long j2 = pwbVar2.raise_hand_rating;
                                    long j3 = pwbVar3.raise_hand_rating;
                                    if (j2 != 0) {
                                        if (j3 != 0) {
                                            return Long.compare(j3, j2);
                                        }
                                        return -1;
                                    }
                                }
                                return jc2.this.b.join_date_asc ? Integer.compare(pwbVar2.date, pwbVar3.date) : Integer.compare(pwbVar3.date, pwbVar2.date);
                            }
                        }
                    }
                    return 1;
                }
            });
        } catch (Exception unused) {
        }
        pwb pwbVar2 = arrayList.isEmpty() ? null : (pwb) b50.g(1, arrayList);
        char c2 = 2;
        if ((E(pwbVar2, false, this) || E(pwbVar2, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!lc2.w(14, O0) || pwbVar2.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                pwb pwbVar3 = arrayList.get(i7);
                char c3 = c2;
                if (pwbVar3.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(pwbVar3, false);
                    c = c3;
                    z = z2;
                    this.d.l(n57.G1(pwbVar3.peer));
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
        if (!this.x && z3 && (kc2Var = this.z) != null) {
            arrayList3.add(kc2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            pwb pwbVar4 = arrayList.get(i10);
            if (!this.x || pwbVar4.videoIndex == 0) {
                arrayList4.add(pwbVar4);
            } else {
                boolean z4 = pwbVar4.self;
                HashMap hashMap = this.i;
                if (!z4 && E(pwbVar4, true, this) && E(pwbVar4, false, this)) {
                    kc2 kc2Var3 = (kc2) hashMap.get(pwbVar4.videoEndpoint);
                    if (kc2Var3 == null) {
                        kc2Var3 = new kc2(pwbVar4, false);
                        hashMap.put(pwbVar4.videoEndpoint, kc2Var3);
                    } else {
                        kc2Var3.a = pwbVar4;
                        kc2Var3.b = false;
                    }
                    kc2 kc2Var4 = (kc2) hashMap.get(pwbVar4.presentationEndpoint);
                    if (kc2Var4 == null) {
                        kc2Var4 = new kc2(pwbVar4, true);
                    } else {
                        kc2Var4.a = pwbVar4;
                        kc2Var4.b = true;
                    }
                    arrayList3.add(kc2Var3);
                    if (kc2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(kc2Var4);
                    if (kc2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (pwbVar4.self) {
                    if (E(pwbVar4, true, this)) {
                        arrayList3.add(new kc2(pwbVar4, true));
                    }
                    if (E(pwbVar4, false, this)) {
                        arrayList3.add(new kc2(pwbVar4, false));
                    }
                } else {
                    boolean E3 = E(pwbVar4, true, this);
                    kc2 kc2Var5 = (kc2) hashMap.get(E3 ? pwbVar4.presentationEndpoint : pwbVar4.videoEndpoint);
                    if (kc2Var5 == null) {
                        kc2Var5 = new kc2(pwbVar4, E3);
                        hashMap.put(E3 ? pwbVar4.presentationEndpoint : pwbVar4.videoEndpoint, kc2Var5);
                    } else {
                        kc2Var5.a = pwbVar4;
                        kc2Var5.b = E3;
                    }
                    arrayList3.add(kc2Var5);
                    if (kc2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            pwb pwbVar5 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(pth.n(pwbVar5.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                pwb pwbVar6 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(pth.n(pwbVar6.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                pwb pwbVar7 = arrayList.get(i4);
                i4++;
                long n = pth.n(pwbVar7.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (vb5.t5 || arrayList3.size() % 2 != 1) {
            return;
        }
        arrayList3.add((kc2) arrayList3.remove(i9));
    }

    public final void C(int i, String str) {
        byte b = 1;
        this.w = !this.w;
        dle dleVar = new dle();
        dleVar.call = h(this.a);
        dleVar.start = this.w;
        if (str != null) {
            dleVar.title = str;
        }
        if (i == 1 || i == 2) {
            dleVar.flags |= 4;
            dleVar.video = true;
            dleVar.video_portrait = i == 1;
        }
        ConnectionsManager.getInstance(this.C.a).sendRequest(dleVar, new fc2(this, b));
        jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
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
            jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void b(boolean z) {
        long i = i();
        if (this.d.h(i) < 0) {
            swb swbVar = new swb();
            swbVar.peer = this.J;
            swbVar.muted = true;
            swbVar.self = true;
            swbVar.video_joined = this.b.can_start_video;
            jlb O0 = rd7.w1(this.C.a).O0(Long.valueOf(this.c));
            swbVar.can_self_unmute = !this.b.join_muted || lc2.w(14, O0);
            swbVar.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (lc2.w(14, O0) || !lc2.T(O0) || O0.megagroup || swbVar.can_self_unmute) {
                swbVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            l5 l5Var = this.C;
            if (i > 0) {
                x8d c2 = rd7.w1(l5Var.a).c2(i);
                if (c2 != null) {
                    swbVar.about = c2.about;
                }
            } else {
                nlb P0 = rd7.w1(l5Var.a).P0(-i);
                if (P0 != null) {
                    swbVar.about = P0.about;
                }
            }
            this.d.k(i, swbVar);
            this.e.add(swbVar);
            B();
            if (z) {
                jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final boolean c() {
        VoIPService sharedInstance;
        return this.x && (((sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) || this.y < this.b.unmuted_video_limit);
    }

    public final void d() {
        boolean z = this.E;
        ec2 ec2Var = this.D;
        if (z) {
            pm.r(ec2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            pwb pwbVar = (pwb) arrayList.get(i2);
            int i3 = currentTime - pwbVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(pwbVar.date, pwbVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            pm.i3(ec2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (i21.a) {
                xc4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (this.H.isEmpty()) {
            return;
        }
        ec2 ec2Var = new ec2(this, (byte) 3);
        this.M = ec2Var;
        pm.i3(ec2Var, 1000L);
    }

    public final void f() {
        if (this.z != null) {
            return;
        }
        swb swbVar = new swb();
        qmc qmcVar = new qmc();
        swbVar.peer = qmcVar;
        qmcVar.channel_id = this.c;
        swbVar.muted = true;
        qwb qwbVar = new qwb();
        swbVar.video = qwbVar;
        qwbVar.paused = true;
        qwbVar.endpoint = "";
        this.z = new kc2(swbVar, false);
    }

    public final void g(List list) {
        if (!this.B || this.A == null) {
            kc2 kc2Var = this.A;
            pwb swbVar = kc2Var != null ? kc2Var.a : new swb();
            smc smcVar = new smc();
            swbVar.peer = smcVar;
            smcVar.channel_id = this.c;
            swbVar.video = new qwb();
            rwb rwbVar = new rwb();
            rwbVar.semantics = "SIM";
            Iterator it = list.iterator();
            while (it.hasNext()) {
                rwbVar.sources.add(Integer.valueOf(((uwb) it.next()).channel));
            }
            swbVar.video.source_groups.add(rwbVar);
            swbVar.video.endpoint = "unified";
            swbVar.videoEndpoint = "unified";
            this.A = new kc2(swbVar, false);
            B();
            pm.h3(new ec2(this, (byte) 0));
        }
    }

    public final j0c h(boolean z) {
        lwb lwbVar = this.b;
        if (lwbVar == null) {
            return null;
        }
        if (z) {
            if (lwbVar.invite_link == null) {
                return null;
            }
            m0c m0cVar = new m0c();
            m0cVar.slug = (String) op1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return m0cVar;
        }
        k0c k0cVar = new k0c();
        lwb lwbVar2 = this.b;
        k0cVar.id = lwbVar2.id;
        k0cVar.access_hash = lwbVar2.access_hash;
        return k0cVar;
    }

    public final long i() {
        ylc ylcVar = this.J;
        return ylcVar != null ? n57.G1(ylcVar) : yhf.h(this.C.a).e();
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
        kke kkeVar = new kke();
        kkeVar.call = h(this.a);
        String str = this.s;
        if (str == null) {
            str = "";
        }
        kkeVar.offset = str;
        kkeVar.limit = this.a ? rd7.w1(this.C.a).r4.O3.f() : 20;
        ConnectionsManager.getInstance(this.C.a).sendRequest(kkeVar, new oj1(this, z, kkeVar, b));
    }

    public final void m(ArrayList arrayList, boolean z, tt0 tt0Var) {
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
        kke kkeVar = new kke();
        kkeVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                kkeVar.ids.add(rd7.w1(this.C.a).n1(longValue));
            } else {
                kkeVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        kkeVar.offset = "";
        kkeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(kkeVar, new gv0((Object) this, i2, (Object) tt0Var, (Object) arrayList, (Object) hashSet, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        pwb pwbVar;
        boolean z2;
        pwb pwbVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        pwb pwbVar3 = (pwb) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        xj6 xj6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            xj6 xj6Var2 = this.d;
            if (m != 0) {
                this.d = new xj6();
                xj6Var = xj6Var2;
            } else {
                xj6Var2.b();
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
            lwb lwbVar = this.b;
            lwbVar.version = i;
            lwbVar.participants_count = i2;
            if (i21.a) {
                b50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        jq7.f(this.C.a).k(jq7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 != size) {
                pwbVar = (pwb) arrayList.get(i3);
                z4 = z4;
                if (pwbVar.self) {
                    z4 = true;
                }
            } else if (!z || pwbVar3 == null || z4) {
                z2 = z3;
                i3++;
                z3 = z2;
                z4 = z4;
            } else {
                pwbVar = pwbVar3;
                z4 = z4;
            }
            pwb pwbVar4 = (pwb) this.d.f(n57.G1(pwbVar.peer));
            if (pwbVar4 != null) {
                arrayList2.remove(pwbVar4);
                o(pwbVar4, z3);
                if (pwbVar4.self) {
                    max2 = pwbVar4.active_date;
                    pwbVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(pwbVar.active_date, pwbVar4.active_date);
                    pwbVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != pwbVar.lastVisibleDate) {
                    pwbVar.active_date = max2;
                }
            } else if (xj6Var != null && (pwbVar2 = (pwb) xj6Var.f(n57.G1(pwbVar.peer))) != null) {
                if (pwbVar2.self) {
                    max = pwbVar2.active_date;
                    pwbVar.lastTypingDate = max;
                } else {
                    max = Math.max(pwbVar.active_date, pwbVar2.active_date);
                    pwbVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != pwbVar.lastVisibleDate) {
                    pwbVar.active_date = max;
                } else {
                    pwbVar.active_date = pwbVar2.active_date;
                }
                this.d.k(n57.G1(pwbVar.peer), pwbVar);
                arrayList2.add(pwbVar);
                o(pwbVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(n57.G1(pwbVar.peer), pwbVar);
            arrayList2.add(pwbVar);
            o(pwbVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        jq7 f = jq7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(jq7.x2, objArr);
        x();
    }

    public final void o(pwb pwbVar, boolean z) {
        int i;
        int i2 = pwbVar.source;
        SparseArray sparseArray = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray.put(i2, pwbVar);
            } else {
                sparseArray.remove(i2);
            }
        }
        int i3 = 0;
        while (i3 < 2) {
            qwb qwbVar = i3 == 0 ? pwbVar.video : pwbVar.presentation;
            if (qwbVar != null) {
                if ((qwbVar.flags & 2) != 0 && (i = qwbVar.audio_source) != 0) {
                    if (z) {
                        sparseArray.put(i, pwbVar);
                    } else {
                        sparseArray.remove(i);
                    }
                }
                SparseArray sparseArray2 = i3 == 0 ? this.q : this.r;
                int size = qwbVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    rwb rwbVar = qwbVar.source_groups.get(i4);
                    int size2 = rwbVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = rwbVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray2.put(intValue, pwbVar);
                        } else {
                            sparseArray2.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = qwbVar.endpoint;
                    if (i3 == 0) {
                        pwbVar.videoEndpoint = str;
                    } else {
                        pwbVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    pwbVar.videoEndpoint = null;
                } else {
                    pwbVar.presentationEndpoint = null;
                }
            }
            i3++;
        }
    }

    public final void p(lwb lwbVar) {
        if (this.b.version < lwbVar.version) {
            this.s = null;
            l(true);
        }
        dj0.a(this.b, lwbVar);
        this.b = lwbVar;
        this.w = this.b.record_start_date != 0;
        jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(r4d r4dVar, boolean z) {
        long j;
        qwb qwbVar;
        byte b = 2;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = r4dVar.participants.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (r4dVar.participants.get(i).versioned) {
                    int i2 = this.b.version;
                    int i3 = i2 + 1;
                    int i4 = r4dVar.version;
                    if (i3 < i4) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (i21.a) {
                            b50.q(r4dVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(r4dVar);
                        if (this.M == null) {
                            ec2 ec2Var = new ec2(this, b);
                            this.M = ec2Var;
                            pm.i3(ec2Var, 1500L);
                            return;
                        }
                        return;
                    }
                    if (i4 < i2) {
                        if (i21.a) {
                            xc4.b("ignore processParticipantsUpdate because of version");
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
        int i6 = !arrayList.isEmpty() ? ((pwb) b50.g(1, arrayList)).date : 0;
        jq7.f(this.C.a).k(jq7.C2, Long.valueOf(elapsedRealtime));
        int size2 = r4dVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            pwb pwbVar = r4dVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = n57.G1(pwbVar.peer);
            if (i21.a) {
                StringBuilder o = qm8.o(G1, "process participant ", " left = ");
                o.append(pwbVar.left);
                o.append(" versioned ");
                o.append(pwbVar.versioned);
                o.append(" flags = ");
                o.append(pwbVar.flags);
                o.append(" self = ");
                o.append(i5);
                o.append(" volume = ");
                b50.q(pwbVar.volume, o);
            }
            pwb pwbVar2 = (pwb) this.d.f(G1);
            boolean z9 = pwbVar.left;
            int i8 = size2;
            long j5 = i5;
            xj6 xj6Var = this.P;
            if (z9) {
                if (pwbVar2 == null && r4dVar.version == this.b.version) {
                    if (i21.a) {
                        xc4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (pwbVar2 != null) {
                    this.d.l(G1);
                    o(pwbVar2, false);
                    arrayList.remove(pwbVar2);
                    this.g.remove(pwbVar2);
                    if (xj6Var.g(G1, null) != null) {
                        l5 l5Var = this.C;
                        if (G1 > j4) {
                            j = elapsedRealtime;
                            w8d b2 = rd7.w1(l5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = qm8.o(G1, "left remove from speaking ", " ");
                            o2.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            jlb O0 = rd7.w1(l5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = qm8.o(G1, "left remove from speaking ", " ");
                            o3.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o3.toString());
                        }
                        xj6Var.l(G1);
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
                        if (n57.G1(((kc2) arrayList2.get(i9)).a.peer) == n57.G1(pwbVar2.peer)) {
                            arrayList2.remove(i9);
                            i9--;
                        }
                        i9++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                lwb lwbVar = this.b;
                int i10 = lwbVar.participants_count - 1;
                lwbVar.participants_count = i10;
                if (i10 < 0) {
                    lwbVar.participants_count = 0;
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
                if (pwbVar2 != null) {
                    if (i21.a) {
                        xc4.b("new participant, update old");
                    }
                    pwbVar2.muted = pwbVar.muted;
                    if (pwbVar.muted && xj6Var.g(G1, null) != null) {
                        xj6Var.l(G1);
                        l5 l5Var2 = this.C;
                        if (G1 > j4) {
                            w8d b22 = rd7.w1(l5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = qm8.o(G1, "muted remove from speaking ", " ");
                            o4.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            jlb O02 = rd7.w1(l5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = qm8.o(G1, "muted remove from speaking ", " ");
                            o5.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o5.toString());
                        }
                        z6 = z8;
                    }
                    if (pwbVar.min) {
                        int i11 = pwbVar.flags;
                        if ((i11 & 128) != 0 && (pwbVar2.flags & 128) == 0) {
                            pwbVar.flags = i11 & (-129);
                        }
                        if (pwbVar.volume_by_admin && pwbVar2.volume_by_admin) {
                            pwbVar2.volume = pwbVar.volume;
                        }
                    } else {
                        pwbVar2.volume = pwbVar.volume;
                        pwbVar2.muted_by_you = pwbVar.muted_by_you;
                    }
                    pwbVar2.flags = pwbVar.flags;
                    pwbVar2.can_self_unmute = pwbVar.can_self_unmute;
                    pwbVar2.video_joined = pwbVar.video_joined;
                    if (pwbVar2.raise_hand_rating == j4 && pwbVar.raise_hand_rating != j4) {
                        pwbVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    pwbVar2.raise_hand_rating = pwbVar.raise_hand_rating;
                    pwbVar2.date = pwbVar.date;
                    int max = Math.max(pwbVar2.active_date, pwbVar.active_date);
                    pwbVar2.lastTypingDate = max;
                    if (j != pwbVar2.lastVisibleDate) {
                        pwbVar2.active_date = max;
                    }
                    if (pwbVar2.source == pwbVar.source && j(pwbVar2.video, pwbVar.video) && j(pwbVar2.presentation, pwbVar.presentation)) {
                        qwb qwbVar2 = pwbVar2.video;
                        if (qwbVar2 != null && (qwbVar = pwbVar.video) != null) {
                            qwbVar2.paused = qwbVar.paused;
                        }
                    } else {
                        o(pwbVar2, false);
                        pwbVar2.video = pwbVar.video;
                        pwbVar2.presentation = pwbVar.presentation;
                        pwbVar2.source = pwbVar.source;
                        o(pwbVar2, z8);
                        pwbVar.presentationEndpoint = pwbVar2.presentationEndpoint;
                        pwbVar.videoEndpoint = pwbVar2.videoEndpoint;
                        pwbVar.videoIndex = pwbVar2.videoIndex;
                    }
                } else {
                    if (pwbVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        lwb lwbVar2 = this.b;
                        lwbVar2.participants_count++;
                        if (r4dVar.version == lwbVar2.version) {
                            if (i21.a) {
                                xc4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (i21.a) {
                            xc4.b("new participant, just joined");
                        }
                    }
                    if (pwbVar.raise_hand_rating != j4) {
                        pwbVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || pwbVar.date <= i6 || pwbVar.active_date != 0 || pwbVar.can_self_unmute || !pwbVar.muted || !pwbVar.min || this.t) {
                        arrayList.add(pwbVar);
                    }
                    this.d.k(G1, pwbVar);
                    o(pwbVar, true);
                }
                if (G1 == j5 && pwbVar.active_date == 0 && (pwbVar.can_self_unmute || !pwbVar.muted)) {
                    pwbVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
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
        int i12 = r4dVar.version;
        lwb lwbVar3 = this.b;
        if (i12 > lwbVar3.version) {
            lwbVar3.version = i12;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (i21.a) {
            b50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        byte b3 = 3;
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            kke kkeVar = new kke();
            kkeVar.call = h(this.a);
            kkeVar.offset = "";
            kkeVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(kkeVar, new fc2(this, b3));
        }
        if (z4) {
            if (z5) {
                B();
            }
            jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            jq7.f(this.C.a).k(jq7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        jq7.f(this.C.a).k(jq7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            pwb pwbVar = (pwb) this.d.f(l.longValue());
            if (pwbVar == null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(l);
            } else if (i - pwbVar.lastTypingDate > 10) {
                if (pwbVar.lastVisibleDate != i) {
                    pwbVar.active_date = i;
                }
                pwbVar.lastTypingDate = i;
                z = true;
            }
        }
        if (arrayList2 != null) {
            m(arrayList2, true, null);
        }
        if (z) {
            B();
            jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        wa waVar = new wa((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, waVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                r4d r4dVar = (r4d) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = r4dVar.version;
                char c = (i2 == i3 || i == i3) ? (char) 0 : i < i3 ? (char) 1 : (char) 2;
                if (c == 0) {
                    q(r4dVar, true);
                    arrayList.remove(0);
                    z = true;
                } else {
                    if (c == 1) {
                        if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                            if (i21.a) {
                                xc4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                            }
                            if (z) {
                                this.I = System.currentTimeMillis();
                                return;
                            }
                            return;
                        }
                        if (i21.a) {
                            xc4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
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
            if (i21.a) {
                xc4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        eke ekeVar = new eke();
        ekeVar.call = h(this.a);
        ekeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(ekeVar, new fc2(this, (byte) 2));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        jq7.f(this.C.a).k(jq7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(l5 l5Var, long j, hsd hsdVar) {
        this.c = j;
        this.C = l5Var;
        lwb lwbVar = this.b;
        lwb lwbVar2 = hsdVar.call;
        dj0.a(lwbVar, lwbVar2);
        this.b = lwbVar2;
        int i = lwbVar2.record_start_date;
        this.w = i != 0;
        int size = hsdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            pwb pwbVar = hsdVar.participants.get(i2);
            this.d.k(n57.G1(pwbVar.peer), pwbVar);
            this.e.add(pwbVar);
            o(pwbVar, true);
        }
        B();
        this.s = hsdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(l5 l5Var, lwb lwbVar) {
        this.c = 0L;
        this.C = l5Var;
        dj0.a(this.b, lwbVar);
        this.b = lwbVar;
        this.w = lwbVar.record_start_date != 0;
        B();
        l(true);
        f();
        if (lwbVar.rtmp_stream) {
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

    public final void y(r2c r2cVar) {
        if (r2cVar == null) {
            this.J = null;
            return;
        }
        if (r2cVar instanceof a3c) {
            umc umcVar = new umc();
            this.J = umcVar;
            umcVar.user_id = yhf.h(this.C.a).e();
        } else if (r2cVar instanceof b3c) {
            umc umcVar2 = new umc();
            this.J = umcVar2;
            umcVar2.user_id = r2cVar.user_id;
        } else if (r2cVar instanceof x2c) {
            smc smcVar = new smc();
            this.J = smcVar;
            smcVar.chat_id = r2cVar.chat_id;
        } else {
            qmc qmcVar = new qmc();
            this.J = qmcVar;
            qmcVar.channel_id = r2cVar.channel_id;
        }
    }

    public final void z(String str) {
        cke ckeVar = new cke();
        ckeVar.call = h(this.a);
        ckeVar.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new fc2(this, (byte) 0));
    }
}
