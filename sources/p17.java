// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ p17(hf9 hf9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = hf9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vhc vhcVar;
        boolean z;
        byte b = this.a;
        byte b2 = 4;
        boolean z2 = this.c;
        boolean z3 = this.b;
        final byte b3 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                a07 a07Var = (a07) obj;
                b17 b17Var = ((t17) ((k44) obj3).d).j;
                b17Var.t();
                el8 el8Var = b17Var.t;
                mze.b(el8Var, (b07) obj2);
                int h = el8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (el8Var.m0(2)) {
                            el8Var.a();
                        }
                    } else if (h == 4 && el8Var.m0(4)) {
                        el8Var.E();
                    }
                }
                if (z2 && el8Var.m0(1)) {
                    el8Var.j();
                }
                ok8 ok8Var = new ok8();
                ok8Var.a.d(31, 2);
                ok8Var.a(1, z2);
                ok8Var.b();
                b17Var.n(a07Var);
                break;
            case 1:
                ys5 ys5Var = (ys5) obj;
                ((w18) obj3).l((t58) obj2, z3, z2);
                if (ys5Var != null) {
                    ys5Var.run();
                    break;
                }
                break;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).F2((TLRPC.User) obj2, (String) obj, z3, z2);
                break;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                w18 w18Var = ((hf9) obj3).E.c;
                qra qraVar = w18Var.g;
                jl4 h2 = w18Var.h(new RectF(0.0f, 0.0f, qraVar.a, qraVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                break;
            case 4:
                final i6a i6aVar = (i6a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = nv6.d0(i6aVar.W).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = yw3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                vhc vhcVar2 = new vhc() { // from class: p4a
                    @Override // vhc
                    public final void a(Object obj4) {
                        final i6a i6aVar2 = i6a.this;
                        final String str2 = str;
                        final boolean z6 = z4;
                        final ArrayList arrayList5 = arrayList;
                        final HashMap hashMap3 = hashMap;
                        final ArrayList arrayList6 = arrayList2;
                        final LinkedHashSet linkedHashSet3 = linkedHashSet;
                        final LinkedHashSet linkedHashSet4 = linkedHashSet2;
                        final ArrayList arrayList7 = arrayList4;
                        final ArrayList arrayList8 = arrayList3;
                        final boolean z7 = z5;
                        gl.d3(new Runnable() { // from class: t4a
                            @Override // java.lang.Runnable
                            public final void run() {
                                i6a i6aVar3 = i6a.this;
                                l4a l4aVar = i6aVar3.K1;
                                if (l4aVar != null) {
                                    gl.r(l4aVar);
                                    i6aVar3.K1 = null;
                                }
                                String str3 = i6aVar3.B1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                i6aVar3.A1 = true;
                                i6aVar3.z(true, z6);
                                z4a z4aVar = i6aVar3.g0;
                                if (z4aVar != null) {
                                    z4aVar.d(true);
                                }
                                ArrayList arrayList9 = i6aVar3.C1;
                                if (arrayList9 == null) {
                                    i6aVar3.C1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = i6aVar3.F1;
                                if (arrayList10 == null) {
                                    i6aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = i6aVar3.E1;
                                if (arrayList11 == null) {
                                    i6aVar3.E1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = i6aVar3.D1;
                                if (arrayList12 == null) {
                                    i6aVar3.D1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                i6aVar3.j0.z0(0);
                                int i2 = i6aVar3.a0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (arrayList13.isEmpty()) {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            i6aVar3.C1.add(o99.c(tL_availableReaction));
                                        }
                                    } else {
                                        i6aVar3.C1.addAll(arrayList13);
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        i6aVar3.D1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = i6aVar3.C1;
                                    o99 o99Var = new o99();
                                    long longValue = l.longValue();
                                    o99Var.g = longValue;
                                    o99Var.h = longValue;
                                    arrayList15.add(o99Var);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    i6aVar3.C1.add(o99.b((String) it2.next()));
                                }
                                i6aVar3.F1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj5 = arrayList16.get(i);
                                    i++;
                                    i6aVar3.E1.addAll((ArrayList) obj5);
                                }
                                i6aVar3.r0.E(!z7);
                            }
                        });
                    }
                };
                int i = i6aVar.a0;
                if (i == 13) {
                    final byte b4 = 0;
                    Utilities.u(0, new vhc() { // from class: q4a
                        @Override // vhc
                        public final void a(Object obj4) {
                            byte b5 = 1;
                            switch (b4) {
                                case 0:
                                    i6a i6aVar2 = i6aVar;
                                    nv6.d0(i6aVar2.W).X(i6a.c2, str, false, new u1a(linkedHashSet2, (Runnable) obj4, b5), false, false, false, false, 0);
                                    break;
                                default:
                                    i6a i6aVar3 = i6aVar;
                                    String str2 = str;
                                    nv6 d0 = nv6.d0(i6aVar3.W);
                                    s4a s4aVar = new s4a(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 != null) {
                                        Utilities.g.c(new e95(str2, d0.t0(5), d0.t0[1], s4aVar, (byte) 28));
                                        break;
                                    } else {
                                        s4aVar.a(new ArrayList());
                                        break;
                                    }
                            }
                        }
                    }, vhcVar2);
                    break;
                } else if (i == 14) {
                    if (d) {
                        final byte b5 = 0;
                        vhcVar = new vhc() { // from class: r4a
                            @Override // vhc
                            public final void a(Object obj4) {
                                switch (b5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = fg7.s1(i6aVar.W).E0();
                                        if (E0 != null) {
                                            for (int i2 = 0; i2 < E0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList).add(o99.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        break;
                                    default:
                                        i6a i6aVar2 = i6aVar;
                                        nv6.d0(i6aVar2.W).X(i6a.c2, str, false, new nt((Object) i6aVar2, (Object) arrayList2, (Object) arrayList, obj4, (byte) 19), false, false, false, false, 0);
                                        break;
                                }
                            }
                        };
                    } else {
                        final byte b6 = 1;
                        vhcVar = new vhc() { // from class: r4a
                            @Override // vhc
                            public final void a(Object obj4) {
                                switch (b6) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects E0 = fg7.s1(i6aVar.W).E0();
                                        if (E0 != null) {
                                            for (int i2 = 0; i2 < E0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = E0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList).add(o99.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        break;
                                    default:
                                        i6a i6aVar2 = i6aVar;
                                        nv6.d0(i6aVar2.W).X(i6a.c2, str, false, new nt((Object) i6aVar2, (Object) arrayList2, (Object) arrayList, obj4, (byte) 19), false, false, false, false, 0);
                                        break;
                                }
                            }
                        };
                    }
                    Utilities.u(0, vhcVar, vhcVar2);
                    break;
                } else {
                    Utilities.u(0, new b62(d, str, linkedHashSet, b2), new vhc() { // from class: q4a
                        @Override // vhc
                        public final void a(Object obj4) {
                            byte b52 = 1;
                            switch (b3) {
                                case 0:
                                    i6a i6aVar2 = i6aVar;
                                    nv6.d0(i6aVar2.W).X(i6a.c2, str, false, new u1a(linkedHashSet, (Runnable) obj4, b52), false, false, false, false, 0);
                                    break;
                                default:
                                    i6a i6aVar3 = i6aVar;
                                    String str2 = str;
                                    nv6 d0 = nv6.d0(i6aVar3.W);
                                    s4a s4aVar = new s4a(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 != null) {
                                        Utilities.g.c(new e95(str2, d0.t0(5), d0.t0[1], s4aVar, (byte) 28));
                                        break;
                                    } else {
                                        s4aVar.a(new ArrayList());
                                        break;
                                    }
                            }
                        }
                    }, new wu0((Object) i6aVar, (Object) strArr, (Object) str, (Object) linkedHashSet, (byte) 19), new vt8(i6aVar, d, linkedHashSet, str, hashMap, arrayList), new wu0((Object) i6aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 20), new mq7(i6aVar, str, arrayList4, false, (byte) 7), vhcVar2);
                    break;
                }
            case 5:
                ebb ebbVar = (ebb) obj3;
                TL_stories.TL_stories_getAllStories tL_stories_getAllStories = (TL_stories.TL_stories_getAllStories) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = ebbVar.a;
                SharedPreferences sharedPreferences = ebbVar.l;
                if (z3) {
                    ebbVar.r = false;
                } else {
                    ebbVar.q = false;
                }
                zd4.b("StoriesController loaded stories from server state=" + tL_stories_getAllStories.state + " more=" + tL_stories_getAllStories.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    vi7.a0(i2).n1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (z3) {
                        ebbVar.v = i3;
                        ebbVar.z = tL_stories_allStories.has_more;
                        ebbVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", ebbVar.y).putBoolean("last_stories_has_more_hidden", ebbVar.z).putInt("total_stores_hidden", ebbVar.v).apply();
                    } else {
                        ebbVar.u = i3;
                        ebbVar.p = tL_stories_allStories.has_more;
                        ebbVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", ebbVar.o).putBoolean("last_stories_has_more", ebbVar.p).putInt("total_stores", ebbVar.u).apply();
                    }
                    ebbVar.a0(tL_stories_allStories, z3, false, z2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (z3) {
                        ebbVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        ebbVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", ebbVar.y).apply();
                        z = ebbVar.z;
                    } else {
                        ebbVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        ebbVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", ebbVar.o).apply();
                        z = ebbVar.p;
                    }
                    if (z) {
                        or7.f(i2).k(or7.y5, new Object[0]);
                        break;
                    }
                }
                break;
            default:
                qbb qbbVar = (qbb) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                jc jcVar = (jc) obj;
                int i4 = qbbVar.a;
                vi7 vi7Var = qbbVar.b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = bh3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = qbbVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(longValue));
                                if (X1 == null) {
                                    X1 = vi7.a0(i4).i0(longValue);
                                }
                                if (X1 == null || (X1.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(j));
                                if (M0 == null) {
                                    M0 = vi7.a0(i4).P(j);
                                }
                                if (M0 == null || (M0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (r11.a) {
                            zd4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + TextUtils.join(",", arrayList7) + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        vi7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    qbbVar.g(bh3.n(peerStories2.peer), peerStories2);
                }
                gl.d3(jcVar);
                break;
        }
    }

    public /* synthetic */ p17(ebb ebbVar, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = ebbVar;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }

    public /* synthetic */ p17(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public /* synthetic */ p17(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
