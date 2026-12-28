// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bca {
    public int a;
    public final TL_stories.StoryItem b;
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
    public final qba s = new qba();

    public bca(int i, long j, TL_stories.StoryItem storyItem) {
        dsc dscVar;
        this.d = i;
        this.b = storyItem;
        this.f = j < 0;
        this.c = j;
        dsc dscVar2 = storyItem.views;
        int i2 = dscVar2 == null ? 0 : dscVar2.views_count;
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        boolean z = teb.v(storyItem) && !b6f.h(i).p();
        this.j = z;
        if (z && (dscVar = storyItem.views) != null && dscVar.reactions_count > 0) {
            this.j = false;
            this.k = true;
            z = false;
        }
        if (z) {
            return;
        }
        this.l = true;
        if (storyItem.views != null) {
            for (int i3 = 0; i3 < storyItem.views.recent_viewers.size(); i3++) {
                Long l = storyItem.views.recent_viewers.get(i3);
                long longValue = l.longValue();
                if (gj7.w1(i).b2(l) != null) {
                    asc ascVar = new asc();
                    ascVar.user_id = longValue;
                    ascVar.date = 0;
                    this.g.add(ascVar);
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
        qba qbaVar = this.s;
        boolean z = qbaVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(qbaVar.c)) {
            if (TextUtils.isEmpty(qbaVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = qbaVar.c.trim().toLowerCase();
                str2 = ki6.D0().S0(str, true, false);
                str4 = h50.i(" ", str);
                str3 = h50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                qzc b2 = gj7.w1(this.d).b2(Long.valueOf(((zrc) arrayList2.get(i)).user_id));
                boolean z2 = !qbaVar.b || (b2 != null && b2.contact);
                if (z2 && str != null) {
                    String lowerCase = hx2.m(0, b2.first_name, b2.last_name).toLowerCase();
                    String p = n6f.p(b2);
                    String N3 = nm.N3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                        z2 = false;
                    }
                }
                if (z2) {
                    arrayList.add((zrc) arrayList2.get(i));
                }
            }
        } else {
            arrayList.addAll(arrayList2);
        }
        if (qbaVar.a) {
            return;
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 13)));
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
        TL_stories.StoryItem storyItem = this.b;
        qba qbaVar = this.s;
        final byte b2 = 1;
        if (z) {
            pae paeVar = new pae();
            paeVar.forwards_first = qbaVar.a;
            paeVar.id = storyItem.id;
            paeVar.peer = gj7.w1(i).n1(j);
            paeVar.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            paeVar.offset = this.n;
            this.e = true;
            tg4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + paeVar.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(paeVar, new RequestDelegate(this) { // from class: zba
                public final /* synthetic */ bca b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b3 = 1;
                            final bca bcaVar = this.b;
                            final int[] iArr = r2;
                            nm.h3(new Runnable() { // from class: aca
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2;
                                    TL_stories.StoryItem storyItem2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    byte b4 = b3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr2 = iArr;
                                    bca bcaVar2 = bcaVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = bcaVar2.r;
                                            ArrayList arrayList2 = bcaVar2.h;
                                            int i3 = bcaVar2.d;
                                            TL_stories.StoryItem storyItem3 = bcaVar2.b;
                                            ArrayList arrayList3 = bcaVar2.g;
                                            if (iArr2[0] != bcaVar2.o) {
                                                tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                bcaVar2.e = false;
                                                bcaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    xhd xhdVar = (xhd) tLObject2;
                                                    xo6 xo6Var = gj7.w1(i3).S1().M;
                                                    if (xhdVar.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < xhdVar.views.size()) {
                                                            zrc zrcVar = xhdVar.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (xo6Var.d(zrcVar.user_id)) {
                                                                xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    gj7.w1(i3).q4(xhdVar.users, false);
                                                    gj7.w1(i3).j4(xhdVar.chats, false);
                                                    xl7.b0(i3).r1(xhdVar.users, xhdVar.chats, true, false);
                                                    if (bcaVar2.l) {
                                                        bcaVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            bcaVar2.p.add(Long.valueOf(((zrc) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = bcaVar2.q;
                                                    ArrayList<zrc> arrayList4 = xhdVar.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        bcaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (xhdVar.views.isEmpty()) {
                                                        z2 = false;
                                                        bcaVar2.m = false;
                                                    } else {
                                                        bcaVar2.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = xhdVar.next_offset;
                                                    bcaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        bcaVar2.m = z2;
                                                    }
                                                    dsc dscVar = storyItem2.views;
                                                    if (dscVar == null) {
                                                        dscVar = new esc();
                                                        storyItem2.views = dscVar;
                                                    }
                                                    if (xhdVar.count > dscVar.views_count) {
                                                        dscVar.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, xhdVar.users.size());
                                                            dsc dscVar2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = fhg.f(i6, 1, xhdVar.users.get(i6).id, dscVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                dscVar2.views_count = xhdVar.count;
                                                                dscVar = dscVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = dscVar.reactions_count;
                                                    int i8 = xhdVar.reactions_count;
                                                    if (i7 != i8) {
                                                        dscVar.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        yv7.f(i3).k(yv7.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar2.a = 0;
                                                    }
                                                    bcaVar2.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar2.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((cca) arrayList.get(i9)).c(bcaVar2);
                                                }
                                                if (arrayList3.size() < 20 && bcaVar2.m) {
                                                    bcaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = bcaVar2.r;
                                            TL_stories.StoryItem storyItem5 = bcaVar2.b;
                                            int i10 = bcaVar2.d;
                                            ArrayList arrayList6 = bcaVar2.i;
                                            if (iArr2[0] != bcaVar2.o) {
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                bcaVar2.e = false;
                                                bcaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    vhd vhdVar = (vhd) tLObject2;
                                                    gj7.w1(i10).q4(vhdVar.users, false);
                                                    gj7.w1(i10).j4(vhdVar.chats, false);
                                                    xl7.b0(i10).r1(vhdVar.users, vhdVar.chats, true, false);
                                                    if (bcaVar2.l) {
                                                        bcaVar2.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            bcaVar2.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        bcaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(vhdVar.reactions);
                                                    if (vhdVar.reactions.isEmpty()) {
                                                        bcaVar2.m = false;
                                                    } else {
                                                        bcaVar2.m = true;
                                                    }
                                                    String str2 = vhdVar.next_offset;
                                                    bcaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        bcaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new esc();
                                                    }
                                                    int i12 = bcaVar2.a;
                                                    int i13 = vhdVar.count;
                                                    boolean z6 = i12 != i13;
                                                    bcaVar2.a = i13;
                                                    if (z6) {
                                                        yv7.f(i10).k(yv7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar2.a = 0;
                                                    }
                                                    bcaVar2.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar2.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((cca) arrayList5.get(i14)).c(bcaVar2);
                                                }
                                                if (arrayList6.size() < 20 && bcaVar2.m) {
                                                    bcaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final bca bcaVar2 = this.b;
                            final int[] iArr2 = r2;
                            nm.h3(new Runnable() { // from class: aca
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2;
                                    TL_stories.StoryItem storyItem2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    byte b42 = b4;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr22 = iArr2;
                                    bca bcaVar22 = bcaVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = bcaVar22.r;
                                            ArrayList arrayList2 = bcaVar22.h;
                                            int i3 = bcaVar22.d;
                                            TL_stories.StoryItem storyItem3 = bcaVar22.b;
                                            ArrayList arrayList3 = bcaVar22.g;
                                            if (iArr22[0] != bcaVar22.o) {
                                                tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                bcaVar22.e = false;
                                                bcaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    xhd xhdVar = (xhd) tLObject2;
                                                    xo6 xo6Var = gj7.w1(i3).S1().M;
                                                    if (xhdVar.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < xhdVar.views.size()) {
                                                            zrc zrcVar = xhdVar.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (xo6Var.d(zrcVar.user_id)) {
                                                                xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    gj7.w1(i3).q4(xhdVar.users, false);
                                                    gj7.w1(i3).j4(xhdVar.chats, false);
                                                    xl7.b0(i3).r1(xhdVar.users, xhdVar.chats, true, false);
                                                    if (bcaVar22.l) {
                                                        bcaVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            bcaVar22.p.add(Long.valueOf(((zrc) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = bcaVar22.q;
                                                    ArrayList<zrc> arrayList4 = xhdVar.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        bcaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (xhdVar.views.isEmpty()) {
                                                        z2 = false;
                                                        bcaVar22.m = false;
                                                    } else {
                                                        bcaVar22.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = xhdVar.next_offset;
                                                    bcaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        bcaVar22.m = z2;
                                                    }
                                                    dsc dscVar = storyItem2.views;
                                                    if (dscVar == null) {
                                                        dscVar = new esc();
                                                        storyItem2.views = dscVar;
                                                    }
                                                    if (xhdVar.count > dscVar.views_count) {
                                                        dscVar.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, xhdVar.users.size());
                                                            dsc dscVar2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = fhg.f(i6, 1, xhdVar.users.get(i6).id, dscVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                dscVar2.views_count = xhdVar.count;
                                                                dscVar = dscVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = dscVar.reactions_count;
                                                    int i8 = xhdVar.reactions_count;
                                                    if (i7 != i8) {
                                                        dscVar.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        yv7.f(i3).k(yv7.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar22.a = 0;
                                                    }
                                                    bcaVar22.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar22.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((cca) arrayList.get(i9)).c(bcaVar22);
                                                }
                                                if (arrayList3.size() < 20 && bcaVar22.m) {
                                                    bcaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = bcaVar22.r;
                                            TL_stories.StoryItem storyItem5 = bcaVar22.b;
                                            int i10 = bcaVar22.d;
                                            ArrayList arrayList6 = bcaVar22.i;
                                            if (iArr22[0] != bcaVar22.o) {
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                bcaVar22.e = false;
                                                bcaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    vhd vhdVar = (vhd) tLObject2;
                                                    gj7.w1(i10).q4(vhdVar.users, false);
                                                    gj7.w1(i10).j4(vhdVar.chats, false);
                                                    xl7.b0(i10).r1(vhdVar.users, vhdVar.chats, true, false);
                                                    if (bcaVar22.l) {
                                                        bcaVar22.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            bcaVar22.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        bcaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(vhdVar.reactions);
                                                    if (vhdVar.reactions.isEmpty()) {
                                                        bcaVar22.m = false;
                                                    } else {
                                                        bcaVar22.m = true;
                                                    }
                                                    String str2 = vhdVar.next_offset;
                                                    bcaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        bcaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new esc();
                                                    }
                                                    int i12 = bcaVar22.a;
                                                    int i13 = vhdVar.count;
                                                    boolean z6 = i12 != i13;
                                                    bcaVar22.a = i13;
                                                    if (z6) {
                                                        yv7.f(i10).k(yv7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        bcaVar22.a = 0;
                                                    }
                                                    bcaVar22.m = false;
                                                }
                                                tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar22.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((cca) arrayList5.get(i14)).c(bcaVar22);
                                                }
                                                if (arrayList6.size() < 20 && bcaVar22.m) {
                                                    bcaVar22.c();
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
        qae qaeVar = new qae();
        qaeVar.id = storyItem.id;
        qaeVar.peer = gj7.w1(i).n1(j);
        if (this.q) {
            qaeVar.just_contacts = false;
            qaeVar.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(qbaVar.c)) {
                qaeVar.q = qbaVar.c;
            }
            qaeVar.just_contacts = qbaVar.b;
            qaeVar.reactions_first = qbaVar.a;
        }
        qaeVar.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        qaeVar.offset = str;
        if (str == null) {
            qaeVar.offset = "";
        }
        this.e = true;
        tg4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + qaeVar.offset + " q" + qaeVar.q + " " + qaeVar.just_contacts + " " + qaeVar.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(qaeVar, new RequestDelegate(this) { // from class: zba
            public final /* synthetic */ bca b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        final bca bcaVar = this.b;
                        final int[] iArr2 = r2;
                        nm.h3(new Runnable() { // from class: aca
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2;
                                TL_stories.StoryItem storyItem2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                byte b42 = b3;
                                TLRPC.TL_error tL_error2 = tL_error;
                                TLObject tLObject2 = tLObject;
                                int[] iArr22 = iArr2;
                                bca bcaVar22 = bcaVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = bcaVar22.r;
                                        ArrayList arrayList2 = bcaVar22.h;
                                        int i3 = bcaVar22.d;
                                        TL_stories.StoryItem storyItem3 = bcaVar22.b;
                                        ArrayList arrayList3 = bcaVar22.g;
                                        if (iArr22[0] != bcaVar22.o) {
                                            tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                xhd xhdVar = (xhd) tLObject2;
                                                xo6 xo6Var = gj7.w1(i3).S1().M;
                                                if (xhdVar.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < xhdVar.views.size()) {
                                                        zrc zrcVar = xhdVar.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (xo6Var.d(zrcVar.user_id)) {
                                                            xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                gj7.w1(i3).q4(xhdVar.users, false);
                                                gj7.w1(i3).j4(xhdVar.chats, false);
                                                xl7.b0(i3).r1(xhdVar.users, xhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        bcaVar22.p.add(Long.valueOf(((zrc) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = bcaVar22.q;
                                                ArrayList<zrc> arrayList4 = xhdVar.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    bcaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (xhdVar.views.isEmpty()) {
                                                    z2 = false;
                                                    bcaVar22.m = false;
                                                } else {
                                                    bcaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = xhdVar.next_offset;
                                                bcaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    bcaVar22.m = z2;
                                                }
                                                dsc dscVar = storyItem2.views;
                                                if (dscVar == null) {
                                                    dscVar = new esc();
                                                    storyItem2.views = dscVar;
                                                }
                                                if (xhdVar.count > dscVar.views_count) {
                                                    dscVar.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, xhdVar.users.size());
                                                        dsc dscVar2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = fhg.f(i6, 1, xhdVar.users.get(i6).id, dscVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            dscVar2.views_count = xhdVar.count;
                                                            dscVar = dscVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = dscVar.reactions_count;
                                                int i8 = xhdVar.reactions_count;
                                                if (i7 != i8) {
                                                    dscVar.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    yv7.f(i3).k(yv7.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((cca) arrayList.get(i9)).c(bcaVar22);
                                            }
                                            if (arrayList3.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = bcaVar22.r;
                                        TL_stories.StoryItem storyItem5 = bcaVar22.b;
                                        int i10 = bcaVar22.d;
                                        ArrayList arrayList6 = bcaVar22.i;
                                        if (iArr22[0] != bcaVar22.o) {
                                            tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                vhd vhdVar = (vhd) tLObject2;
                                                gj7.w1(i10).q4(vhdVar.users, false);
                                                gj7.w1(i10).j4(vhdVar.chats, false);
                                                xl7.b0(i10).r1(vhdVar.users, vhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        bcaVar22.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    bcaVar22.h.clear();
                                                }
                                                arrayList6.addAll(vhdVar.reactions);
                                                if (vhdVar.reactions.isEmpty()) {
                                                    bcaVar22.m = false;
                                                } else {
                                                    bcaVar22.m = true;
                                                }
                                                String str22 = vhdVar.next_offset;
                                                bcaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    bcaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new esc();
                                                }
                                                int i12 = bcaVar22.a;
                                                int i13 = vhdVar.count;
                                                boolean z6 = i12 != i13;
                                                bcaVar22.a = i13;
                                                if (z6) {
                                                    yv7.f(i10).k(yv7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((cca) arrayList5.get(i14)).c(bcaVar22);
                                            }
                                            if (arrayList6.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b4 = 0;
                        final bca bcaVar2 = this.b;
                        final int[] iArr22 = r2;
                        nm.h3(new Runnable() { // from class: aca
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2;
                                TL_stories.StoryItem storyItem2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                byte b42 = b4;
                                TLRPC.TL_error tL_error2 = tL_error;
                                TLObject tLObject2 = tLObject;
                                int[] iArr222 = iArr22;
                                bca bcaVar22 = bcaVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = bcaVar22.r;
                                        ArrayList arrayList2 = bcaVar22.h;
                                        int i3 = bcaVar22.d;
                                        TL_stories.StoryItem storyItem3 = bcaVar22.b;
                                        ArrayList arrayList3 = bcaVar22.g;
                                        if (iArr222[0] != bcaVar22.o) {
                                            tg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                xhd xhdVar = (xhd) tLObject2;
                                                xo6 xo6Var = gj7.w1(i3).S1().M;
                                                if (xhdVar.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < xhdVar.views.size()) {
                                                        zrc zrcVar = xhdVar.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (xo6Var.d(zrcVar.user_id)) {
                                                            xo6Var.k(zrcVar.user_id, Boolean.valueOf(zrcVar.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                gj7.w1(i3).q4(xhdVar.users, false);
                                                gj7.w1(i3).j4(xhdVar.chats, false);
                                                xl7.b0(i3).r1(xhdVar.users, xhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        bcaVar22.p.add(Long.valueOf(((zrc) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = bcaVar22.q;
                                                ArrayList<zrc> arrayList4 = xhdVar.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    bcaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (xhdVar.views.isEmpty()) {
                                                    z2 = false;
                                                    bcaVar22.m = false;
                                                } else {
                                                    bcaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = xhdVar.next_offset;
                                                bcaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    bcaVar22.m = z2;
                                                }
                                                dsc dscVar = storyItem2.views;
                                                if (dscVar == null) {
                                                    dscVar = new esc();
                                                    storyItem2.views = dscVar;
                                                }
                                                if (xhdVar.count > dscVar.views_count) {
                                                    dscVar.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, xhdVar.users.size());
                                                        dsc dscVar2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = fhg.f(i6, 1, xhdVar.users.get(i6).id, dscVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            dscVar2.views_count = xhdVar.count;
                                                            dscVar = dscVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = dscVar.reactions_count;
                                                int i8 = xhdVar.reactions_count;
                                                if (i7 != i8) {
                                                    dscVar.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    yv7.f(i3).k(yv7.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + bcaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((cca) arrayList.get(i9)).c(bcaVar22);
                                            }
                                            if (arrayList3.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = bcaVar22.r;
                                        TL_stories.StoryItem storyItem5 = bcaVar22.b;
                                        int i10 = bcaVar22.d;
                                        ArrayList arrayList6 = bcaVar22.i;
                                        if (iArr222[0] != bcaVar22.o) {
                                            tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            bcaVar22.e = false;
                                            bcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                vhd vhdVar = (vhd) tLObject2;
                                                gj7.w1(i10).q4(vhdVar.users, false);
                                                gj7.w1(i10).j4(vhdVar.chats, false);
                                                xl7.b0(i10).r1(vhdVar.users, vhdVar.chats, true, false);
                                                if (bcaVar22.l) {
                                                    bcaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        bcaVar22.p.add(Long.valueOf(fj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    bcaVar22.h.clear();
                                                }
                                                arrayList6.addAll(vhdVar.reactions);
                                                if (vhdVar.reactions.isEmpty()) {
                                                    bcaVar22.m = false;
                                                } else {
                                                    bcaVar22.m = true;
                                                }
                                                String str22 = vhdVar.next_offset;
                                                bcaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    bcaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new esc();
                                                }
                                                int i12 = bcaVar22.a;
                                                int i13 = vhdVar.count;
                                                boolean z6 = i12 != i13;
                                                bcaVar22.a = i13;
                                                if (z6) {
                                                    yv7.f(i10).k(yv7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    bcaVar22.a = 0;
                                                }
                                                bcaVar22.m = false;
                                            }
                                            tg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + bcaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((cca) arrayList5.get(i14)).c(bcaVar22);
                                            }
                                            if (arrayList6.size() < 20 && bcaVar22.m) {
                                                bcaVar22.c();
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

    public final void e(qba qbaVar, boolean z, boolean z2) {
        qba qbaVar2 = new qba();
        qbaVar2.a = qbaVar.a;
        qbaVar2.b = qbaVar.b;
        qbaVar2.c = qbaVar.c;
        int i = 0;
        if (!z) {
            qbaVar2.b = false;
        }
        if (!z2) {
            qbaVar2.a = true;
        }
        qba qbaVar3 = this.s;
        if (qbaVar3.equals(qbaVar2)) {
            return;
        }
        qbaVar3.a = qbaVar2.a;
        qbaVar3.b = qbaVar2.b;
        qbaVar3.c = qbaVar2.c;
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
            ((cca) arrayList.get(i)).c(this);
            i++;
        }
    }
}
