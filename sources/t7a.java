// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class t7a {
    public int a;
    public final e0d b;
    public final long c;
    public final int d;
    public boolean e;
    public final boolean f;
    public final boolean j;
    public final boolean k;
    public boolean l;
    public String n;
    public final boolean q;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public boolean m = true;
    public int o = -1;
    public final HashSet p = new HashSet();
    public final ArrayList r = new ArrayList();
    public final j7a s = new j7a();

    public t7a(int i, long j, e0d e0dVar) {
        x0d x0dVar;
        this.d = i;
        this.b = e0dVar;
        this.f = j < 0;
        this.c = j;
        x0d x0dVar2 = e0dVar.views;
        int i2 = x0dVar2 == null ? 0 : x0dVar2.views_count;
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        boolean z = h9b.v(e0dVar) && !zhf.h(i).p();
        this.j = z;
        if (z && (x0dVar = e0dVar.views) != null && x0dVar.reactions_count > 0) {
            this.j = false;
            this.k = true;
            z = false;
        }
        if (z) {
            return;
        }
        this.l = true;
        if (e0dVar.views != null) {
            for (int i3 = 0; i3 < e0dVar.views.recent_viewers.size(); i3++) {
                Long l = e0dVar.views.recent_viewers.get(i3);
                long longValue = l.longValue();
                if (gg7.w1(i).b2(l) != null) {
                    t0d t0dVar = new t0d();
                    t0dVar.user_id = longValue;
                    t0dVar.date = 0;
                    this.g.add(t0dVar);
                }
            }
        }
    }

    public final void a() {
        String str;
        String str2;
        String str3;
        String str4;
        if (this.f) {
            return;
        }
        ArrayList arrayList = this.g;
        arrayList.clear();
        j7a j7aVar = this.s;
        boolean z = j7aVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(j7aVar.c)) {
            if (TextUtils.isEmpty(j7aVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = j7aVar.c.trim().toLowerCase();
                str2 = rf6.D0().S0(str, true, false);
                str4 = c50.i(" ", str);
                str3 = c50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                s8d b2 = gg7.w1(this.d).b2(Long.valueOf(((s0d) arrayList2.get(i)).user_id));
                boolean z2 = !j7aVar.b || (b2 != null && b2.contact);
                if (z2 && str != null) {
                    String lowerCase = uv2.m(0, b2.first_name, b2.last_name).toLowerCase();
                    String p = iif.p(b2);
                    String N3 = pm.N3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                        z2 = false;
                    }
                }
                if (z2) {
                    arrayList.add((s0d) arrayList2.get(i));
                }
            }
        } else {
            arrayList.addAll(arrayList2);
        }
        if (j7aVar.a) {
            return;
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 13)));
    }

    public final int b() {
        return (this.f ? this.i : this.g).size();
    }

    public final void c() {
        if (this.e || !this.m || this.j) {
            return;
        }
        boolean z = this.f;
        long j = this.c;
        final byte b = 0;
        int i = this.d;
        e0d e0dVar = this.b;
        j7a j7aVar = this.s;
        final byte b2 = 1;
        if (z) {
            nme nmeVar = new nme();
            nmeVar.forwards_first = j7aVar.a;
            nmeVar.id = e0dVar.id;
            nmeVar.peer = gg7.w1(i).n1(j);
            nmeVar.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            nmeVar.offset = this.n;
            this.e = true;
            qe4.b("SelfStoryViewsPage reactions load next " + e0dVar.id + " " + this.l + " offset=" + nmeVar.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(nmeVar, new RequestDelegate(this) { // from class: r7a
                public final /* synthetic */ t7a b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (b) {
                        case 0:
                            final byte b3 = 0;
                            final t7a t7aVar = this.b;
                            final int[] iArr = r2;
                            pm.h3(new Runnable() { // from class: s7a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    String str2;
                                    boolean z2;
                                    boolean z3;
                                    byte b4 = b3;
                                    String str3 = " has next ";
                                    String str4 = " response  totalItems ";
                                    int i2 = 0;
                                    jxb jxbVar2 = jxbVar;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr2 = iArr;
                                    t7a t7aVar2 = t7aVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = t7aVar2.r;
                                            e0d e0dVar2 = t7aVar2.b;
                                            int i3 = t7aVar2.d;
                                            ArrayList arrayList2 = t7aVar2.i;
                                            if (iArr2[0] != t7aVar2.o) {
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                                break;
                                            } else {
                                                t7aVar2.e = false;
                                                t7aVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    jtd jtdVar = (jtd) tLObject2;
                                                    gg7.w1(i3).o4(jtdVar.users, false);
                                                    gg7.w1(i3).h4(jtdVar.chats, false);
                                                    wi7.c0(i3).s1(jtdVar.users, jtdVar.chats, true, false);
                                                    if (t7aVar2.l) {
                                                        t7aVar2.l = false;
                                                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                            t7aVar2.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i4)).peer_id)));
                                                        }
                                                        arrayList2.clear();
                                                        t7aVar2.h.clear();
                                                    }
                                                    arrayList2.addAll(jtdVar.reactions);
                                                    if (jtdVar.reactions.isEmpty()) {
                                                        t7aVar2.m = false;
                                                    } else {
                                                        t7aVar2.m = true;
                                                    }
                                                    String str5 = jtdVar.next_offset;
                                                    t7aVar2.n = str5;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        t7aVar2.m = false;
                                                    }
                                                    if (e0dVar2.views == null) {
                                                        e0dVar2.views = new y0d();
                                                    }
                                                    int i5 = t7aVar2.a;
                                                    int i6 = jtdVar.count;
                                                    boolean z4 = i5 != i6;
                                                    t7aVar2.a = i6;
                                                    if (z4) {
                                                        ws7.f(i3).k(ws7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar2.a = 0;
                                                    }
                                                    t7aVar2.m = false;
                                                }
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar2.m);
                                                while (i2 < arrayList.size()) {
                                                    ((u7a) arrayList.get(i2)).c(t7aVar2);
                                                    i2++;
                                                }
                                                if (arrayList2.size() < 20 && t7aVar2.m) {
                                                    t7aVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList3 = t7aVar2.r;
                                            ArrayList arrayList4 = t7aVar2.h;
                                            int i7 = t7aVar2.d;
                                            e0d e0dVar3 = t7aVar2.b;
                                            ArrayList arrayList5 = t7aVar2.g;
                                            if (iArr2[0] != t7aVar2.o) {
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                                break;
                                            } else {
                                                t7aVar2.e = false;
                                                t7aVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    ltd ltdVar = (ltd) tLObject2;
                                                    bm6 bm6Var = gg7.w1(i7).S1().M;
                                                    if (ltdVar.views != null) {
                                                        int i8 = 0;
                                                        while (i8 < ltdVar.views.size()) {
                                                            s0d s0dVar = ltdVar.views.get(i8);
                                                            String str6 = str3;
                                                            String str7 = str4;
                                                            if (bm6Var.d(s0dVar.user_id)) {
                                                                bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                            }
                                                            i8++;
                                                            str3 = str6;
                                                            str4 = str7;
                                                        }
                                                    }
                                                    str = str3;
                                                    str2 = str4;
                                                    gg7.w1(i7).o4(ltdVar.users, false);
                                                    gg7.w1(i7).h4(ltdVar.chats, false);
                                                    wi7.c0(i7).s1(ltdVar.users, ltdVar.chats, true, false);
                                                    if (t7aVar2.l) {
                                                        t7aVar2.l = false;
                                                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                            t7aVar2.p.add(Long.valueOf(((s0d) arrayList5.get(i9)).user_id));
                                                        }
                                                        arrayList5.clear();
                                                        arrayList4.clear();
                                                    }
                                                    boolean z5 = t7aVar2.q;
                                                    ArrayList<s0d> arrayList6 = ltdVar.views;
                                                    if (z5) {
                                                        arrayList4.addAll(arrayList6);
                                                        t7aVar2.a();
                                                    } else {
                                                        arrayList5.addAll(arrayList6);
                                                    }
                                                    if (ltdVar.views.isEmpty()) {
                                                        t7aVar2.m = false;
                                                    } else {
                                                        t7aVar2.m = true;
                                                    }
                                                    String str8 = ltdVar.next_offset;
                                                    t7aVar2.n = str8;
                                                    if (TextUtils.isEmpty(str8)) {
                                                        t7aVar2.m = false;
                                                    }
                                                    x0d x0dVar = e0dVar3.views;
                                                    if (x0dVar == null) {
                                                        x0dVar = new y0d();
                                                        e0dVar3.views = x0dVar;
                                                    }
                                                    if (ltdVar.count > x0dVar.views_count) {
                                                        x0dVar.recent_viewers.clear();
                                                        int i10 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, ltdVar.users.size());
                                                            x0d x0dVar2 = e0dVar3.views;
                                                            if (i10 < min) {
                                                                i10 = emg.f(i10, 1, ltdVar.users.get(i10).id, x0dVar2.recent_viewers);
                                                            } else {
                                                                x0dVar2.views_count = ltdVar.count;
                                                                x0dVar = x0dVar2;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    int i11 = x0dVar.reactions_count;
                                                    int i12 = ltdVar.reactions_count;
                                                    if (i11 != i12) {
                                                        x0dVar.reactions_count = i12;
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        ws7.f(i7).k(ws7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    str = " has next ";
                                                    str2 = " response  totalItems ";
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar2.a = 0;
                                                    }
                                                    t7aVar2.m = false;
                                                }
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + str2 + arrayList5.size() + str + t7aVar2.m);
                                                while (i2 < arrayList3.size()) {
                                                    ((u7a) arrayList3.get(i2)).c(t7aVar2);
                                                    i2++;
                                                }
                                                if (arrayList5.size() < 20 && t7aVar2.m) {
                                                    t7aVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 1;
                            final t7a t7aVar2 = this.b;
                            final int[] iArr2 = r2;
                            pm.h3(new Runnable() { // from class: s7a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    String str2;
                                    boolean z2;
                                    boolean z3;
                                    byte b42 = b4;
                                    String str3 = " has next ";
                                    String str4 = " response  totalItems ";
                                    int i2 = 0;
                                    jxb jxbVar2 = jxbVar;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr22 = iArr2;
                                    t7a t7aVar22 = t7aVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = t7aVar22.r;
                                            e0d e0dVar2 = t7aVar22.b;
                                            int i3 = t7aVar22.d;
                                            ArrayList arrayList2 = t7aVar22.i;
                                            if (iArr22[0] != t7aVar22.o) {
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                                break;
                                            } else {
                                                t7aVar22.e = false;
                                                t7aVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    jtd jtdVar = (jtd) tLObject2;
                                                    gg7.w1(i3).o4(jtdVar.users, false);
                                                    gg7.w1(i3).h4(jtdVar.chats, false);
                                                    wi7.c0(i3).s1(jtdVar.users, jtdVar.chats, true, false);
                                                    if (t7aVar22.l) {
                                                        t7aVar22.l = false;
                                                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                            t7aVar22.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i4)).peer_id)));
                                                        }
                                                        arrayList2.clear();
                                                        t7aVar22.h.clear();
                                                    }
                                                    arrayList2.addAll(jtdVar.reactions);
                                                    if (jtdVar.reactions.isEmpty()) {
                                                        t7aVar22.m = false;
                                                    } else {
                                                        t7aVar22.m = true;
                                                    }
                                                    String str5 = jtdVar.next_offset;
                                                    t7aVar22.n = str5;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        t7aVar22.m = false;
                                                    }
                                                    if (e0dVar2.views == null) {
                                                        e0dVar2.views = new y0d();
                                                    }
                                                    int i5 = t7aVar22.a;
                                                    int i6 = jtdVar.count;
                                                    boolean z4 = i5 != i6;
                                                    t7aVar22.a = i6;
                                                    if (z4) {
                                                        ws7.f(i3).k(ws7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar22.a = 0;
                                                    }
                                                    t7aVar22.m = false;
                                                }
                                                qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar22.m);
                                                while (i2 < arrayList.size()) {
                                                    ((u7a) arrayList.get(i2)).c(t7aVar22);
                                                    i2++;
                                                }
                                                if (arrayList2.size() < 20 && t7aVar22.m) {
                                                    t7aVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList3 = t7aVar22.r;
                                            ArrayList arrayList4 = t7aVar22.h;
                                            int i7 = t7aVar22.d;
                                            e0d e0dVar3 = t7aVar22.b;
                                            ArrayList arrayList5 = t7aVar22.g;
                                            if (iArr22[0] != t7aVar22.o) {
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                                break;
                                            } else {
                                                t7aVar22.e = false;
                                                t7aVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    ltd ltdVar = (ltd) tLObject2;
                                                    bm6 bm6Var = gg7.w1(i7).S1().M;
                                                    if (ltdVar.views != null) {
                                                        int i8 = 0;
                                                        while (i8 < ltdVar.views.size()) {
                                                            s0d s0dVar = ltdVar.views.get(i8);
                                                            String str6 = str3;
                                                            String str7 = str4;
                                                            if (bm6Var.d(s0dVar.user_id)) {
                                                                bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                            }
                                                            i8++;
                                                            str3 = str6;
                                                            str4 = str7;
                                                        }
                                                    }
                                                    str = str3;
                                                    str2 = str4;
                                                    gg7.w1(i7).o4(ltdVar.users, false);
                                                    gg7.w1(i7).h4(ltdVar.chats, false);
                                                    wi7.c0(i7).s1(ltdVar.users, ltdVar.chats, true, false);
                                                    if (t7aVar22.l) {
                                                        t7aVar22.l = false;
                                                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                            t7aVar22.p.add(Long.valueOf(((s0d) arrayList5.get(i9)).user_id));
                                                        }
                                                        arrayList5.clear();
                                                        arrayList4.clear();
                                                    }
                                                    boolean z5 = t7aVar22.q;
                                                    ArrayList<s0d> arrayList6 = ltdVar.views;
                                                    if (z5) {
                                                        arrayList4.addAll(arrayList6);
                                                        t7aVar22.a();
                                                    } else {
                                                        arrayList5.addAll(arrayList6);
                                                    }
                                                    if (ltdVar.views.isEmpty()) {
                                                        t7aVar22.m = false;
                                                    } else {
                                                        t7aVar22.m = true;
                                                    }
                                                    String str8 = ltdVar.next_offset;
                                                    t7aVar22.n = str8;
                                                    if (TextUtils.isEmpty(str8)) {
                                                        t7aVar22.m = false;
                                                    }
                                                    x0d x0dVar = e0dVar3.views;
                                                    if (x0dVar == null) {
                                                        x0dVar = new y0d();
                                                        e0dVar3.views = x0dVar;
                                                    }
                                                    if (ltdVar.count > x0dVar.views_count) {
                                                        x0dVar.recent_viewers.clear();
                                                        int i10 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, ltdVar.users.size());
                                                            x0d x0dVar2 = e0dVar3.views;
                                                            if (i10 < min) {
                                                                i10 = emg.f(i10, 1, ltdVar.users.get(i10).id, x0dVar2.recent_viewers);
                                                            } else {
                                                                x0dVar2.views_count = ltdVar.count;
                                                                x0dVar = x0dVar2;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    int i11 = x0dVar.reactions_count;
                                                    int i12 = ltdVar.reactions_count;
                                                    if (i11 != i12) {
                                                        x0dVar.reactions_count = i12;
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        ws7.f(i7).k(ws7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    str = " has next ";
                                                    str2 = " response  totalItems ";
                                                    if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                        t7aVar22.a = 0;
                                                    }
                                                    t7aVar22.m = false;
                                                }
                                                qe4.b("SelfStoryViewsPage " + e0dVar3.id + str2 + arrayList5.size() + str + t7aVar22.m);
                                                while (i2 < arrayList3.size()) {
                                                    ((u7a) arrayList3.get(i2)).c(t7aVar22);
                                                    i2++;
                                                }
                                                if (arrayList5.size() < 20 && t7aVar22.m) {
                                                    t7aVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            this.o = sendRequest;
            final int[] iArr = {sendRequest};
            return;
        }
        ome omeVar = new ome();
        omeVar.id = e0dVar.id;
        omeVar.peer = gg7.w1(i).n1(j);
        if (this.q) {
            omeVar.just_contacts = false;
            omeVar.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(j7aVar.c)) {
                omeVar.q = j7aVar.c;
            }
            omeVar.just_contacts = j7aVar.b;
            omeVar.reactions_first = j7aVar.a;
        }
        omeVar.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        omeVar.offset = str;
        if (str == null) {
            omeVar.offset = "";
        }
        this.e = true;
        qe4.b("SelfStoryViewsPage load next " + e0dVar.id + " " + this.l + " offset=" + omeVar.offset + " q" + omeVar.q + " " + omeVar.just_contacts + " " + omeVar.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(omeVar, new RequestDelegate(this) { // from class: r7a
            public final /* synthetic */ t7a b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                switch (b2) {
                    case 0:
                        final byte b3 = 0;
                        final t7a t7aVar = this.b;
                        final int[] iArr2 = r2;
                        pm.h3(new Runnable() { // from class: s7a
                            @Override // java.lang.Runnable
                            public final void run() {
                                String str2;
                                String str22;
                                boolean z2;
                                boolean z3;
                                byte b42 = b3;
                                String str3 = " has next ";
                                String str4 = " response  totalItems ";
                                int i2 = 0;
                                jxb jxbVar2 = jxbVar;
                                TLObject tLObject2 = tLObject;
                                int[] iArr22 = iArr2;
                                t7a t7aVar22 = t7aVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = t7aVar22.r;
                                        e0d e0dVar2 = t7aVar22.b;
                                        int i3 = t7aVar22.d;
                                        ArrayList arrayList2 = t7aVar22.i;
                                        if (iArr22[0] != t7aVar22.o) {
                                            qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                            break;
                                        } else {
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                jtd jtdVar = (jtd) tLObject2;
                                                gg7.w1(i3).o4(jtdVar.users, false);
                                                gg7.w1(i3).h4(jtdVar.chats, false);
                                                wi7.c0(i3).s1(jtdVar.users, jtdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                        t7aVar22.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i4)).peer_id)));
                                                    }
                                                    arrayList2.clear();
                                                    t7aVar22.h.clear();
                                                }
                                                arrayList2.addAll(jtdVar.reactions);
                                                if (jtdVar.reactions.isEmpty()) {
                                                    t7aVar22.m = false;
                                                } else {
                                                    t7aVar22.m = true;
                                                }
                                                String str5 = jtdVar.next_offset;
                                                t7aVar22.n = str5;
                                                if (TextUtils.isEmpty(str5)) {
                                                    t7aVar22.m = false;
                                                }
                                                if (e0dVar2.views == null) {
                                                    e0dVar2.views = new y0d();
                                                }
                                                int i5 = t7aVar22.a;
                                                int i6 = jtdVar.count;
                                                boolean z4 = i5 != i6;
                                                t7aVar22.a = i6;
                                                if (z4) {
                                                    ws7.f(i3).k(ws7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            }
                                            qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar22.m);
                                            while (i2 < arrayList.size()) {
                                                ((u7a) arrayList.get(i2)).c(t7aVar22);
                                                i2++;
                                            }
                                            if (arrayList2.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = t7aVar22.r;
                                        ArrayList arrayList4 = t7aVar22.h;
                                        int i7 = t7aVar22.d;
                                        e0d e0dVar3 = t7aVar22.b;
                                        ArrayList arrayList5 = t7aVar22.g;
                                        if (iArr22[0] != t7aVar22.o) {
                                            qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                            break;
                                        } else {
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                ltd ltdVar = (ltd) tLObject2;
                                                bm6 bm6Var = gg7.w1(i7).S1().M;
                                                if (ltdVar.views != null) {
                                                    int i8 = 0;
                                                    while (i8 < ltdVar.views.size()) {
                                                        s0d s0dVar = ltdVar.views.get(i8);
                                                        String str6 = str3;
                                                        String str7 = str4;
                                                        if (bm6Var.d(s0dVar.user_id)) {
                                                            bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                        }
                                                        i8++;
                                                        str3 = str6;
                                                        str4 = str7;
                                                    }
                                                }
                                                str2 = str3;
                                                str22 = str4;
                                                gg7.w1(i7).o4(ltdVar.users, false);
                                                gg7.w1(i7).h4(ltdVar.chats, false);
                                                wi7.c0(i7).s1(ltdVar.users, ltdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                        t7aVar22.p.add(Long.valueOf(((s0d) arrayList5.get(i9)).user_id));
                                                    }
                                                    arrayList5.clear();
                                                    arrayList4.clear();
                                                }
                                                boolean z5 = t7aVar22.q;
                                                ArrayList<s0d> arrayList6 = ltdVar.views;
                                                if (z5) {
                                                    arrayList4.addAll(arrayList6);
                                                    t7aVar22.a();
                                                } else {
                                                    arrayList5.addAll(arrayList6);
                                                }
                                                if (ltdVar.views.isEmpty()) {
                                                    t7aVar22.m = false;
                                                } else {
                                                    t7aVar22.m = true;
                                                }
                                                String str8 = ltdVar.next_offset;
                                                t7aVar22.n = str8;
                                                if (TextUtils.isEmpty(str8)) {
                                                    t7aVar22.m = false;
                                                }
                                                x0d x0dVar = e0dVar3.views;
                                                if (x0dVar == null) {
                                                    x0dVar = new y0d();
                                                    e0dVar3.views = x0dVar;
                                                }
                                                if (ltdVar.count > x0dVar.views_count) {
                                                    x0dVar.recent_viewers.clear();
                                                    int i10 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, ltdVar.users.size());
                                                        x0d x0dVar2 = e0dVar3.views;
                                                        if (i10 < min) {
                                                            i10 = emg.f(i10, 1, ltdVar.users.get(i10).id, x0dVar2.recent_viewers);
                                                        } else {
                                                            x0dVar2.views_count = ltdVar.count;
                                                            x0dVar = x0dVar2;
                                                            z2 = true;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                int i11 = x0dVar.reactions_count;
                                                int i12 = ltdVar.reactions_count;
                                                if (i11 != i12) {
                                                    x0dVar.reactions_count = i12;
                                                    z3 = true;
                                                } else {
                                                    z3 = z2;
                                                }
                                                if (z3) {
                                                    ws7.f(i7).k(ws7.E5, new Object[0]);
                                                }
                                            } else {
                                                str2 = " has next ";
                                                str22 = " response  totalItems ";
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            }
                                            qe4.b("SelfStoryViewsPage " + e0dVar3.id + str22 + arrayList5.size() + str2 + t7aVar22.m);
                                            while (i2 < arrayList3.size()) {
                                                ((u7a) arrayList3.get(i2)).c(t7aVar22);
                                                i2++;
                                            }
                                            if (arrayList5.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b4 = 1;
                        final t7a t7aVar2 = this.b;
                        final int[] iArr22 = r2;
                        pm.h3(new Runnable() { // from class: s7a
                            @Override // java.lang.Runnable
                            public final void run() {
                                String str2;
                                String str22;
                                boolean z2;
                                boolean z3;
                                byte b42 = b4;
                                String str3 = " has next ";
                                String str4 = " response  totalItems ";
                                int i2 = 0;
                                jxb jxbVar2 = jxbVar;
                                TLObject tLObject2 = tLObject;
                                int[] iArr222 = iArr22;
                                t7a t7aVar22 = t7aVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = t7aVar22.r;
                                        e0d e0dVar2 = t7aVar22.b;
                                        int i3 = t7aVar22.d;
                                        ArrayList arrayList2 = t7aVar22.i;
                                        if (iArr222[0] != t7aVar22.o) {
                                            qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " localId != reqId");
                                            break;
                                        } else {
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                jtd jtdVar = (jtd) tLObject2;
                                                gg7.w1(i3).o4(jtdVar.users, false);
                                                gg7.w1(i3).h4(jtdVar.chats, false);
                                                wi7.c0(i3).s1(jtdVar.users, jtdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                        t7aVar22.p.add(Long.valueOf(nth.n(((o0d) arrayList2.get(i4)).peer_id)));
                                                    }
                                                    arrayList2.clear();
                                                    t7aVar22.h.clear();
                                                }
                                                arrayList2.addAll(jtdVar.reactions);
                                                if (jtdVar.reactions.isEmpty()) {
                                                    t7aVar22.m = false;
                                                } else {
                                                    t7aVar22.m = true;
                                                }
                                                String str5 = jtdVar.next_offset;
                                                t7aVar22.n = str5;
                                                if (TextUtils.isEmpty(str5)) {
                                                    t7aVar22.m = false;
                                                }
                                                if (e0dVar2.views == null) {
                                                    e0dVar2.views = new y0d();
                                                }
                                                int i5 = t7aVar22.a;
                                                int i6 = jtdVar.count;
                                                boolean z4 = i5 != i6;
                                                t7aVar22.a = i6;
                                                if (z4) {
                                                    ws7.f(i3).k(ws7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            }
                                            qe4.b("SelfStoryViewsPage reactions " + e0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + t7aVar22.m);
                                            while (i2 < arrayList.size()) {
                                                ((u7a) arrayList.get(i2)).c(t7aVar22);
                                                i2++;
                                            }
                                            if (arrayList2.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = t7aVar22.r;
                                        ArrayList arrayList4 = t7aVar22.h;
                                        int i7 = t7aVar22.d;
                                        e0d e0dVar3 = t7aVar22.b;
                                        ArrayList arrayList5 = t7aVar22.g;
                                        if (iArr222[0] != t7aVar22.o) {
                                            qe4.b("SelfStoryViewsPage " + e0dVar3.id + " localId != reqId");
                                            break;
                                        } else {
                                            t7aVar22.e = false;
                                            t7aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                ltd ltdVar = (ltd) tLObject2;
                                                bm6 bm6Var = gg7.w1(i7).S1().M;
                                                if (ltdVar.views != null) {
                                                    int i8 = 0;
                                                    while (i8 < ltdVar.views.size()) {
                                                        s0d s0dVar = ltdVar.views.get(i8);
                                                        String str6 = str3;
                                                        String str7 = str4;
                                                        if (bm6Var.d(s0dVar.user_id)) {
                                                            bm6Var.k(s0dVar.user_id, Boolean.valueOf(s0dVar.blocked_my_stories_from));
                                                        }
                                                        i8++;
                                                        str3 = str6;
                                                        str4 = str7;
                                                    }
                                                }
                                                str2 = str3;
                                                str22 = str4;
                                                gg7.w1(i7).o4(ltdVar.users, false);
                                                gg7.w1(i7).h4(ltdVar.chats, false);
                                                wi7.c0(i7).s1(ltdVar.users, ltdVar.chats, true, false);
                                                if (t7aVar22.l) {
                                                    t7aVar22.l = false;
                                                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                        t7aVar22.p.add(Long.valueOf(((s0d) arrayList5.get(i9)).user_id));
                                                    }
                                                    arrayList5.clear();
                                                    arrayList4.clear();
                                                }
                                                boolean z5 = t7aVar22.q;
                                                ArrayList<s0d> arrayList6 = ltdVar.views;
                                                if (z5) {
                                                    arrayList4.addAll(arrayList6);
                                                    t7aVar22.a();
                                                } else {
                                                    arrayList5.addAll(arrayList6);
                                                }
                                                if (ltdVar.views.isEmpty()) {
                                                    t7aVar22.m = false;
                                                } else {
                                                    t7aVar22.m = true;
                                                }
                                                String str8 = ltdVar.next_offset;
                                                t7aVar22.n = str8;
                                                if (TextUtils.isEmpty(str8)) {
                                                    t7aVar22.m = false;
                                                }
                                                x0d x0dVar = e0dVar3.views;
                                                if (x0dVar == null) {
                                                    x0dVar = new y0d();
                                                    e0dVar3.views = x0dVar;
                                                }
                                                if (ltdVar.count > x0dVar.views_count) {
                                                    x0dVar.recent_viewers.clear();
                                                    int i10 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, ltdVar.users.size());
                                                        x0d x0dVar2 = e0dVar3.views;
                                                        if (i10 < min) {
                                                            i10 = emg.f(i10, 1, ltdVar.users.get(i10).id, x0dVar2.recent_viewers);
                                                        } else {
                                                            x0dVar2.views_count = ltdVar.count;
                                                            x0dVar = x0dVar2;
                                                            z2 = true;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                int i11 = x0dVar.reactions_count;
                                                int i12 = ltdVar.reactions_count;
                                                if (i11 != i12) {
                                                    x0dVar.reactions_count = i12;
                                                    z3 = true;
                                                } else {
                                                    z3 = z2;
                                                }
                                                if (z3) {
                                                    ws7.f(i7).k(ws7.E5, new Object[0]);
                                                }
                                            } else {
                                                str2 = " has next ";
                                                str22 = " response  totalItems ";
                                                if (jxbVar2 != null && "MSG_ID_INVALID".equals(jxbVar2.text)) {
                                                    t7aVar22.a = 0;
                                                }
                                                t7aVar22.m = false;
                                            }
                                            qe4.b("SelfStoryViewsPage " + e0dVar3.id + str22 + arrayList5.size() + str2 + t7aVar22.m);
                                            while (i2 < arrayList3.size()) {
                                                ((u7a) arrayList3.get(i2)).c(t7aVar22);
                                                i2++;
                                            }
                                            if (arrayList5.size() < 20 && t7aVar22.m) {
                                                t7aVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        this.o = sendRequest2;
        final int[] iArr2 = {sendRequest2};
    }

    public final void d() {
        if (this.o >= 0) {
            ConnectionsManager.getInstance(this.d).cancelRequest(this.o, false);
        }
        this.o = -1;
    }

    public final void e(j7a j7aVar, boolean z, boolean z2) {
        j7a j7aVar2 = new j7a();
        j7aVar2.a = j7aVar.a;
        j7aVar2.b = j7aVar.b;
        j7aVar2.c = j7aVar.c;
        int i = 0;
        if (!z) {
            j7aVar2.b = false;
        }
        if (!z2) {
            j7aVar2.a = true;
        }
        j7a j7aVar3 = this.s;
        if (j7aVar3.equals(j7aVar2)) {
            return;
        }
        j7aVar3.a = j7aVar2.a;
        j7aVar3.b = j7aVar2.b;
        j7aVar3.c = j7aVar2.c;
        if (this.f || !this.q) {
            d();
            this.g.clear();
            this.i.clear();
            this.l = true;
            this.e = false;
            this.m = true;
            this.n = "";
            c();
            return;
        }
        a();
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            ((u7a) arrayList.get(i)).c(this);
            i++;
        }
    }
}
