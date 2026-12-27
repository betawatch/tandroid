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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dma {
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
    public final sla s = new sla();

    public dma(int i, long j, TL_stories.StoryItem storyItem) {
        TL_stories.StoryViews storyViews;
        this.d = i;
        this.b = storyItem;
        this.f = j < 0;
        this.c = j;
        TL_stories.StoryViews storyViews2 = storyItem.views;
        int i2 = storyViews2 == null ? 0 : storyViews2.views_count;
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        boolean z = dqb.v(storyItem) && !mfe.h(i).p();
        this.j = z;
        if (z && (storyViews = storyItem.views) != null && storyViews.reactions_count > 0) {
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
                if (kq7.w1(i).b2(l) != null) {
                    TL_stories.TL_storyView tL_storyView = new TL_stories.TL_storyView();
                    tL_storyView.user_id = longValue;
                    tL_storyView.date = 0;
                    this.g.add(tL_storyView);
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
        sla slaVar = this.s;
        boolean z = slaVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(slaVar.c)) {
            if (TextUtils.isEmpty(slaVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = slaVar.c.trim().toLowerCase();
                str2 = qo6.D0().S0(str, true, false);
                str4 = w50.i(" ", str);
                str3 = w50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.User b2 = kq7.w1(this.d).b2(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                boolean z2 = !slaVar.b || (b2 != null && b2.contact);
                if (z2 && str != null) {
                    String lowerCase = b03.m(0, b2.first_name, b2.last_name).toLowerCase();
                    String p = zfe.p(b2);
                    String N3 = an.N3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                        z2 = false;
                    }
                }
                if (z2) {
                    arrayList.add((TL_stories.StoryView) arrayList2.get(i));
                }
            }
        } else {
            arrayList.addAll(arrayList2);
        }
        if (slaVar.a) {
            return;
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new ho((byte) 13)));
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
        sla slaVar = this.s;
        final byte b2 = 1;
        if (z) {
            sid sidVar = new sid();
            sidVar.forwards_first = slaVar.a;
            sidVar.id = storyItem.id;
            sidVar.peer = kq7.w1(i).n1(j);
            sidVar.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            sidVar.offset = this.n;
            this.e = true;
            mk4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + sidVar.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(sidVar, new RequestDelegate(this) { // from class: bma
                public final /* synthetic */ dma b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b3 = 1;
                            final dma dmaVar = this.b;
                            final int[] iArr = r2;
                            an.h3(new Runnable() { // from class: cma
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
                                    dma dmaVar2 = dmaVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = dmaVar2.r;
                                            ArrayList arrayList2 = dmaVar2.h;
                                            int i3 = dmaVar2.d;
                                            TL_stories.StoryItem storyItem3 = dmaVar2.b;
                                            ArrayList arrayList3 = dmaVar2.g;
                                            if (iArr2[0] != dmaVar2.o) {
                                                mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                dmaVar2.e = false;
                                                dmaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    fv6 fv6Var = kq7.w1(i3).S1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (fv6Var.d(storyView.user_id)) {
                                                                fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    kq7.w1(i3).q4(storyViewsList.users, false);
                                                    kq7.w1(i3).j4(storyViewsList.chats, false);
                                                    at7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (dmaVar2.l) {
                                                        dmaVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            dmaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = dmaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        dmaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        dmaVar2.m = false;
                                                    } else {
                                                        dmaVar2.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    dmaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        dmaVar2.m = z2;
                                                    }
                                                    TL_stories.StoryViews storyViews = storyItem2.views;
                                                    if (storyViews == null) {
                                                        storyViews = new TL_stories.TL_storyViews();
                                                        storyItem2.views = storyViews;
                                                    }
                                                    if (storyViewsList.count > storyViews.views_count) {
                                                        storyViews.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, storyViewsList.users.size());
                                                            TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = kuf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                storyViews2.views_count = storyViewsList.count;
                                                                storyViews = storyViews2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = storyViews.reactions_count;
                                                    int i8 = storyViewsList.reactions_count;
                                                    if (i7 != i8) {
                                                        storyViews.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        e38.f(i3).k(e38.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar2.a = 0;
                                                    }
                                                    dmaVar2.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar2.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((ema) arrayList.get(i9)).c(dmaVar2);
                                                }
                                                if (arrayList3.size() < 20 && dmaVar2.m) {
                                                    dmaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = dmaVar2.r;
                                            TL_stories.StoryItem storyItem5 = dmaVar2.b;
                                            int i10 = dmaVar2.d;
                                            ArrayList arrayList6 = dmaVar2.i;
                                            if (iArr2[0] != dmaVar2.o) {
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                dmaVar2.e = false;
                                                dmaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    kq7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                    kq7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                    at7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (dmaVar2.l) {
                                                        dmaVar2.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            dmaVar2.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        dmaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        dmaVar2.m = false;
                                                    } else {
                                                        dmaVar2.m = true;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    dmaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        dmaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = dmaVar2.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    dmaVar2.a = i13;
                                                    if (z6) {
                                                        e38.f(i10).k(e38.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar2.a = 0;
                                                    }
                                                    dmaVar2.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar2.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((ema) arrayList5.get(i14)).c(dmaVar2);
                                                }
                                                if (arrayList6.size() < 20 && dmaVar2.m) {
                                                    dmaVar2.c();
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
                            final dma dmaVar2 = this.b;
                            final int[] iArr2 = r2;
                            an.h3(new Runnable() { // from class: cma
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
                                    dma dmaVar22 = dmaVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = dmaVar22.r;
                                            ArrayList arrayList2 = dmaVar22.h;
                                            int i3 = dmaVar22.d;
                                            TL_stories.StoryItem storyItem3 = dmaVar22.b;
                                            ArrayList arrayList3 = dmaVar22.g;
                                            if (iArr22[0] != dmaVar22.o) {
                                                mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                dmaVar22.e = false;
                                                dmaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    fv6 fv6Var = kq7.w1(i3).S1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (fv6Var.d(storyView.user_id)) {
                                                                fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    kq7.w1(i3).q4(storyViewsList.users, false);
                                                    kq7.w1(i3).j4(storyViewsList.chats, false);
                                                    at7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (dmaVar22.l) {
                                                        dmaVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            dmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = dmaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        dmaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        dmaVar22.m = false;
                                                    } else {
                                                        dmaVar22.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    dmaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        dmaVar22.m = z2;
                                                    }
                                                    TL_stories.StoryViews storyViews = storyItem2.views;
                                                    if (storyViews == null) {
                                                        storyViews = new TL_stories.TL_storyViews();
                                                        storyItem2.views = storyViews;
                                                    }
                                                    if (storyViewsList.count > storyViews.views_count) {
                                                        storyViews.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, storyViewsList.users.size());
                                                            TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = kuf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                storyViews2.views_count = storyViewsList.count;
                                                                storyViews = storyViews2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = storyViews.reactions_count;
                                                    int i8 = storyViewsList.reactions_count;
                                                    if (i7 != i8) {
                                                        storyViews.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        e38.f(i3).k(e38.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar22.a = 0;
                                                    }
                                                    dmaVar22.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar22.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((ema) arrayList.get(i9)).c(dmaVar22);
                                                }
                                                if (arrayList3.size() < 20 && dmaVar22.m) {
                                                    dmaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = dmaVar22.r;
                                            TL_stories.StoryItem storyItem5 = dmaVar22.b;
                                            int i10 = dmaVar22.d;
                                            ArrayList arrayList6 = dmaVar22.i;
                                            if (iArr22[0] != dmaVar22.o) {
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                dmaVar22.e = false;
                                                dmaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    kq7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                    kq7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                    at7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (dmaVar22.l) {
                                                        dmaVar22.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            dmaVar22.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        dmaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        dmaVar22.m = false;
                                                    } else {
                                                        dmaVar22.m = true;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    dmaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        dmaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = dmaVar22.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    dmaVar22.a = i13;
                                                    if (z6) {
                                                        e38.f(i10).k(e38.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dmaVar22.a = 0;
                                                    }
                                                    dmaVar22.m = false;
                                                }
                                                mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar22.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((ema) arrayList5.get(i14)).c(dmaVar22);
                                                }
                                                if (arrayList6.size() < 20 && dmaVar22.m) {
                                                    dmaVar22.c();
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
        tid tidVar = new tid();
        tidVar.id = storyItem.id;
        tidVar.peer = kq7.w1(i).n1(j);
        if (this.q) {
            tidVar.just_contacts = false;
            tidVar.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(slaVar.c)) {
                tidVar.q = slaVar.c;
            }
            tidVar.just_contacts = slaVar.b;
            tidVar.reactions_first = slaVar.a;
        }
        tidVar.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        tidVar.offset = str;
        if (str == null) {
            tidVar.offset = "";
        }
        this.e = true;
        mk4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tidVar.offset + " q" + tidVar.q + " " + tidVar.just_contacts + " " + tidVar.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(tidVar, new RequestDelegate(this) { // from class: bma
            public final /* synthetic */ dma b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        final dma dmaVar = this.b;
                        final int[] iArr2 = r2;
                        an.h3(new Runnable() { // from class: cma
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
                                dma dmaVar22 = dmaVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = dmaVar22.r;
                                        ArrayList arrayList2 = dmaVar22.h;
                                        int i3 = dmaVar22.d;
                                        TL_stories.StoryItem storyItem3 = dmaVar22.b;
                                        ArrayList arrayList3 = dmaVar22.g;
                                        if (iArr22[0] != dmaVar22.o) {
                                            mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                fv6 fv6Var = kq7.w1(i3).S1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (fv6Var.d(storyView.user_id)) {
                                                            fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                kq7.w1(i3).q4(storyViewsList.users, false);
                                                kq7.w1(i3).j4(storyViewsList.chats, false);
                                                at7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        dmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = dmaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    dmaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    dmaVar22.m = false;
                                                } else {
                                                    dmaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                dmaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    dmaVar22.m = z2;
                                                }
                                                TL_stories.StoryViews storyViews = storyItem2.views;
                                                if (storyViews == null) {
                                                    storyViews = new TL_stories.TL_storyViews();
                                                    storyItem2.views = storyViews;
                                                }
                                                if (storyViewsList.count > storyViews.views_count) {
                                                    storyViews.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, storyViewsList.users.size());
                                                        TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = kuf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            storyViews2.views_count = storyViewsList.count;
                                                            storyViews = storyViews2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = storyViews.reactions_count;
                                                int i8 = storyViewsList.reactions_count;
                                                if (i7 != i8) {
                                                    storyViews.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    e38.f(i3).k(e38.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((ema) arrayList.get(i9)).c(dmaVar22);
                                            }
                                            if (arrayList3.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = dmaVar22.r;
                                        TL_stories.StoryItem storyItem5 = dmaVar22.b;
                                        int i10 = dmaVar22.d;
                                        ArrayList arrayList6 = dmaVar22.i;
                                        if (iArr22[0] != dmaVar22.o) {
                                            mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                kq7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                kq7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                at7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        dmaVar22.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    dmaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    dmaVar22.m = false;
                                                } else {
                                                    dmaVar22.m = true;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                dmaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    dmaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = dmaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                dmaVar22.a = i13;
                                                if (z6) {
                                                    e38.f(i10).k(e38.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((ema) arrayList5.get(i14)).c(dmaVar22);
                                            }
                                            if (arrayList6.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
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
                        final dma dmaVar2 = this.b;
                        final int[] iArr22 = r2;
                        an.h3(new Runnable() { // from class: cma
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
                                dma dmaVar22 = dmaVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = dmaVar22.r;
                                        ArrayList arrayList2 = dmaVar22.h;
                                        int i3 = dmaVar22.d;
                                        TL_stories.StoryItem storyItem3 = dmaVar22.b;
                                        ArrayList arrayList3 = dmaVar22.g;
                                        if (iArr222[0] != dmaVar22.o) {
                                            mk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                fv6 fv6Var = kq7.w1(i3).S1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (fv6Var.d(storyView.user_id)) {
                                                            fv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                kq7.w1(i3).q4(storyViewsList.users, false);
                                                kq7.w1(i3).j4(storyViewsList.chats, false);
                                                at7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        dmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = dmaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    dmaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    dmaVar22.m = false;
                                                } else {
                                                    dmaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                dmaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    dmaVar22.m = z2;
                                                }
                                                TL_stories.StoryViews storyViews = storyItem2.views;
                                                if (storyViews == null) {
                                                    storyViews = new TL_stories.TL_storyViews();
                                                    storyItem2.views = storyViews;
                                                }
                                                if (storyViewsList.count > storyViews.views_count) {
                                                    storyViews.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, storyViewsList.users.size());
                                                        TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = kuf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            storyViews2.views_count = storyViewsList.count;
                                                            storyViews = storyViews2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = storyViews.reactions_count;
                                                int i8 = storyViewsList.reactions_count;
                                                if (i7 != i8) {
                                                    storyViews.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    e38.f(i3).k(e38.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dmaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((ema) arrayList.get(i9)).c(dmaVar22);
                                            }
                                            if (arrayList3.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = dmaVar22.r;
                                        TL_stories.StoryItem storyItem5 = dmaVar22.b;
                                        int i10 = dmaVar22.d;
                                        ArrayList arrayList6 = dmaVar22.i;
                                        if (iArr222[0] != dmaVar22.o) {
                                            mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            dmaVar22.e = false;
                                            dmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                kq7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                kq7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                at7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (dmaVar22.l) {
                                                    dmaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        dmaVar22.p.add(Long.valueOf(dm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    dmaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    dmaVar22.m = false;
                                                } else {
                                                    dmaVar22.m = true;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                dmaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    dmaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = dmaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                dmaVar22.a = i13;
                                                if (z6) {
                                                    e38.f(i10).k(e38.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dmaVar22.a = 0;
                                                }
                                                dmaVar22.m = false;
                                            }
                                            mk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dmaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((ema) arrayList5.get(i14)).c(dmaVar22);
                                            }
                                            if (arrayList6.size() < 20 && dmaVar22.m) {
                                                dmaVar22.c();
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

    public final void e(sla slaVar, boolean z, boolean z2) {
        sla slaVar2 = new sla();
        slaVar2.a = slaVar.a;
        slaVar2.b = slaVar.b;
        slaVar2.c = slaVar.c;
        int i = 0;
        if (!z) {
            slaVar2.b = false;
        }
        if (!z2) {
            slaVar2.a = true;
        }
        sla slaVar3 = this.s;
        if (slaVar3.equals(slaVar2)) {
            return;
        }
        slaVar3.a = slaVar2.a;
        slaVar3.b = slaVar2.b;
        slaVar3.c = slaVar2.c;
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
            ((ema) arrayList.get(i)).c(this);
            i++;
        }
    }
}
