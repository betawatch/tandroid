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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ed2 {
    public static int R;
    public fd2 A;
    public boolean B;
    public l5 C;
    public boolean E;
    public int F;
    public long I;
    public bnc J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public tyb b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public fd2 z;
    public bm6 d = new bm6();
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
    public final zc2 D = new zc2(this, 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final bm6 P = new bm6();
    public final o1 Q = new o1(this, 21);

    public static boolean E(xyb xybVar, boolean z, ed2 ed2Var) {
        VoIPService sharedInstance;
        fd2 fd2Var;
        if (xybVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (xybVar.self) {
            return sharedInstance.getVideoState(z) == 2;
        }
        fd2 fd2Var2 = ed2Var.A;
        if ((fd2Var2 != null && fd2Var2.a == xybVar) || (((fd2Var = ed2Var.z) != null && fd2Var.a == xybVar) || ed2Var.d.f(z77.G1(xybVar.peer)) != null)) {
            if (z) {
                return xybVar.presentation != null;
            }
            if (xybVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(yyb yybVar, yyb yybVar2) {
        if (yybVar == null) {
            return yybVar2 == null;
        }
        if (yybVar2 != null && TextUtils.equals(yybVar.endpoint, yybVar2.endpoint) && yybVar.source_groups.size() == yybVar2.source_groups.size()) {
            int size = yybVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                zyb zybVar = yybVar.source_groups.get(i);
                zyb zybVar2 = yybVar2.source_groups.get(i);
                if (TextUtils.equals(zybVar.semantics, zybVar2.semantics) && zybVar.sources.size() == zybVar2.sources.size()) {
                    int size2 = zybVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (zybVar2.sources.contains(zybVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        tyb tybVar = this.b;
        return tybVar.participants_count > 0 || tybVar.rtmp_stream || k();
    }

    public final void B() {
        ArrayList<xyb> arrayList;
        ArrayList arrayList2;
        int i;
        int size;
        fd2 fd2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        iqb O0 = gg7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = gd2.w(14, O0);
        fd2 fd2Var2 = this.A;
        if (fd2Var2 != null) {
            arrayList3.add(fd2Var2);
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
            xyb xybVar = arrayList.get(i5);
            boolean E = E(xybVar, false, this);
            boolean E2 = E(xybVar, true, this);
            if (!xybVar.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(nth.n(xybVar.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (E || E2) {
                if (!this.x) {
                    xybVar.videoIndex = 0;
                } else if (xybVar.videoIndex == 0) {
                    if (xybVar.self) {
                        xybVar.videoIndex = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    } else {
                        int i6 = R + 1;
                        R = i6;
                        xybVar.videoIndex = i6;
                    }
                }
                z2 = true;
            } else if (xybVar.self || !this.x || (xybVar.video == null && xybVar.presentation == null)) {
                xybVar.videoIndex = 0;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() { // from class: cd2
                /* JADX WARN: Code restructure failed: missing block: B:35:0x005a, code lost:
                
                    if (r6 != 0) goto L36;
                 */
                @Override // java.util.Comparator
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final int compare(Object obj, Object obj2) {
                    xyb xybVar2 = (xyb) obj;
                    xyb xybVar3 = (xyb) obj2;
                    int i7 = xybVar2.videoIndex;
                    boolean z3 = i7 > 0;
                    int i8 = xybVar3.videoIndex;
                    boolean z4 = i8 > 0;
                    if (z3) {
                        if (z4) {
                            return i8 - i7;
                        }
                        return -1;
                    }
                    if (!z4) {
                        int i9 = xybVar2.active_date;
                        int i10 = xybVar3.active_date;
                        if (i9 != 0) {
                            if (i10 != 0) {
                                return Integer.compare(i10, i9);
                            }
                            return -1;
                        }
                        if (i10 == 0) {
                            long G1 = z77.G1(xybVar2.peer);
                            long j = i3;
                            if (G1 == j) {
                                return -1;
                            }
                            if (z77.G1(xybVar3.peer) != j) {
                                if (w) {
                                    long j2 = xybVar2.raise_hand_rating;
                                    long j3 = xybVar3.raise_hand_rating;
                                    if (j2 != 0) {
                                        if (j3 != 0) {
                                            return Long.compare(j3, j2);
                                        }
                                        return -1;
                                    }
                                }
                                return ed2.this.b.join_date_asc ? Integer.compare(xybVar2.date, xybVar3.date) : Integer.compare(xybVar3.date, xybVar2.date);
                            }
                        }
                    }
                    return 1;
                }
            });
        } catch (Exception unused) {
        }
        xyb xybVar2 = arrayList.isEmpty() ? null : (xyb) c50.g(1, arrayList);
        char c2 = 2;
        if ((E(xybVar2, false, this) || E(xybVar2, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!gd2.w(14, O0) || xybVar2.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                xyb xybVar3 = arrayList.get(i7);
                char c3 = c2;
                if (xybVar3.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(xybVar3, false);
                    c = c3;
                    z = z2;
                    this.d.l(z77.G1(xybVar3.peer));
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
        if (!this.x && z3 && (fd2Var = this.z) != null) {
            arrayList3.add(fd2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            xyb xybVar4 = arrayList.get(i10);
            if (!this.x || xybVar4.videoIndex == 0) {
                arrayList4.add(xybVar4);
            } else {
                boolean z4 = xybVar4.self;
                HashMap hashMap = this.i;
                if (!z4 && E(xybVar4, true, this) && E(xybVar4, false, this)) {
                    fd2 fd2Var3 = (fd2) hashMap.get(xybVar4.videoEndpoint);
                    if (fd2Var3 == null) {
                        fd2Var3 = new fd2(xybVar4, false);
                        hashMap.put(xybVar4.videoEndpoint, fd2Var3);
                    } else {
                        fd2Var3.a = xybVar4;
                        fd2Var3.b = false;
                    }
                    fd2 fd2Var4 = (fd2) hashMap.get(xybVar4.presentationEndpoint);
                    if (fd2Var4 == null) {
                        fd2Var4 = new fd2(xybVar4, true);
                    } else {
                        fd2Var4.a = xybVar4;
                        fd2Var4.b = true;
                    }
                    arrayList3.add(fd2Var3);
                    if (fd2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(fd2Var4);
                    if (fd2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (xybVar4.self) {
                    if (E(xybVar4, true, this)) {
                        arrayList3.add(new fd2(xybVar4, true));
                    }
                    if (E(xybVar4, false, this)) {
                        arrayList3.add(new fd2(xybVar4, false));
                    }
                } else {
                    boolean E3 = E(xybVar4, true, this);
                    fd2 fd2Var5 = (fd2) hashMap.get(E3 ? xybVar4.presentationEndpoint : xybVar4.videoEndpoint);
                    if (fd2Var5 == null) {
                        fd2Var5 = new fd2(xybVar4, E3);
                        hashMap.put(E3 ? xybVar4.presentationEndpoint : xybVar4.videoEndpoint, fd2Var5);
                    } else {
                        fd2Var5.a = xybVar4;
                        fd2Var5.b = E3;
                    }
                    arrayList3.add(fd2Var5);
                    if (fd2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            xyb xybVar5 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(nth.n(xybVar5.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                xyb xybVar6 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(nth.n(xybVar6.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                xyb xybVar7 = arrayList.get(i4);
                i4++;
                long n = nth.n(xybVar7.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (rd5.t5 || arrayList3.size() % 2 != 1) {
            return;
        }
        arrayList3.add((fd2) arrayList3.remove(i9));
    }

    public final void C(int i, String str) {
        byte b = 1;
        this.w = !this.w;
        vke vkeVar = new vke();
        vkeVar.call = h(this.a);
        vkeVar.start = this.w;
        if (str != null) {
            vkeVar.title = str;
            vkeVar.flags |= 2;
        }
        if (i == 1 || i == 2) {
            vkeVar.flags |= 4;
            vkeVar.video = true;
            vkeVar.video_portrait = i == 1;
        }
        ConnectionsManager.getInstance(this.C.a).sendRequest(vkeVar, new ad2(this, b));
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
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
            ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void b(boolean z) {
        long i = i();
        if (this.d.h(i) < 0) {
            azb azbVar = new azb();
            azbVar.peer = this.J;
            azbVar.muted = true;
            azbVar.self = true;
            azbVar.video_joined = this.b.can_start_video;
            iqb O0 = gg7.w1(this.C.a).O0(Long.valueOf(this.c));
            azbVar.can_self_unmute = !this.b.join_muted || gd2.w(14, O0);
            azbVar.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (gd2.w(14, O0) || !gd2.T(O0) || O0.megagroup || azbVar.can_self_unmute) {
                azbVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            l5 l5Var = this.C;
            if (i > 0) {
                t8d c2 = gg7.w1(l5Var.a).c2(i);
                if (c2 != null) {
                    azbVar.about = c2.about;
                }
            } else {
                lqb P0 = gg7.w1(l5Var.a).P0(-i);
                if (P0 != null) {
                    azbVar.about = P0.about;
                }
            }
            this.d.k(i, azbVar);
            this.e.add(azbVar);
            B();
            if (z) {
                ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final boolean c() {
        VoIPService sharedInstance;
        return this.x && (((sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) || this.y < this.b.unmuted_video_limit);
    }

    public final void d() {
        boolean z = this.E;
        zc2 zc2Var = this.D;
        if (z) {
            pm.r(zc2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            xyb xybVar = (xyb) arrayList.get(i2);
            int i3 = currentTime - xybVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(xybVar.date, xybVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            pm.i3(zc2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (n21.a) {
                qe4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (this.H.isEmpty()) {
            return;
        }
        zc2 zc2Var = new zc2(this, (byte) 3);
        this.M = zc2Var;
        pm.i3(zc2Var, 1000L);
    }

    public final void f() {
        if (this.z != null) {
            return;
        }
        azb azbVar = new azb();
        snc sncVar = new snc();
        azbVar.peer = sncVar;
        sncVar.channel_id = this.c;
        azbVar.muted = true;
        yyb yybVar = new yyb();
        azbVar.video = yybVar;
        yybVar.paused = true;
        yybVar.endpoint = "";
        this.z = new fd2(azbVar, false);
    }

    public final void g(List list) {
        if (!this.B || this.A == null) {
            fd2 fd2Var = this.A;
            xyb azbVar = fd2Var != null ? fd2Var.a : new azb();
            unc uncVar = new unc();
            azbVar.peer = uncVar;
            uncVar.channel_id = this.c;
            azbVar.video = new yyb();
            zyb zybVar = new zyb();
            zybVar.semantics = "SIM";
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zybVar.sources.add(Integer.valueOf(((czb) it.next()).channel));
            }
            azbVar.video.source_groups.add(zybVar);
            azbVar.video.endpoint = "unified";
            azbVar.videoEndpoint = "unified";
            this.A = new fd2(azbVar, false);
            B();
            pm.h3(new zc2(this, (byte) 0));
        }
    }

    public final c2c h(boolean z) {
        tyb tybVar = this.b;
        if (tybVar == null) {
            return null;
        }
        if (z) {
            if (tybVar.invite_link == null) {
                return null;
            }
            f2c f2cVar = new f2c();
            f2cVar.slug = (String) vp1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return f2cVar;
        }
        d2c d2cVar = new d2c();
        tyb tybVar2 = this.b;
        d2cVar.id = tybVar2.id;
        d2cVar.access_hash = tybVar2.access_hash;
        return d2cVar;
    }

    public final long i() {
        bnc bncVar = this.J;
        return bncVar != null ? z77.G1(bncVar) : zhf.h(this.C.a).e();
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
        cke ckeVar = new cke();
        ckeVar.call = h(this.a);
        String str = this.s;
        if (str == null) {
            str = "";
        }
        ckeVar.offset = str;
        ckeVar.limit = this.a ? gg7.w1(this.C.a).r4.O3.f() : 20;
        ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new vj1(this, z, ckeVar, b));
    }

    public final void m(ArrayList arrayList, boolean z, wt0 wt0Var) {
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
        cke ckeVar = new cke();
        ckeVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                ckeVar.ids.add(gg7.w1(this.C.a).n1(longValue));
            } else {
                ckeVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        ckeVar.offset = "";
        ckeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new kv0((Object) this, i2, (Object) wt0Var, (Object) arrayList, (Object) hashSet, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        xyb xybVar;
        boolean z2;
        xyb xybVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        xyb xybVar3 = (xyb) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        bm6 bm6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            bm6 bm6Var2 = this.d;
            if (m != 0) {
                this.d = new bm6();
                bm6Var = bm6Var2;
            } else {
                bm6Var2.b();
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
            tyb tybVar = this.b;
            tybVar.version = i;
            tybVar.participants_count = i2;
            if (n21.a) {
                c50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        ws7.f(this.C.a).k(ws7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 != size) {
                xybVar = (xyb) arrayList.get(i3);
                z4 = z4;
                if (xybVar.self) {
                    z4 = true;
                }
            } else if (!z || xybVar3 == null || z4) {
                z2 = z3;
                i3++;
                z3 = z2;
                z4 = z4;
            } else {
                xybVar = xybVar3;
                z4 = z4;
            }
            xyb xybVar4 = (xyb) this.d.f(z77.G1(xybVar.peer));
            if (xybVar4 != null) {
                arrayList2.remove(xybVar4);
                o(xybVar4, z3);
                if (xybVar4.self) {
                    max2 = xybVar4.active_date;
                    xybVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(xybVar.active_date, xybVar4.active_date);
                    xybVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != xybVar.lastVisibleDate) {
                    xybVar.active_date = max2;
                }
            } else if (bm6Var != null && (xybVar2 = (xyb) bm6Var.f(z77.G1(xybVar.peer))) != null) {
                if (xybVar2.self) {
                    max = xybVar2.active_date;
                    xybVar.lastTypingDate = max;
                } else {
                    max = Math.max(xybVar.active_date, xybVar2.active_date);
                    xybVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != xybVar.lastVisibleDate) {
                    xybVar.active_date = max;
                } else {
                    xybVar.active_date = xybVar2.active_date;
                }
                this.d.k(z77.G1(xybVar.peer), xybVar);
                arrayList2.add(xybVar);
                o(xybVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(z77.G1(xybVar.peer), xybVar);
            arrayList2.add(xybVar);
            o(xybVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        ws7 f = ws7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(ws7.x2, objArr);
        x();
    }

    public final void o(xyb xybVar, boolean z) {
        int i;
        int i2 = xybVar.source;
        SparseArray sparseArray = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray.put(i2, xybVar);
            } else {
                sparseArray.remove(i2);
            }
        }
        int i3 = 0;
        while (i3 < 2) {
            yyb yybVar = i3 == 0 ? xybVar.video : xybVar.presentation;
            if (yybVar != null) {
                if ((yybVar.flags & 2) != 0 && (i = yybVar.audio_source) != 0) {
                    if (z) {
                        sparseArray.put(i, xybVar);
                    } else {
                        sparseArray.remove(i);
                    }
                }
                SparseArray sparseArray2 = i3 == 0 ? this.q : this.r;
                int size = yybVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    zyb zybVar = yybVar.source_groups.get(i4);
                    int size2 = zybVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = zybVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray2.put(intValue, xybVar);
                        } else {
                            sparseArray2.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = yybVar.endpoint;
                    if (i3 == 0) {
                        xybVar.videoEndpoint = str;
                    } else {
                        xybVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    xybVar.videoEndpoint = null;
                } else {
                    xybVar.presentationEndpoint = null;
                }
            }
            i3++;
        }
    }

    public final void p(tyb tybVar) {
        if (this.b.version < tybVar.version) {
            this.s = null;
            l(true);
        }
        d0f.a(this.b, tybVar);
        this.b = tybVar;
        this.w = this.b.record_start_date != 0;
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(n4d n4dVar, boolean z) {
        long j;
        yyb yybVar;
        byte b = 2;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = n4dVar.participants.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (n4dVar.participants.get(i).versioned) {
                    int i2 = this.b.version;
                    int i3 = i2 + 1;
                    int i4 = n4dVar.version;
                    if (i3 < i4) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (n21.a) {
                            c50.q(n4dVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(n4dVar);
                        if (this.M == null) {
                            zc2 zc2Var = new zc2(this, b);
                            this.M = zc2Var;
                            pm.i3(zc2Var, 1500L);
                            return;
                        }
                        return;
                    }
                    if (i4 < i2) {
                        if (n21.a) {
                            qe4.b("ignore processParticipantsUpdate because of version");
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
        int i6 = !arrayList.isEmpty() ? ((xyb) c50.g(1, arrayList)).date : 0;
        ws7.f(this.C.a).k(ws7.C2, Long.valueOf(elapsedRealtime));
        int size2 = n4dVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            xyb xybVar = n4dVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = z77.G1(xybVar.peer);
            if (n21.a) {
                StringBuilder o = qp8.o(G1, "process participant ", " left = ");
                o.append(xybVar.left);
                o.append(" versioned ");
                o.append(xybVar.versioned);
                o.append(" flags = ");
                o.append(xybVar.flags);
                o.append(" self = ");
                o.append(i5);
                o.append(" volume = ");
                c50.q(xybVar.volume, o);
            }
            xyb xybVar2 = (xyb) this.d.f(G1);
            boolean z9 = xybVar.left;
            int i8 = size2;
            long j5 = i5;
            bm6 bm6Var = this.P;
            if (z9) {
                if (xybVar2 == null && n4dVar.version == this.b.version) {
                    if (n21.a) {
                        qe4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (xybVar2 != null) {
                    this.d.l(G1);
                    o(xybVar2, false);
                    arrayList.remove(xybVar2);
                    this.g.remove(xybVar2);
                    if (bm6Var.g(G1, null) != null) {
                        l5 l5Var = this.C;
                        if (G1 > j4) {
                            j = elapsedRealtime;
                            s8d b2 = gg7.w1(l5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = qp8.o(G1, "left remove from speaking ", " ");
                            o2.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = qp8.o(G1, "left remove from speaking ", " ");
                            o3.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o3.toString());
                        }
                        bm6Var.l(G1);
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
                        if (z77.G1(((fd2) arrayList2.get(i9)).a.peer) == z77.G1(xybVar2.peer)) {
                            arrayList2.remove(i9);
                            i9--;
                        }
                        i9++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                tyb tybVar = this.b;
                int i10 = tybVar.participants_count - 1;
                tybVar.participants_count = i10;
                if (i10 < 0) {
                    tybVar.participants_count = 0;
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
                if (xybVar2 != null) {
                    if (n21.a) {
                        qe4.b("new participant, update old");
                    }
                    xybVar2.muted = xybVar.muted;
                    if (xybVar.muted && bm6Var.g(G1, null) != null) {
                        bm6Var.l(G1);
                        l5 l5Var2 = this.C;
                        if (G1 > j4) {
                            s8d b22 = gg7.w1(l5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = qp8.o(G1, "muted remove from speaking ", " ");
                            o4.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            iqb O02 = gg7.w1(l5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = qp8.o(G1, "muted remove from speaking ", " ");
                            o5.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o5.toString());
                        }
                        z6 = z8;
                    }
                    if (xybVar.min) {
                        int i11 = xybVar.flags;
                        if ((i11 & 128) != 0 && (xybVar2.flags & 128) == 0) {
                            xybVar.flags = i11 & (-129);
                        }
                        if (xybVar.volume_by_admin && xybVar2.volume_by_admin) {
                            xybVar2.volume = xybVar.volume;
                        }
                    } else {
                        xybVar2.volume = xybVar.volume;
                        xybVar2.muted_by_you = xybVar.muted_by_you;
                    }
                    xybVar2.flags = xybVar.flags;
                    xybVar2.can_self_unmute = xybVar.can_self_unmute;
                    xybVar2.video_joined = xybVar.video_joined;
                    if (xybVar2.raise_hand_rating == j4 && xybVar.raise_hand_rating != j4) {
                        xybVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    xybVar2.raise_hand_rating = xybVar.raise_hand_rating;
                    xybVar2.date = xybVar.date;
                    int max = Math.max(xybVar2.active_date, xybVar.active_date);
                    xybVar2.lastTypingDate = max;
                    if (j != xybVar2.lastVisibleDate) {
                        xybVar2.active_date = max;
                    }
                    if (xybVar2.source == xybVar.source && j(xybVar2.video, xybVar.video) && j(xybVar2.presentation, xybVar.presentation)) {
                        yyb yybVar2 = xybVar2.video;
                        if (yybVar2 != null && (yybVar = xybVar.video) != null) {
                            yybVar2.paused = yybVar.paused;
                        }
                    } else {
                        o(xybVar2, false);
                        xybVar2.video = xybVar.video;
                        xybVar2.presentation = xybVar.presentation;
                        xybVar2.source = xybVar.source;
                        o(xybVar2, z8);
                        xybVar.presentationEndpoint = xybVar2.presentationEndpoint;
                        xybVar.videoEndpoint = xybVar2.videoEndpoint;
                        xybVar.videoIndex = xybVar2.videoIndex;
                    }
                } else {
                    if (xybVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        tyb tybVar2 = this.b;
                        tybVar2.participants_count++;
                        if (n4dVar.version == tybVar2.version) {
                            if (n21.a) {
                                qe4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (n21.a) {
                            qe4.b("new participant, just joined");
                        }
                    }
                    if (xybVar.raise_hand_rating != j4) {
                        xybVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || xybVar.date <= i6 || xybVar.active_date != 0 || xybVar.can_self_unmute || !xybVar.muted || !xybVar.min || this.t) {
                        arrayList.add(xybVar);
                    }
                    this.d.k(G1, xybVar);
                    o(xybVar, true);
                }
                if (G1 == j5 && xybVar.active_date == 0 && (xybVar.can_self_unmute || !xybVar.muted)) {
                    xybVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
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
        int i12 = n4dVar.version;
        tyb tybVar3 = this.b;
        if (i12 > tybVar3.version) {
            tybVar3.version = i12;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (n21.a) {
            c50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        byte b3 = 3;
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            cke ckeVar = new cke();
            ckeVar.call = h(this.a);
            ckeVar.offset = "";
            ckeVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new ad2(this, b3));
        }
        if (z4) {
            if (z5) {
                B();
            }
            ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            ws7.f(this.C.a).k(ws7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        ws7.f(this.C.a).k(ws7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            xyb xybVar = (xyb) this.d.f(l.longValue());
            if (xybVar == null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(l);
            } else if (i - xybVar.lastTypingDate > 10) {
                if (xybVar.lastVisibleDate != i) {
                    xybVar.active_date = i;
                }
                xybVar.lastTypingDate = i;
                z = true;
            }
        }
        if (arrayList2 != null) {
            m(arrayList2, true, null);
        }
        if (z) {
            B();
            ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        wa waVar = new wa((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, waVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                n4d n4dVar = (n4d) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = n4dVar.version;
                char c = (i2 == i3 || i == i3) ? (char) 0 : i < i3 ? (char) 1 : (char) 2;
                if (c == 0) {
                    q(n4dVar, true);
                    arrayList.remove(0);
                    z = true;
                } else {
                    if (c == 1) {
                        if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                            if (n21.a) {
                                qe4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                            }
                            if (z) {
                                this.I = System.currentTimeMillis();
                                return;
                            }
                            return;
                        }
                        if (n21.a) {
                            qe4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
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
            if (n21.a) {
                qe4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        wje wjeVar = new wje();
        wjeVar.call = h(this.a);
        wjeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(wjeVar, new ad2(this, (byte) 2));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(l5 l5Var, long j, csd csdVar) {
        this.c = j;
        this.C = l5Var;
        tyb tybVar = this.b;
        tyb tybVar2 = csdVar.call;
        d0f.a(tybVar, tybVar2);
        this.b = tybVar2;
        int i = tybVar2.record_start_date;
        this.w = i != 0;
        int size = csdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            xyb xybVar = csdVar.participants.get(i2);
            this.d.k(z77.G1(xybVar.peer), xybVar);
            this.e.add(xybVar);
            o(xybVar, true);
        }
        B();
        this.s = csdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(l5 l5Var, tyb tybVar) {
        this.c = 0L;
        this.C = l5Var;
        d0f.a(this.b, tybVar);
        this.b = tybVar;
        this.w = tybVar.record_start_date != 0;
        B();
        l(true);
        f();
        if (tybVar.rtmp_stream) {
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

    public final void y(h4c h4cVar) {
        if (h4cVar == null) {
            this.J = null;
            return;
        }
        if (h4cVar instanceof q4c) {
            wnc wncVar = new wnc();
            this.J = wncVar;
            wncVar.user_id = zhf.h(this.C.a).e();
        } else if (h4cVar instanceof r4c) {
            wnc wncVar2 = new wnc();
            this.J = wncVar2;
            wncVar2.user_id = h4cVar.user_id;
        } else if (h4cVar instanceof n4c) {
            unc uncVar = new unc();
            this.J = uncVar;
            uncVar.chat_id = h4cVar.chat_id;
        } else {
            snc sncVar = new snc();
            this.J = sncVar;
            sncVar.channel_id = h4cVar.channel_id;
        }
    }

    public final void z(String str) {
        uje ujeVar = new uje();
        ujeVar.call = h(this.a);
        ujeVar.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(ujeVar, new ad2(this, (byte) 0));
    }
}
