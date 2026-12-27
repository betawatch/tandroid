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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dla {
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
    public final ska s = new ska();

    public dla(int i, long j, TL_stories.StoryItem storyItem) {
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
        boolean z = epb.v(storyItem) && !aee.h(i).p();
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
                if (wp7.w1(i).b2(l) != null) {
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
        ska skaVar = this.s;
        boolean z = skaVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(skaVar.c)) {
            if (TextUtils.isEmpty(skaVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = skaVar.c.trim().toLowerCase();
                str2 = oo6.D0().S0(str, true, false);
                str4 = w50.i(" ", str);
                str3 = w50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.User b2 = wp7.w1(this.d).b2(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                boolean z2 = !skaVar.b || (b2 != null && b2.contact);
                if (z2 && str != null) {
                    String lowerCase = a03.m(0, b2.first_name, b2.last_name).toLowerCase();
                    String p = nee.p(b2);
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
        if (skaVar.a) {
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
        ska skaVar = this.s;
        final byte b2 = 1;
        if (z) {
            ihd ihdVar = new ihd();
            ihdVar.forwards_first = skaVar.a;
            ihdVar.id = storyItem.id;
            ihdVar.peer = wp7.w1(i).n1(j);
            ihdVar.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            ihdVar.offset = this.n;
            this.e = true;
            lk4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + ihdVar.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(ihdVar, new RequestDelegate(this) { // from class: bla
                public final /* synthetic */ dla b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b3 = 1;
                            final dla dlaVar = this.b;
                            final int[] iArr = r2;
                            an.h3(new Runnable() { // from class: cla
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
                                    dla dlaVar2 = dlaVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = dlaVar2.r;
                                            ArrayList arrayList2 = dlaVar2.h;
                                            int i3 = dlaVar2.d;
                                            TL_stories.StoryItem storyItem3 = dlaVar2.b;
                                            ArrayList arrayList3 = dlaVar2.g;
                                            if (iArr2[0] != dlaVar2.o) {
                                                lk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                dlaVar2.e = false;
                                                dlaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    dv6 dv6Var = wp7.w1(i3).S1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (dv6Var.d(storyView.user_id)) {
                                                                dv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    wp7.w1(i3).q4(storyViewsList.users, false);
                                                    wp7.w1(i3).j4(storyViewsList.chats, false);
                                                    ms7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (dlaVar2.l) {
                                                        dlaVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            dlaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = dlaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        dlaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        dlaVar2.m = false;
                                                    } else {
                                                        dlaVar2.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    dlaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        dlaVar2.m = z2;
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
                                                                i6 = vsf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                        q28.f(i3).k(q28.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dlaVar2.a = 0;
                                                    }
                                                    dlaVar2.m = false;
                                                }
                                                lk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dlaVar2.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((ela) arrayList.get(i9)).c(dlaVar2);
                                                }
                                                if (arrayList3.size() < 20 && dlaVar2.m) {
                                                    dlaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = dlaVar2.r;
                                            TL_stories.StoryItem storyItem5 = dlaVar2.b;
                                            int i10 = dlaVar2.d;
                                            ArrayList arrayList6 = dlaVar2.i;
                                            if (iArr2[0] != dlaVar2.o) {
                                                lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                dlaVar2.e = false;
                                                dlaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    wp7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                    wp7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                    ms7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (dlaVar2.l) {
                                                        dlaVar2.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            dlaVar2.p.add(Long.valueOf(cm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        dlaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        dlaVar2.m = false;
                                                    } else {
                                                        dlaVar2.m = true;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    dlaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        dlaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = dlaVar2.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    dlaVar2.a = i13;
                                                    if (z6) {
                                                        q28.f(i10).k(q28.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dlaVar2.a = 0;
                                                    }
                                                    dlaVar2.m = false;
                                                }
                                                lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dlaVar2.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((ela) arrayList5.get(i14)).c(dlaVar2);
                                                }
                                                if (arrayList6.size() < 20 && dlaVar2.m) {
                                                    dlaVar2.c();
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
                            final dla dlaVar2 = this.b;
                            final int[] iArr2 = r2;
                            an.h3(new Runnable() { // from class: cla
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
                                    dla dlaVar22 = dlaVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = dlaVar22.r;
                                            ArrayList arrayList2 = dlaVar22.h;
                                            int i3 = dlaVar22.d;
                                            TL_stories.StoryItem storyItem3 = dlaVar22.b;
                                            ArrayList arrayList3 = dlaVar22.g;
                                            if (iArr22[0] != dlaVar22.o) {
                                                lk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                dlaVar22.e = false;
                                                dlaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    dv6 dv6Var = wp7.w1(i3).S1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (dv6Var.d(storyView.user_id)) {
                                                                dv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    wp7.w1(i3).q4(storyViewsList.users, false);
                                                    wp7.w1(i3).j4(storyViewsList.chats, false);
                                                    ms7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (dlaVar22.l) {
                                                        dlaVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            dlaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = dlaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        dlaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        dlaVar22.m = false;
                                                    } else {
                                                        dlaVar22.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    dlaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        dlaVar22.m = z2;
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
                                                                i6 = vsf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                        q28.f(i3).k(q28.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dlaVar22.a = 0;
                                                    }
                                                    dlaVar22.m = false;
                                                }
                                                lk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dlaVar22.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((ela) arrayList.get(i9)).c(dlaVar22);
                                                }
                                                if (arrayList3.size() < 20 && dlaVar22.m) {
                                                    dlaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = dlaVar22.r;
                                            TL_stories.StoryItem storyItem5 = dlaVar22.b;
                                            int i10 = dlaVar22.d;
                                            ArrayList arrayList6 = dlaVar22.i;
                                            if (iArr22[0] != dlaVar22.o) {
                                                lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                dlaVar22.e = false;
                                                dlaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    wp7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                    wp7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                    ms7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (dlaVar22.l) {
                                                        dlaVar22.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            dlaVar22.p.add(Long.valueOf(cm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        dlaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        dlaVar22.m = false;
                                                    } else {
                                                        dlaVar22.m = true;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    dlaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        dlaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = dlaVar22.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    dlaVar22.a = i13;
                                                    if (z6) {
                                                        q28.f(i10).k(q28.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        dlaVar22.a = 0;
                                                    }
                                                    dlaVar22.m = false;
                                                }
                                                lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dlaVar22.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((ela) arrayList5.get(i14)).c(dlaVar22);
                                                }
                                                if (arrayList6.size() < 20 && dlaVar22.m) {
                                                    dlaVar22.c();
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
        jhd jhdVar = new jhd();
        jhdVar.id = storyItem.id;
        jhdVar.peer = wp7.w1(i).n1(j);
        if (this.q) {
            jhdVar.just_contacts = false;
            jhdVar.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(skaVar.c)) {
                jhdVar.q = skaVar.c;
            }
            jhdVar.just_contacts = skaVar.b;
            jhdVar.reactions_first = skaVar.a;
        }
        jhdVar.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        jhdVar.offset = str;
        if (str == null) {
            jhdVar.offset = "";
        }
        this.e = true;
        lk4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + jhdVar.offset + " q" + jhdVar.q + " " + jhdVar.just_contacts + " " + jhdVar.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(jhdVar, new RequestDelegate(this) { // from class: bla
            public final /* synthetic */ dla b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        final dla dlaVar = this.b;
                        final int[] iArr2 = r2;
                        an.h3(new Runnable() { // from class: cla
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
                                dla dlaVar22 = dlaVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = dlaVar22.r;
                                        ArrayList arrayList2 = dlaVar22.h;
                                        int i3 = dlaVar22.d;
                                        TL_stories.StoryItem storyItem3 = dlaVar22.b;
                                        ArrayList arrayList3 = dlaVar22.g;
                                        if (iArr22[0] != dlaVar22.o) {
                                            lk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            dlaVar22.e = false;
                                            dlaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                dv6 dv6Var = wp7.w1(i3).S1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (dv6Var.d(storyView.user_id)) {
                                                            dv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                wp7.w1(i3).q4(storyViewsList.users, false);
                                                wp7.w1(i3).j4(storyViewsList.chats, false);
                                                ms7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (dlaVar22.l) {
                                                    dlaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        dlaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = dlaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    dlaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    dlaVar22.m = false;
                                                } else {
                                                    dlaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                dlaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    dlaVar22.m = z2;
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
                                                            i6 = vsf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                    q28.f(i3).k(q28.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dlaVar22.a = 0;
                                                }
                                                dlaVar22.m = false;
                                            }
                                            lk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dlaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((ela) arrayList.get(i9)).c(dlaVar22);
                                            }
                                            if (arrayList3.size() < 20 && dlaVar22.m) {
                                                dlaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = dlaVar22.r;
                                        TL_stories.StoryItem storyItem5 = dlaVar22.b;
                                        int i10 = dlaVar22.d;
                                        ArrayList arrayList6 = dlaVar22.i;
                                        if (iArr22[0] != dlaVar22.o) {
                                            lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            dlaVar22.e = false;
                                            dlaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                wp7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                wp7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                ms7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (dlaVar22.l) {
                                                    dlaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        dlaVar22.p.add(Long.valueOf(cm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    dlaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    dlaVar22.m = false;
                                                } else {
                                                    dlaVar22.m = true;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                dlaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    dlaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = dlaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                dlaVar22.a = i13;
                                                if (z6) {
                                                    q28.f(i10).k(q28.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dlaVar22.a = 0;
                                                }
                                                dlaVar22.m = false;
                                            }
                                            lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dlaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((ela) arrayList5.get(i14)).c(dlaVar22);
                                            }
                                            if (arrayList6.size() < 20 && dlaVar22.m) {
                                                dlaVar22.c();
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
                        final dla dlaVar2 = this.b;
                        final int[] iArr22 = r2;
                        an.h3(new Runnable() { // from class: cla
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
                                dla dlaVar22 = dlaVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = dlaVar22.r;
                                        ArrayList arrayList2 = dlaVar22.h;
                                        int i3 = dlaVar22.d;
                                        TL_stories.StoryItem storyItem3 = dlaVar22.b;
                                        ArrayList arrayList3 = dlaVar22.g;
                                        if (iArr222[0] != dlaVar22.o) {
                                            lk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            dlaVar22.e = false;
                                            dlaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                dv6 dv6Var = wp7.w1(i3).S1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (dv6Var.d(storyView.user_id)) {
                                                            dv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                wp7.w1(i3).q4(storyViewsList.users, false);
                                                wp7.w1(i3).j4(storyViewsList.chats, false);
                                                ms7.b0(i3).r1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (dlaVar22.l) {
                                                    dlaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        dlaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = dlaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    dlaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    dlaVar22.m = false;
                                                } else {
                                                    dlaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                dlaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    dlaVar22.m = z2;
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
                                                            i6 = vsf.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                    q28.f(i3).k(q28.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dlaVar22.a = 0;
                                                }
                                                dlaVar22.m = false;
                                            }
                                            lk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + dlaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((ela) arrayList.get(i9)).c(dlaVar22);
                                            }
                                            if (arrayList3.size() < 20 && dlaVar22.m) {
                                                dlaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = dlaVar22.r;
                                        TL_stories.StoryItem storyItem5 = dlaVar22.b;
                                        int i10 = dlaVar22.d;
                                        ArrayList arrayList6 = dlaVar22.i;
                                        if (iArr222[0] != dlaVar22.o) {
                                            lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            dlaVar22.e = false;
                                            dlaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                wp7.w1(i10).q4(tL_storyReactionsList.users, false);
                                                wp7.w1(i10).j4(tL_storyReactionsList.chats, false);
                                                ms7.b0(i10).r1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (dlaVar22.l) {
                                                    dlaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        dlaVar22.p.add(Long.valueOf(cm3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    dlaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    dlaVar22.m = false;
                                                } else {
                                                    dlaVar22.m = true;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                dlaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    dlaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = dlaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                dlaVar22.a = i13;
                                                if (z6) {
                                                    q28.f(i10).k(q28.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    dlaVar22.a = 0;
                                                }
                                                dlaVar22.m = false;
                                            }
                                            lk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + dlaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((ela) arrayList5.get(i14)).c(dlaVar22);
                                            }
                                            if (arrayList6.size() < 20 && dlaVar22.m) {
                                                dlaVar22.c();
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

    public final void e(ska skaVar, boolean z, boolean z2) {
        ska skaVar2 = new ska();
        skaVar2.a = skaVar.a;
        skaVar2.b = skaVar.b;
        skaVar2.c = skaVar.c;
        int i = 0;
        if (!z) {
            skaVar2.b = false;
        }
        if (!z2) {
            skaVar2.a = true;
        }
        ska skaVar3 = this.s;
        if (skaVar3.equals(skaVar2)) {
            return;
        }
        skaVar3.a = skaVar2.a;
        skaVar3.b = skaVar2.b;
        skaVar3.c = skaVar2.c;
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
            ((ela) arrayList.get(i)).c(this);
            i++;
        }
    }
}
