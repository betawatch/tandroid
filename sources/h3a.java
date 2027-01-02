// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h3a {
    public int a;
    public final i0d b;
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
    public final x2a s = new x2a();

    public h3a(int i, long j, i0d i0dVar) {
        c1d c1dVar;
        this.d = i;
        this.b = i0dVar;
        this.f = j < 0;
        this.c = j;
        c1d c1dVar2 = i0dVar.views;
        int i2 = c1dVar2 == null ? 0 : c1dVar2.views_count;
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        boolean z = c4b.v(i0dVar) && !yhf.h(i).p();
        this.j = z;
        if (z && (c1dVar = i0dVar.views) != null && c1dVar.reactions_count > 0) {
            this.j = false;
            this.k = true;
            z = false;
        }
        if (z) {
            return;
        }
        this.l = true;
        if (i0dVar.views != null) {
            for (int i3 = 0; i3 < i0dVar.views.recent_viewers.size(); i3++) {
                Long l = i0dVar.views.recent_viewers.get(i3);
                long longValue = l.longValue();
                if (rd7.w1(i).b2(l) != null) {
                    y0d y0dVar = new y0d();
                    y0dVar.user_id = longValue;
                    y0dVar.date = 0;
                    this.g.add(y0dVar);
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
        x2a x2aVar = this.s;
        boolean z = x2aVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(x2aVar.c)) {
            if (TextUtils.isEmpty(x2aVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = x2aVar.c.trim().toLowerCase();
                str2 = md6.D0().S0(str, true, false);
                str4 = b50.i(" ", str);
                str3 = b50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                w8d b2 = rd7.w1(this.d).b2(Long.valueOf(((x0d) arrayList2.get(i)).user_id));
                boolean z2 = !x2aVar.b || (b2 != null && b2.contact);
                if (z2 && str != null) {
                    String lowerCase = wu2.m(0, b2.first_name, b2.last_name).toLowerCase();
                    String p = hif.p(b2);
                    String N3 = pm.N3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                        z2 = false;
                    }
                }
                if (z2) {
                    arrayList.add((x0d) arrayList2.get(i));
                }
            }
        } else {
            arrayList.addAll(arrayList2);
        }
        if (x2aVar.a) {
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
        i0d i0dVar = this.b;
        x2a x2aVar = this.s;
        final byte b2 = 1;
        if (z) {
            vme vmeVar = new vme();
            vmeVar.forwards_first = x2aVar.a;
            vmeVar.id = i0dVar.id;
            vmeVar.peer = rd7.w1(i).n1(j);
            vmeVar.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            vmeVar.offset = this.n;
            this.e = true;
            xc4.b("SelfStoryViewsPage reactions load next " + i0dVar.id + " " + this.l + " offset=" + vmeVar.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(vmeVar, new RequestDelegate(this) { // from class: f3a
                public final /* synthetic */ h3a b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    switch (b) {
                        case 0:
                            final byte b3 = 0;
                            final h3a h3aVar = this.b;
                            final int[] iArr = r2;
                            pm.h3(new Runnable() { // from class: g3a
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
                                    bvb bvbVar2 = bvbVar;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr2 = iArr;
                                    h3a h3aVar2 = h3aVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = h3aVar2.r;
                                            i0d i0dVar2 = h3aVar2.b;
                                            int i3 = h3aVar2.d;
                                            ArrayList arrayList2 = h3aVar2.i;
                                            if (iArr2[0] != h3aVar2.o) {
                                                xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " localId != reqId");
                                                break;
                                            } else {
                                                h3aVar2.e = false;
                                                h3aVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    otd otdVar = (otd) tLObject2;
                                                    rd7.w1(i3).o4(otdVar.users, false);
                                                    rd7.w1(i3).h4(otdVar.chats, false);
                                                    hg7.c0(i3).s1(otdVar.users, otdVar.chats, true, false);
                                                    if (h3aVar2.l) {
                                                        h3aVar2.l = false;
                                                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                            h3aVar2.p.add(Long.valueOf(pth.n(((t0d) arrayList2.get(i4)).peer_id)));
                                                        }
                                                        arrayList2.clear();
                                                        h3aVar2.h.clear();
                                                    }
                                                    arrayList2.addAll(otdVar.reactions);
                                                    if (otdVar.reactions.isEmpty()) {
                                                        h3aVar2.m = false;
                                                    } else {
                                                        h3aVar2.m = true;
                                                    }
                                                    String str5 = otdVar.next_offset;
                                                    h3aVar2.n = str5;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        h3aVar2.m = false;
                                                    }
                                                    if (i0dVar2.views == null) {
                                                        i0dVar2.views = new d1d();
                                                    }
                                                    int i5 = h3aVar2.a;
                                                    int i6 = otdVar.count;
                                                    boolean z4 = i5 != i6;
                                                    h3aVar2.a = i6;
                                                    if (z4) {
                                                        jq7.f(i3).k(jq7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                        h3aVar2.a = 0;
                                                    }
                                                    h3aVar2.m = false;
                                                }
                                                xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + h3aVar2.m);
                                                while (i2 < arrayList.size()) {
                                                    ((i3a) arrayList.get(i2)).c(h3aVar2);
                                                    i2++;
                                                }
                                                if (arrayList2.size() < 20 && h3aVar2.m) {
                                                    h3aVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList3 = h3aVar2.r;
                                            ArrayList arrayList4 = h3aVar2.h;
                                            int i7 = h3aVar2.d;
                                            i0d i0dVar3 = h3aVar2.b;
                                            ArrayList arrayList5 = h3aVar2.g;
                                            if (iArr2[0] != h3aVar2.o) {
                                                xc4.b("SelfStoryViewsPage " + i0dVar3.id + " localId != reqId");
                                                break;
                                            } else {
                                                h3aVar2.e = false;
                                                h3aVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    qtd qtdVar = (qtd) tLObject2;
                                                    xj6 xj6Var = rd7.w1(i7).S1().M;
                                                    if (qtdVar.views != null) {
                                                        int i8 = 0;
                                                        while (i8 < qtdVar.views.size()) {
                                                            x0d x0dVar = qtdVar.views.get(i8);
                                                            String str6 = str3;
                                                            String str7 = str4;
                                                            if (xj6Var.d(x0dVar.user_id)) {
                                                                xj6Var.k(x0dVar.user_id, Boolean.valueOf(x0dVar.blocked_my_stories_from));
                                                            }
                                                            i8++;
                                                            str3 = str6;
                                                            str4 = str7;
                                                        }
                                                    }
                                                    str = str3;
                                                    str2 = str4;
                                                    rd7.w1(i7).o4(qtdVar.users, false);
                                                    rd7.w1(i7).h4(qtdVar.chats, false);
                                                    hg7.c0(i7).s1(qtdVar.users, qtdVar.chats, true, false);
                                                    if (h3aVar2.l) {
                                                        h3aVar2.l = false;
                                                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                            h3aVar2.p.add(Long.valueOf(((x0d) arrayList5.get(i9)).user_id));
                                                        }
                                                        arrayList5.clear();
                                                        arrayList4.clear();
                                                    }
                                                    boolean z5 = h3aVar2.q;
                                                    ArrayList<x0d> arrayList6 = qtdVar.views;
                                                    if (z5) {
                                                        arrayList4.addAll(arrayList6);
                                                        h3aVar2.a();
                                                    } else {
                                                        arrayList5.addAll(arrayList6);
                                                    }
                                                    if (qtdVar.views.isEmpty()) {
                                                        h3aVar2.m = false;
                                                    } else {
                                                        h3aVar2.m = true;
                                                    }
                                                    String str8 = qtdVar.next_offset;
                                                    h3aVar2.n = str8;
                                                    if (TextUtils.isEmpty(str8)) {
                                                        h3aVar2.m = false;
                                                    }
                                                    c1d c1dVar = i0dVar3.views;
                                                    if (c1dVar == null) {
                                                        c1dVar = new d1d();
                                                        i0dVar3.views = c1dVar;
                                                    }
                                                    if (qtdVar.count > c1dVar.views_count) {
                                                        c1dVar.recent_viewers.clear();
                                                        int i10 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, qtdVar.users.size());
                                                            c1d c1dVar2 = i0dVar3.views;
                                                            if (i10 < min) {
                                                                i10 = zlg.f(i10, 1, qtdVar.users.get(i10).id, c1dVar2.recent_viewers);
                                                            } else {
                                                                c1dVar2.views_count = qtdVar.count;
                                                                c1dVar = c1dVar2;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    int i11 = c1dVar.reactions_count;
                                                    int i12 = qtdVar.reactions_count;
                                                    if (i11 != i12) {
                                                        c1dVar.reactions_count = i12;
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        jq7.f(i7).k(jq7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    str = " has next ";
                                                    str2 = " response  totalItems ";
                                                    if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                        h3aVar2.a = 0;
                                                    }
                                                    h3aVar2.m = false;
                                                }
                                                xc4.b("SelfStoryViewsPage " + i0dVar3.id + str2 + arrayList5.size() + str + h3aVar2.m);
                                                while (i2 < arrayList3.size()) {
                                                    ((i3a) arrayList3.get(i2)).c(h3aVar2);
                                                    i2++;
                                                }
                                                if (arrayList5.size() < 20 && h3aVar2.m) {
                                                    h3aVar2.c();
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
                            final h3a h3aVar2 = this.b;
                            final int[] iArr2 = r2;
                            pm.h3(new Runnable() { // from class: g3a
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
                                    bvb bvbVar2 = bvbVar;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr22 = iArr2;
                                    h3a h3aVar22 = h3aVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = h3aVar22.r;
                                            i0d i0dVar2 = h3aVar22.b;
                                            int i3 = h3aVar22.d;
                                            ArrayList arrayList2 = h3aVar22.i;
                                            if (iArr22[0] != h3aVar22.o) {
                                                xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " localId != reqId");
                                                break;
                                            } else {
                                                h3aVar22.e = false;
                                                h3aVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    otd otdVar = (otd) tLObject2;
                                                    rd7.w1(i3).o4(otdVar.users, false);
                                                    rd7.w1(i3).h4(otdVar.chats, false);
                                                    hg7.c0(i3).s1(otdVar.users, otdVar.chats, true, false);
                                                    if (h3aVar22.l) {
                                                        h3aVar22.l = false;
                                                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                            h3aVar22.p.add(Long.valueOf(pth.n(((t0d) arrayList2.get(i4)).peer_id)));
                                                        }
                                                        arrayList2.clear();
                                                        h3aVar22.h.clear();
                                                    }
                                                    arrayList2.addAll(otdVar.reactions);
                                                    if (otdVar.reactions.isEmpty()) {
                                                        h3aVar22.m = false;
                                                    } else {
                                                        h3aVar22.m = true;
                                                    }
                                                    String str5 = otdVar.next_offset;
                                                    h3aVar22.n = str5;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        h3aVar22.m = false;
                                                    }
                                                    if (i0dVar2.views == null) {
                                                        i0dVar2.views = new d1d();
                                                    }
                                                    int i5 = h3aVar22.a;
                                                    int i6 = otdVar.count;
                                                    boolean z4 = i5 != i6;
                                                    h3aVar22.a = i6;
                                                    if (z4) {
                                                        jq7.f(i3).k(jq7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                        h3aVar22.a = 0;
                                                    }
                                                    h3aVar22.m = false;
                                                }
                                                xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + h3aVar22.m);
                                                while (i2 < arrayList.size()) {
                                                    ((i3a) arrayList.get(i2)).c(h3aVar22);
                                                    i2++;
                                                }
                                                if (arrayList2.size() < 20 && h3aVar22.m) {
                                                    h3aVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList3 = h3aVar22.r;
                                            ArrayList arrayList4 = h3aVar22.h;
                                            int i7 = h3aVar22.d;
                                            i0d i0dVar3 = h3aVar22.b;
                                            ArrayList arrayList5 = h3aVar22.g;
                                            if (iArr22[0] != h3aVar22.o) {
                                                xc4.b("SelfStoryViewsPage " + i0dVar3.id + " localId != reqId");
                                                break;
                                            } else {
                                                h3aVar22.e = false;
                                                h3aVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    qtd qtdVar = (qtd) tLObject2;
                                                    xj6 xj6Var = rd7.w1(i7).S1().M;
                                                    if (qtdVar.views != null) {
                                                        int i8 = 0;
                                                        while (i8 < qtdVar.views.size()) {
                                                            x0d x0dVar = qtdVar.views.get(i8);
                                                            String str6 = str3;
                                                            String str7 = str4;
                                                            if (xj6Var.d(x0dVar.user_id)) {
                                                                xj6Var.k(x0dVar.user_id, Boolean.valueOf(x0dVar.blocked_my_stories_from));
                                                            }
                                                            i8++;
                                                            str3 = str6;
                                                            str4 = str7;
                                                        }
                                                    }
                                                    str = str3;
                                                    str2 = str4;
                                                    rd7.w1(i7).o4(qtdVar.users, false);
                                                    rd7.w1(i7).h4(qtdVar.chats, false);
                                                    hg7.c0(i7).s1(qtdVar.users, qtdVar.chats, true, false);
                                                    if (h3aVar22.l) {
                                                        h3aVar22.l = false;
                                                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                            h3aVar22.p.add(Long.valueOf(((x0d) arrayList5.get(i9)).user_id));
                                                        }
                                                        arrayList5.clear();
                                                        arrayList4.clear();
                                                    }
                                                    boolean z5 = h3aVar22.q;
                                                    ArrayList<x0d> arrayList6 = qtdVar.views;
                                                    if (z5) {
                                                        arrayList4.addAll(arrayList6);
                                                        h3aVar22.a();
                                                    } else {
                                                        arrayList5.addAll(arrayList6);
                                                    }
                                                    if (qtdVar.views.isEmpty()) {
                                                        h3aVar22.m = false;
                                                    } else {
                                                        h3aVar22.m = true;
                                                    }
                                                    String str8 = qtdVar.next_offset;
                                                    h3aVar22.n = str8;
                                                    if (TextUtils.isEmpty(str8)) {
                                                        h3aVar22.m = false;
                                                    }
                                                    c1d c1dVar = i0dVar3.views;
                                                    if (c1dVar == null) {
                                                        c1dVar = new d1d();
                                                        i0dVar3.views = c1dVar;
                                                    }
                                                    if (qtdVar.count > c1dVar.views_count) {
                                                        c1dVar.recent_viewers.clear();
                                                        int i10 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, qtdVar.users.size());
                                                            c1d c1dVar2 = i0dVar3.views;
                                                            if (i10 < min) {
                                                                i10 = zlg.f(i10, 1, qtdVar.users.get(i10).id, c1dVar2.recent_viewers);
                                                            } else {
                                                                c1dVar2.views_count = qtdVar.count;
                                                                c1dVar = c1dVar2;
                                                                z2 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    int i11 = c1dVar.reactions_count;
                                                    int i12 = qtdVar.reactions_count;
                                                    if (i11 != i12) {
                                                        c1dVar.reactions_count = i12;
                                                        z3 = true;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (z3) {
                                                        jq7.f(i7).k(jq7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    str = " has next ";
                                                    str2 = " response  totalItems ";
                                                    if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                        h3aVar22.a = 0;
                                                    }
                                                    h3aVar22.m = false;
                                                }
                                                xc4.b("SelfStoryViewsPage " + i0dVar3.id + str2 + arrayList5.size() + str + h3aVar22.m);
                                                while (i2 < arrayList3.size()) {
                                                    ((i3a) arrayList3.get(i2)).c(h3aVar22);
                                                    i2++;
                                                }
                                                if (arrayList5.size() < 20 && h3aVar22.m) {
                                                    h3aVar22.c();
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
        wme wmeVar = new wme();
        wmeVar.id = i0dVar.id;
        wmeVar.peer = rd7.w1(i).n1(j);
        if (this.q) {
            wmeVar.just_contacts = false;
            wmeVar.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(x2aVar.c)) {
                wmeVar.q = x2aVar.c;
            }
            wmeVar.just_contacts = x2aVar.b;
            wmeVar.reactions_first = x2aVar.a;
        }
        wmeVar.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        wmeVar.offset = str;
        if (str == null) {
            wmeVar.offset = "";
        }
        this.e = true;
        xc4.b("SelfStoryViewsPage load next " + i0dVar.id + " " + this.l + " offset=" + wmeVar.offset + " q" + wmeVar.q + " " + wmeVar.just_contacts + " " + wmeVar.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(wmeVar, new RequestDelegate(this) { // from class: f3a
            public final /* synthetic */ h3a b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final bvb bvbVar) {
                switch (b2) {
                    case 0:
                        final byte b3 = 0;
                        final h3a h3aVar = this.b;
                        final int[] iArr2 = r2;
                        pm.h3(new Runnable() { // from class: g3a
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
                                bvb bvbVar2 = bvbVar;
                                TLObject tLObject2 = tLObject;
                                int[] iArr22 = iArr2;
                                h3a h3aVar22 = h3aVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = h3aVar22.r;
                                        i0d i0dVar2 = h3aVar22.b;
                                        int i3 = h3aVar22.d;
                                        ArrayList arrayList2 = h3aVar22.i;
                                        if (iArr22[0] != h3aVar22.o) {
                                            xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " localId != reqId");
                                            break;
                                        } else {
                                            h3aVar22.e = false;
                                            h3aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                otd otdVar = (otd) tLObject2;
                                                rd7.w1(i3).o4(otdVar.users, false);
                                                rd7.w1(i3).h4(otdVar.chats, false);
                                                hg7.c0(i3).s1(otdVar.users, otdVar.chats, true, false);
                                                if (h3aVar22.l) {
                                                    h3aVar22.l = false;
                                                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                        h3aVar22.p.add(Long.valueOf(pth.n(((t0d) arrayList2.get(i4)).peer_id)));
                                                    }
                                                    arrayList2.clear();
                                                    h3aVar22.h.clear();
                                                }
                                                arrayList2.addAll(otdVar.reactions);
                                                if (otdVar.reactions.isEmpty()) {
                                                    h3aVar22.m = false;
                                                } else {
                                                    h3aVar22.m = true;
                                                }
                                                String str5 = otdVar.next_offset;
                                                h3aVar22.n = str5;
                                                if (TextUtils.isEmpty(str5)) {
                                                    h3aVar22.m = false;
                                                }
                                                if (i0dVar2.views == null) {
                                                    i0dVar2.views = new d1d();
                                                }
                                                int i5 = h3aVar22.a;
                                                int i6 = otdVar.count;
                                                boolean z4 = i5 != i6;
                                                h3aVar22.a = i6;
                                                if (z4) {
                                                    jq7.f(i3).k(jq7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                    h3aVar22.a = 0;
                                                }
                                                h3aVar22.m = false;
                                            }
                                            xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + h3aVar22.m);
                                            while (i2 < arrayList.size()) {
                                                ((i3a) arrayList.get(i2)).c(h3aVar22);
                                                i2++;
                                            }
                                            if (arrayList2.size() < 20 && h3aVar22.m) {
                                                h3aVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = h3aVar22.r;
                                        ArrayList arrayList4 = h3aVar22.h;
                                        int i7 = h3aVar22.d;
                                        i0d i0dVar3 = h3aVar22.b;
                                        ArrayList arrayList5 = h3aVar22.g;
                                        if (iArr22[0] != h3aVar22.o) {
                                            xc4.b("SelfStoryViewsPage " + i0dVar3.id + " localId != reqId");
                                            break;
                                        } else {
                                            h3aVar22.e = false;
                                            h3aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                qtd qtdVar = (qtd) tLObject2;
                                                xj6 xj6Var = rd7.w1(i7).S1().M;
                                                if (qtdVar.views != null) {
                                                    int i8 = 0;
                                                    while (i8 < qtdVar.views.size()) {
                                                        x0d x0dVar = qtdVar.views.get(i8);
                                                        String str6 = str3;
                                                        String str7 = str4;
                                                        if (xj6Var.d(x0dVar.user_id)) {
                                                            xj6Var.k(x0dVar.user_id, Boolean.valueOf(x0dVar.blocked_my_stories_from));
                                                        }
                                                        i8++;
                                                        str3 = str6;
                                                        str4 = str7;
                                                    }
                                                }
                                                str2 = str3;
                                                str22 = str4;
                                                rd7.w1(i7).o4(qtdVar.users, false);
                                                rd7.w1(i7).h4(qtdVar.chats, false);
                                                hg7.c0(i7).s1(qtdVar.users, qtdVar.chats, true, false);
                                                if (h3aVar22.l) {
                                                    h3aVar22.l = false;
                                                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                        h3aVar22.p.add(Long.valueOf(((x0d) arrayList5.get(i9)).user_id));
                                                    }
                                                    arrayList5.clear();
                                                    arrayList4.clear();
                                                }
                                                boolean z5 = h3aVar22.q;
                                                ArrayList<x0d> arrayList6 = qtdVar.views;
                                                if (z5) {
                                                    arrayList4.addAll(arrayList6);
                                                    h3aVar22.a();
                                                } else {
                                                    arrayList5.addAll(arrayList6);
                                                }
                                                if (qtdVar.views.isEmpty()) {
                                                    h3aVar22.m = false;
                                                } else {
                                                    h3aVar22.m = true;
                                                }
                                                String str8 = qtdVar.next_offset;
                                                h3aVar22.n = str8;
                                                if (TextUtils.isEmpty(str8)) {
                                                    h3aVar22.m = false;
                                                }
                                                c1d c1dVar = i0dVar3.views;
                                                if (c1dVar == null) {
                                                    c1dVar = new d1d();
                                                    i0dVar3.views = c1dVar;
                                                }
                                                if (qtdVar.count > c1dVar.views_count) {
                                                    c1dVar.recent_viewers.clear();
                                                    int i10 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, qtdVar.users.size());
                                                        c1d c1dVar2 = i0dVar3.views;
                                                        if (i10 < min) {
                                                            i10 = zlg.f(i10, 1, qtdVar.users.get(i10).id, c1dVar2.recent_viewers);
                                                        } else {
                                                            c1dVar2.views_count = qtdVar.count;
                                                            c1dVar = c1dVar2;
                                                            z2 = true;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                int i11 = c1dVar.reactions_count;
                                                int i12 = qtdVar.reactions_count;
                                                if (i11 != i12) {
                                                    c1dVar.reactions_count = i12;
                                                    z3 = true;
                                                } else {
                                                    z3 = z2;
                                                }
                                                if (z3) {
                                                    jq7.f(i7).k(jq7.E5, new Object[0]);
                                                }
                                            } else {
                                                str2 = " has next ";
                                                str22 = " response  totalItems ";
                                                if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                    h3aVar22.a = 0;
                                                }
                                                h3aVar22.m = false;
                                            }
                                            xc4.b("SelfStoryViewsPage " + i0dVar3.id + str22 + arrayList5.size() + str2 + h3aVar22.m);
                                            while (i2 < arrayList3.size()) {
                                                ((i3a) arrayList3.get(i2)).c(h3aVar22);
                                                i2++;
                                            }
                                            if (arrayList5.size() < 20 && h3aVar22.m) {
                                                h3aVar22.c();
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
                        final h3a h3aVar2 = this.b;
                        final int[] iArr22 = r2;
                        pm.h3(new Runnable() { // from class: g3a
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
                                bvb bvbVar2 = bvbVar;
                                TLObject tLObject2 = tLObject;
                                int[] iArr222 = iArr22;
                                h3a h3aVar22 = h3aVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = h3aVar22.r;
                                        i0d i0dVar2 = h3aVar22.b;
                                        int i3 = h3aVar22.d;
                                        ArrayList arrayList2 = h3aVar22.i;
                                        if (iArr222[0] != h3aVar22.o) {
                                            xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " localId != reqId");
                                            break;
                                        } else {
                                            h3aVar22.e = false;
                                            h3aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                otd otdVar = (otd) tLObject2;
                                                rd7.w1(i3).o4(otdVar.users, false);
                                                rd7.w1(i3).h4(otdVar.chats, false);
                                                hg7.c0(i3).s1(otdVar.users, otdVar.chats, true, false);
                                                if (h3aVar22.l) {
                                                    h3aVar22.l = false;
                                                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                                        h3aVar22.p.add(Long.valueOf(pth.n(((t0d) arrayList2.get(i4)).peer_id)));
                                                    }
                                                    arrayList2.clear();
                                                    h3aVar22.h.clear();
                                                }
                                                arrayList2.addAll(otdVar.reactions);
                                                if (otdVar.reactions.isEmpty()) {
                                                    h3aVar22.m = false;
                                                } else {
                                                    h3aVar22.m = true;
                                                }
                                                String str5 = otdVar.next_offset;
                                                h3aVar22.n = str5;
                                                if (TextUtils.isEmpty(str5)) {
                                                    h3aVar22.m = false;
                                                }
                                                if (i0dVar2.views == null) {
                                                    i0dVar2.views = new d1d();
                                                }
                                                int i5 = h3aVar22.a;
                                                int i6 = otdVar.count;
                                                boolean z4 = i5 != i6;
                                                h3aVar22.a = i6;
                                                if (z4) {
                                                    jq7.f(i3).k(jq7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                    h3aVar22.a = 0;
                                                }
                                                h3aVar22.m = false;
                                            }
                                            xc4.b("SelfStoryViewsPage reactions " + i0dVar2.id + " response  totalItems " + arrayList2.size() + " has next " + h3aVar22.m);
                                            while (i2 < arrayList.size()) {
                                                ((i3a) arrayList.get(i2)).c(h3aVar22);
                                                i2++;
                                            }
                                            if (arrayList2.size() < 20 && h3aVar22.m) {
                                                h3aVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = h3aVar22.r;
                                        ArrayList arrayList4 = h3aVar22.h;
                                        int i7 = h3aVar22.d;
                                        i0d i0dVar3 = h3aVar22.b;
                                        ArrayList arrayList5 = h3aVar22.g;
                                        if (iArr222[0] != h3aVar22.o) {
                                            xc4.b("SelfStoryViewsPage " + i0dVar3.id + " localId != reqId");
                                            break;
                                        } else {
                                            h3aVar22.e = false;
                                            h3aVar22.o = -1;
                                            if (tLObject2 != null) {
                                                qtd qtdVar = (qtd) tLObject2;
                                                xj6 xj6Var = rd7.w1(i7).S1().M;
                                                if (qtdVar.views != null) {
                                                    int i8 = 0;
                                                    while (i8 < qtdVar.views.size()) {
                                                        x0d x0dVar = qtdVar.views.get(i8);
                                                        String str6 = str3;
                                                        String str7 = str4;
                                                        if (xj6Var.d(x0dVar.user_id)) {
                                                            xj6Var.k(x0dVar.user_id, Boolean.valueOf(x0dVar.blocked_my_stories_from));
                                                        }
                                                        i8++;
                                                        str3 = str6;
                                                        str4 = str7;
                                                    }
                                                }
                                                str2 = str3;
                                                str22 = str4;
                                                rd7.w1(i7).o4(qtdVar.users, false);
                                                rd7.w1(i7).h4(qtdVar.chats, false);
                                                hg7.c0(i7).s1(qtdVar.users, qtdVar.chats, true, false);
                                                if (h3aVar22.l) {
                                                    h3aVar22.l = false;
                                                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                                                        h3aVar22.p.add(Long.valueOf(((x0d) arrayList5.get(i9)).user_id));
                                                    }
                                                    arrayList5.clear();
                                                    arrayList4.clear();
                                                }
                                                boolean z5 = h3aVar22.q;
                                                ArrayList<x0d> arrayList6 = qtdVar.views;
                                                if (z5) {
                                                    arrayList4.addAll(arrayList6);
                                                    h3aVar22.a();
                                                } else {
                                                    arrayList5.addAll(arrayList6);
                                                }
                                                if (qtdVar.views.isEmpty()) {
                                                    h3aVar22.m = false;
                                                } else {
                                                    h3aVar22.m = true;
                                                }
                                                String str8 = qtdVar.next_offset;
                                                h3aVar22.n = str8;
                                                if (TextUtils.isEmpty(str8)) {
                                                    h3aVar22.m = false;
                                                }
                                                c1d c1dVar = i0dVar3.views;
                                                if (c1dVar == null) {
                                                    c1dVar = new d1d();
                                                    i0dVar3.views = c1dVar;
                                                }
                                                if (qtdVar.count > c1dVar.views_count) {
                                                    c1dVar.recent_viewers.clear();
                                                    int i10 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, qtdVar.users.size());
                                                        c1d c1dVar2 = i0dVar3.views;
                                                        if (i10 < min) {
                                                            i10 = zlg.f(i10, 1, qtdVar.users.get(i10).id, c1dVar2.recent_viewers);
                                                        } else {
                                                            c1dVar2.views_count = qtdVar.count;
                                                            c1dVar = c1dVar2;
                                                            z2 = true;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                int i11 = c1dVar.reactions_count;
                                                int i12 = qtdVar.reactions_count;
                                                if (i11 != i12) {
                                                    c1dVar.reactions_count = i12;
                                                    z3 = true;
                                                } else {
                                                    z3 = z2;
                                                }
                                                if (z3) {
                                                    jq7.f(i7).k(jq7.E5, new Object[0]);
                                                }
                                            } else {
                                                str2 = " has next ";
                                                str22 = " response  totalItems ";
                                                if (bvbVar2 != null && "MSG_ID_INVALID".equals(bvbVar2.text)) {
                                                    h3aVar22.a = 0;
                                                }
                                                h3aVar22.m = false;
                                            }
                                            xc4.b("SelfStoryViewsPage " + i0dVar3.id + str22 + arrayList5.size() + str2 + h3aVar22.m);
                                            while (i2 < arrayList3.size()) {
                                                ((i3a) arrayList3.get(i2)).c(h3aVar22);
                                                i2++;
                                            }
                                            if (arrayList5.size() < 20 && h3aVar22.m) {
                                                h3aVar22.c();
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

    public final void e(x2a x2aVar, boolean z, boolean z2) {
        x2a x2aVar2 = new x2a();
        x2aVar2.a = x2aVar.a;
        x2aVar2.b = x2aVar.b;
        x2aVar2.c = x2aVar.c;
        int i = 0;
        if (!z) {
            x2aVar2.b = false;
        }
        if (!z2) {
            x2aVar2.a = true;
        }
        x2a x2aVar3 = this.s;
        if (x2aVar3.equals(x2aVar2)) {
            return;
        }
        x2aVar3.a = x2aVar2.a;
        x2aVar3.b = x2aVar2.b;
        x2aVar3.c = x2aVar2.c;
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
            ((i3a) arrayList.get(i)).c(this);
            i++;
        }
    }
}
