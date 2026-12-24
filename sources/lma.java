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
import org.telegram.tlgen.TLMethod_stories_getStoryReactionsList;
import org.telegram.tlgen.TLMethod_stories_getStoryViewsList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lma {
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
    public final ama s = new ama();

    public lma(int i, long j, TL_stories.StoryItem storyItem) {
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
        boolean z = kqb.v(storyItem) && !hwc.h(i).p();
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
                if (pq7.v1(i).a2(l) != null) {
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
        ama amaVar = this.s;
        boolean z = amaVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(amaVar.c)) {
            if (TextUtils.isEmpty(amaVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = amaVar.c.trim().toLowerCase();
                str2 = xo6.D0().S0(str, true, false);
                str4 = y50.i(" ", str);
                str3 = y50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.User a2 = pq7.v1(this.d).a2(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                boolean z2 = !amaVar.b || (a2 != null && a2.contact);
                if (z2 && str != null) {
                    String lowerCase = j03.m(0, a2.first_name, a2.last_name).toLowerCase();
                    String p = uwc.p(a2);
                    String M3 = cn.M3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !M3.startsWith(str2) && !M3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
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
        if (amaVar.a) {
            return;
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new jo((byte) 13)));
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
        ama amaVar = this.s;
        final byte b2 = 1;
        if (z) {
            TLMethod_stories_getStoryReactionsList tLMethod_stories_getStoryReactionsList = new TLMethod_stories_getStoryReactionsList();
            tLMethod_stories_getStoryReactionsList.forwards_first = amaVar.a;
            tLMethod_stories_getStoryReactionsList.id = storyItem.id;
            tLMethod_stories_getStoryReactionsList.peer = pq7.v1(i).m1(j);
            tLMethod_stories_getStoryReactionsList.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            tLMethod_stories_getStoryReactionsList.offset = this.n;
            this.e = true;
            tk4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tLMethod_stories_getStoryReactionsList.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_getStoryReactionsList, new RequestDelegate(this) { // from class: jma
                public final /* synthetic */ lma b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b3 = 1;
                            final lma lmaVar = this.b;
                            final int[] iArr = r2;
                            cn.g3(new Runnable() { // from class: kma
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
                                    lma lmaVar2 = lmaVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = lmaVar2.r;
                                            ArrayList arrayList2 = lmaVar2.h;
                                            int i3 = lmaVar2.d;
                                            TL_stories.StoryItem storyItem3 = lmaVar2.b;
                                            ArrayList arrayList3 = lmaVar2.g;
                                            if (iArr2[0] != lmaVar2.o) {
                                                tk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                lmaVar2.e = false;
                                                lmaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    mv6 mv6Var = pq7.v1(i3).R1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (mv6Var.d(storyView.user_id)) {
                                                                mv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    pq7.v1(i3).o4(storyViewsList.users, false);
                                                    pq7.v1(i3).h4(storyViewsList.chats, false);
                                                    et7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (lmaVar2.l) {
                                                        lmaVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            lmaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = lmaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        lmaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        lmaVar2.m = false;
                                                    } else {
                                                        lmaVar2.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    lmaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        lmaVar2.m = z2;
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
                                                                i6 = ide.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                        j38.f(i3).k(j38.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        lmaVar2.a = 0;
                                                    }
                                                    lmaVar2.m = false;
                                                }
                                                tk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + lmaVar2.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((mma) arrayList.get(i9)).c(lmaVar2);
                                                }
                                                if (arrayList3.size() < 20 && lmaVar2.m) {
                                                    lmaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = lmaVar2.r;
                                            TL_stories.StoryItem storyItem5 = lmaVar2.b;
                                            int i10 = lmaVar2.d;
                                            ArrayList arrayList6 = lmaVar2.i;
                                            if (iArr2[0] != lmaVar2.o) {
                                                tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                lmaVar2.e = false;
                                                lmaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    pq7.v1(i10).o4(tL_storyReactionsList.users, false);
                                                    pq7.v1(i10).h4(tL_storyReactionsList.chats, false);
                                                    et7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (lmaVar2.l) {
                                                        lmaVar2.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            lmaVar2.p.add(Long.valueOf(km3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        lmaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        lmaVar2.m = false;
                                                    } else {
                                                        lmaVar2.m = true;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    lmaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        lmaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = lmaVar2.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    lmaVar2.a = i13;
                                                    if (z6) {
                                                        j38.f(i10).k(j38.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        lmaVar2.a = 0;
                                                    }
                                                    lmaVar2.m = false;
                                                }
                                                tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + lmaVar2.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((mma) arrayList5.get(i14)).c(lmaVar2);
                                                }
                                                if (arrayList6.size() < 20 && lmaVar2.m) {
                                                    lmaVar2.c();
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
                            final lma lmaVar2 = this.b;
                            final int[] iArr2 = r2;
                            cn.g3(new Runnable() { // from class: kma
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
                                    lma lmaVar22 = lmaVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = lmaVar22.r;
                                            ArrayList arrayList2 = lmaVar22.h;
                                            int i3 = lmaVar22.d;
                                            TL_stories.StoryItem storyItem3 = lmaVar22.b;
                                            ArrayList arrayList3 = lmaVar22.g;
                                            if (iArr22[0] != lmaVar22.o) {
                                                tk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                lmaVar22.e = false;
                                                lmaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    mv6 mv6Var = pq7.v1(i3).R1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (mv6Var.d(storyView.user_id)) {
                                                                mv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    pq7.v1(i3).o4(storyViewsList.users, false);
                                                    pq7.v1(i3).h4(storyViewsList.chats, false);
                                                    et7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (lmaVar22.l) {
                                                        lmaVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            lmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = lmaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        lmaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        lmaVar22.m = false;
                                                    } else {
                                                        lmaVar22.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = storyViewsList.next_offset;
                                                    lmaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        lmaVar22.m = z2;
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
                                                                i6 = ide.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                        j38.f(i3).k(j38.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        lmaVar22.a = 0;
                                                    }
                                                    lmaVar22.m = false;
                                                }
                                                tk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + lmaVar22.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((mma) arrayList.get(i9)).c(lmaVar22);
                                                }
                                                if (arrayList3.size() < 20 && lmaVar22.m) {
                                                    lmaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = lmaVar22.r;
                                            TL_stories.StoryItem storyItem5 = lmaVar22.b;
                                            int i10 = lmaVar22.d;
                                            ArrayList arrayList6 = lmaVar22.i;
                                            if (iArr22[0] != lmaVar22.o) {
                                                tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                lmaVar22.e = false;
                                                lmaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    pq7.v1(i10).o4(tL_storyReactionsList.users, false);
                                                    pq7.v1(i10).h4(tL_storyReactionsList.chats, false);
                                                    et7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (lmaVar22.l) {
                                                        lmaVar22.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            lmaVar22.p.add(Long.valueOf(km3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        lmaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        lmaVar22.m = false;
                                                    } else {
                                                        lmaVar22.m = true;
                                                    }
                                                    String str2 = tL_storyReactionsList.next_offset;
                                                    lmaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        lmaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = lmaVar22.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    lmaVar22.a = i13;
                                                    if (z6) {
                                                        j38.f(i10).k(j38.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        lmaVar22.a = 0;
                                                    }
                                                    lmaVar22.m = false;
                                                }
                                                tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + lmaVar22.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((mma) arrayList5.get(i14)).c(lmaVar22);
                                                }
                                                if (arrayList6.size() < 20 && lmaVar22.m) {
                                                    lmaVar22.c();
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
        TLMethod_stories_getStoryViewsList tLMethod_stories_getStoryViewsList = new TLMethod_stories_getStoryViewsList();
        tLMethod_stories_getStoryViewsList.id = storyItem.id;
        tLMethod_stories_getStoryViewsList.peer = pq7.v1(i).m1(j);
        if (this.q) {
            tLMethod_stories_getStoryViewsList.just_contacts = false;
            tLMethod_stories_getStoryViewsList.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(amaVar.c)) {
                tLMethod_stories_getStoryViewsList.q = amaVar.c;
            }
            tLMethod_stories_getStoryViewsList.just_contacts = amaVar.b;
            tLMethod_stories_getStoryViewsList.reactions_first = amaVar.a;
        }
        tLMethod_stories_getStoryViewsList.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        tLMethod_stories_getStoryViewsList.offset = str;
        if (str == null) {
            tLMethod_stories_getStoryViewsList.offset = "";
        }
        this.e = true;
        tk4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tLMethod_stories_getStoryViewsList.offset + " q" + tLMethod_stories_getStoryViewsList.q + " " + tLMethod_stories_getStoryViewsList.just_contacts + " " + tLMethod_stories_getStoryViewsList.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_getStoryViewsList, new RequestDelegate(this) { // from class: jma
            public final /* synthetic */ lma b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        final lma lmaVar = this.b;
                        final int[] iArr2 = r2;
                        cn.g3(new Runnable() { // from class: kma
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
                                lma lmaVar22 = lmaVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = lmaVar22.r;
                                        ArrayList arrayList2 = lmaVar22.h;
                                        int i3 = lmaVar22.d;
                                        TL_stories.StoryItem storyItem3 = lmaVar22.b;
                                        ArrayList arrayList3 = lmaVar22.g;
                                        if (iArr22[0] != lmaVar22.o) {
                                            tk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            lmaVar22.e = false;
                                            lmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                mv6 mv6Var = pq7.v1(i3).R1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (mv6Var.d(storyView.user_id)) {
                                                            mv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                pq7.v1(i3).o4(storyViewsList.users, false);
                                                pq7.v1(i3).h4(storyViewsList.chats, false);
                                                et7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (lmaVar22.l) {
                                                    lmaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        lmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = lmaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    lmaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    lmaVar22.m = false;
                                                } else {
                                                    lmaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                lmaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    lmaVar22.m = z2;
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
                                                            i6 = ide.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                    j38.f(i3).k(j38.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    lmaVar22.a = 0;
                                                }
                                                lmaVar22.m = false;
                                            }
                                            tk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + lmaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((mma) arrayList.get(i9)).c(lmaVar22);
                                            }
                                            if (arrayList3.size() < 20 && lmaVar22.m) {
                                                lmaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = lmaVar22.r;
                                        TL_stories.StoryItem storyItem5 = lmaVar22.b;
                                        int i10 = lmaVar22.d;
                                        ArrayList arrayList6 = lmaVar22.i;
                                        if (iArr22[0] != lmaVar22.o) {
                                            tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            lmaVar22.e = false;
                                            lmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                pq7.v1(i10).o4(tL_storyReactionsList.users, false);
                                                pq7.v1(i10).h4(tL_storyReactionsList.chats, false);
                                                et7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (lmaVar22.l) {
                                                    lmaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        lmaVar22.p.add(Long.valueOf(km3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    lmaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    lmaVar22.m = false;
                                                } else {
                                                    lmaVar22.m = true;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                lmaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    lmaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = lmaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                lmaVar22.a = i13;
                                                if (z6) {
                                                    j38.f(i10).k(j38.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    lmaVar22.a = 0;
                                                }
                                                lmaVar22.m = false;
                                            }
                                            tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + lmaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((mma) arrayList5.get(i14)).c(lmaVar22);
                                            }
                                            if (arrayList6.size() < 20 && lmaVar22.m) {
                                                lmaVar22.c();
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
                        final lma lmaVar2 = this.b;
                        final int[] iArr22 = r2;
                        cn.g3(new Runnable() { // from class: kma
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
                                lma lmaVar22 = lmaVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = lmaVar22.r;
                                        ArrayList arrayList2 = lmaVar22.h;
                                        int i3 = lmaVar22.d;
                                        TL_stories.StoryItem storyItem3 = lmaVar22.b;
                                        ArrayList arrayList3 = lmaVar22.g;
                                        if (iArr222[0] != lmaVar22.o) {
                                            tk4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            lmaVar22.e = false;
                                            lmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                mv6 mv6Var = pq7.v1(i3).R1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (mv6Var.d(storyView.user_id)) {
                                                            mv6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                pq7.v1(i3).o4(storyViewsList.users, false);
                                                pq7.v1(i3).h4(storyViewsList.chats, false);
                                                et7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (lmaVar22.l) {
                                                    lmaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        lmaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = lmaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    lmaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    lmaVar22.m = false;
                                                } else {
                                                    lmaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = storyViewsList.next_offset;
                                                lmaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    lmaVar22.m = z2;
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
                                                            i6 = ide.f(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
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
                                                    j38.f(i3).k(j38.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    lmaVar22.a = 0;
                                                }
                                                lmaVar22.m = false;
                                            }
                                            tk4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + lmaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((mma) arrayList.get(i9)).c(lmaVar22);
                                            }
                                            if (arrayList3.size() < 20 && lmaVar22.m) {
                                                lmaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = lmaVar22.r;
                                        TL_stories.StoryItem storyItem5 = lmaVar22.b;
                                        int i10 = lmaVar22.d;
                                        ArrayList arrayList6 = lmaVar22.i;
                                        if (iArr222[0] != lmaVar22.o) {
                                            tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            lmaVar22.e = false;
                                            lmaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                pq7.v1(i10).o4(tL_storyReactionsList.users, false);
                                                pq7.v1(i10).h4(tL_storyReactionsList.chats, false);
                                                et7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (lmaVar22.l) {
                                                    lmaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        lmaVar22.p.add(Long.valueOf(km3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    lmaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    lmaVar22.m = false;
                                                } else {
                                                    lmaVar22.m = true;
                                                }
                                                String str22 = tL_storyReactionsList.next_offset;
                                                lmaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    lmaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = lmaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                lmaVar22.a = i13;
                                                if (z6) {
                                                    j38.f(i10).k(j38.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    lmaVar22.a = 0;
                                                }
                                                lmaVar22.m = false;
                                            }
                                            tk4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + lmaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((mma) arrayList5.get(i14)).c(lmaVar22);
                                            }
                                            if (arrayList6.size() < 20 && lmaVar22.m) {
                                                lmaVar22.c();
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

    public final void e(ama amaVar, boolean z, boolean z2) {
        ama amaVar2 = new ama();
        amaVar2.a = amaVar.a;
        amaVar2.b = amaVar.b;
        amaVar2.c = amaVar.c;
        int i = 0;
        if (!z) {
            amaVar2.b = false;
        }
        if (!z2) {
            amaVar2.a = true;
        }
        ama amaVar3 = this.s;
        if (amaVar3.equals(amaVar2)) {
            return;
        }
        amaVar3.a = amaVar2.a;
        amaVar3.b = amaVar2.b;
        amaVar3.c = amaVar2.c;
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
            ((mma) arrayList.get(i)).c(this);
            i++;
        }
    }
}
