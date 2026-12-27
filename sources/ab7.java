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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ab7(yq9 yq9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = yq9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ege egeVar;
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
                l97 l97Var = (l97) obj;
                ma7 ma7Var = ((eb7) ((w94) obj3).e).j;
                ma7Var.t();
                kw8 kw8Var = ma7Var.t;
                xzg.b(kw8Var, (m97) obj2);
                int h = kw8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (kw8Var.m0(2)) {
                            kw8Var.d();
                        }
                    } else if (h == 4 && kw8Var.m0(4)) {
                        kw8Var.E();
                    }
                }
                if (z2 && kw8Var.m0(1)) {
                    kw8Var.i();
                }
                uv8 uv8Var = new uv8();
                uv8Var.a.d(31, 2);
                uv8Var.a(1, z2);
                uv8Var.b();
                ma7Var.n(l97Var);
                break;
            case 1:
                d26 d26Var = (d26) obj;
                ((cd8) obj3).l((ah8) obj2, z3, z2);
                if (d26Var != null) {
                    d26Var.run();
                    break;
                }
                break;
            case 2:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).b3((TLRPC.User) obj2, (String) obj, z3, z2);
                break;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                cd8 cd8Var = ((yq9) obj3).H.c;
                w4b w4bVar = cd8Var.g;
                si4 h2 = cd8Var.h(new RectF(0.0f, 0.0f, w4bVar.a, w4bVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                break;
            case 4:
                final pia piaVar = (pia) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = c57.e0(piaVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = o24.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                ege egeVar2 = new ege() { // from class: xga
                    @Override // ege
                    public final void a(Object obj4) {
                        final pia piaVar2 = pia.this;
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
                        an.h3(new Runnable() { // from class: bha
                            @Override // java.lang.Runnable
                            public final void run() {
                                pia piaVar3 = pia.this;
                                tga tgaVar = piaVar3.N1;
                                if (tgaVar != null) {
                                    an.r(tgaVar);
                                    piaVar3.N1 = null;
                                }
                                String str3 = piaVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                piaVar3.D1 = true;
                                piaVar3.y(true, z6);
                                hha hhaVar = piaVar3.j0;
                                if (hhaVar != null) {
                                    hhaVar.d(true);
                                }
                                ArrayList arrayList9 = piaVar3.F1;
                                if (arrayList9 == null) {
                                    piaVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = piaVar3.I1;
                                if (arrayList10 == null) {
                                    piaVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = piaVar3.H1;
                                if (arrayList11 == null) {
                                    piaVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = piaVar3.G1;
                                if (arrayList12 == null) {
                                    piaVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                piaVar3.m0.B0(0);
                                int i2 = piaVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (arrayList13.isEmpty()) {
                                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hashMap3.get(str4);
                                        if (tL_availableReaction != null) {
                                            piaVar3.F1.add(kl9.c(tL_availableReaction));
                                        }
                                    } else {
                                        piaVar3.F1.addAll(arrayList13);
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        piaVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = piaVar3.F1;
                                    kl9 kl9Var = new kl9();
                                    long longValue = l.longValue();
                                    kl9Var.g = longValue;
                                    kl9Var.h = longValue;
                                    arrayList15.add(kl9Var);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    piaVar3.F1.add(kl9.b((String) it2.next()));
                                }
                                piaVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj5 = arrayList16.get(i);
                                    i++;
                                    piaVar3.H1.addAll((ArrayList) obj5);
                                }
                                piaVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = piaVar.d0;
                if (i == 13) {
                    final byte b4 = 0;
                    Utilities.u(0, new ege() { // from class: yga
                        @Override // ege
                        public final void a(Object obj4) {
                            byte b5 = 5;
                            switch (b4) {
                                case 0:
                                    pia piaVar2 = piaVar;
                                    c57.e0(piaVar2.c0).Y(pia.f2, str, false, new m5a(linkedHashSet2, (Runnable) obj4, b5), false, false, false, false, 0);
                                    break;
                                default:
                                    pia piaVar3 = piaVar;
                                    String str2 = str;
                                    c57 e0 = c57.e0(piaVar3.c0);
                                    aha ahaVar = new aha(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 != null) {
                                        Utilities.g.b(new mi5(str2, e0.u0(5), e0.w0[1], ahaVar));
                                        break;
                                    } else {
                                        ahaVar.a(new ArrayList());
                                        break;
                                    }
                            }
                        }
                    }, egeVar2);
                    break;
                } else if (i == 14) {
                    if (d) {
                        final byte b5 = 0;
                        egeVar = new ege() { // from class: zga
                            @Override // ege
                            public final void a(Object obj4) {
                                switch (b5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects G0 = wp7.w1(piaVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList).add(kl9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        break;
                                    default:
                                        pia piaVar2 = piaVar;
                                        c57.e0(piaVar2.c0).Y(pia.f2, str, false, new mv((Object) piaVar2, (Object) arrayList2, (Object) arrayList, obj4, (byte) 19), false, false, false, false, 0);
                                        break;
                                }
                            }
                        };
                    } else {
                        final byte b6 = 1;
                        egeVar = new ege() { // from class: zga
                            @Override // ege
                            public final void a(Object obj4) {
                                switch (b6) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        TLRPC.messages_AvailableEffects G0 = wp7.w1(piaVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    TLRPC.TL_availableEffect tL_availableEffect = G0.effects.get(i2);
                                                    if (str2.contains(tL_availableEffect.emoticon)) {
                                                        (tL_availableEffect.effect_animation_id == 0 ? arrayList2 : arrayList).add(kl9.e(tL_availableEffect));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        break;
                                    default:
                                        pia piaVar2 = piaVar;
                                        c57.e0(piaVar2.c0).Y(pia.f2, str, false, new mv((Object) piaVar2, (Object) arrayList2, (Object) arrayList, obj4, (byte) 19), false, false, false, false, 0);
                                        break;
                                }
                            }
                        };
                    }
                    Utilities.u(0, egeVar, egeVar2);
                    break;
                } else {
                    Utilities.u(0, new l82(d, str, linkedHashSet, b2), new ege() { // from class: yga
                        @Override // ege
                        public final void a(Object obj4) {
                            byte b52 = 5;
                            switch (b3) {
                                case 0:
                                    pia piaVar2 = piaVar;
                                    c57.e0(piaVar2.c0).Y(pia.f2, str, false, new m5a(linkedHashSet, (Runnable) obj4, b52), false, false, false, false, 0);
                                    break;
                                default:
                                    pia piaVar3 = piaVar;
                                    String str2 = str;
                                    c57 e0 = c57.e0(piaVar3.c0);
                                    aha ahaVar = new aha(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 != null) {
                                        Utilities.g.b(new mi5(str2, e0.u0(5), e0.w0[1], ahaVar));
                                        break;
                                    } else {
                                        ahaVar.a(new ArrayList());
                                        break;
                                    }
                            }
                        }
                    }, new bx0((Object) piaVar, (Object) strArr, (Object) str, (Object) linkedHashSet, (byte) 20), new a69(piaVar, d, linkedHashSet, str, hashMap, arrayList), new bx0((Object) piaVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new xm7((Object) piaVar, (Object) str, (Object) arrayList4, (byte) 8), egeVar2);
                    break;
                }
            case 5:
                nob nobVar = (nob) obj3;
                bhd bhdVar = (bhd) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = nobVar.a;
                SharedPreferences sharedPreferences = nobVar.l;
                if (z3) {
                    nobVar.r = false;
                } else {
                    nobVar.q = false;
                }
                lk4.b("StoriesController loaded stories from server state=" + bhdVar.state + " more=" + bhdVar.next + "  " + tLObject);
                if (tLObject instanceof TL_stories.TL_stories_allStories) {
                    TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) tLObject;
                    ms7.b0(i2).r1(tL_stories_allStories.users, null, true, true);
                    int i3 = tL_stories_allStories.count;
                    if (z3) {
                        nobVar.v = i3;
                        nobVar.z = tL_stories_allStories.has_more;
                        nobVar.y = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", nobVar.y).putBoolean("last_stories_has_more_hidden", nobVar.z).putInt("total_stores_hidden", nobVar.v).apply();
                    } else {
                        nobVar.u = i3;
                        nobVar.p = tL_stories_allStories.has_more;
                        nobVar.o = tL_stories_allStories.state;
                        sharedPreferences.edit().putString("last_stories_state", nobVar.o).putBoolean("last_stories_has_more", nobVar.p).putInt("total_stores", nobVar.u).apply();
                    }
                    nobVar.a0(tL_stories_allStories, z3, false, z2);
                    break;
                } else if (tLObject instanceof TL_stories.TL_stories_allStoriesNotModified) {
                    if (z3) {
                        nobVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        nobVar.y = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", nobVar.y).apply();
                        z = nobVar.z;
                    } else {
                        nobVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        nobVar.o = ((TL_stories.TL_stories_allStoriesNotModified) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", nobVar.o).apply();
                        z = nobVar.p;
                    }
                    if (z) {
                        q28.f(i2).k(q28.E5, new Object[0]);
                        break;
                    }
                }
                break;
            default:
                zob zobVar = (zob) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                wd wdVar = (wd) obj;
                int i4 = zobVar.a;
                ms7 ms7Var = zobVar.b;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList5.get(i5);
                    long n = cm3.n(peerStories.peer);
                    try {
                        ArrayList<TL_stories.StoryItem> arrayList6 = peerStories.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof TL_stories.TL_storyItemSkipped) {
                                TL_stories.StoryItem e = zobVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof TL_stories.TL_storyItem) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                TLRPC.User b22 = wp7.w1(i4).b2(Long.valueOf(longValue));
                                if (b22 == null) {
                                    b22 = ms7.b0(i4).j0(longValue);
                                }
                                if (b22 == null || (b22.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                TLRPC.Chat O0 = wp7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = ms7.b0(i4).Q(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (z31.a) {
                            lk4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + TextUtils.join(",", arrayList7) + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        ms7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList5.get(i7);
                    zobVar.g(cm3.n(peerStories2.peer), peerStories2);
                }
                an.h3(wdVar);
                break;
        }
    }

    public /* synthetic */ ab7(nob nobVar, boolean z, bhd bhdVar, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = nobVar;
        this.b = z;
        this.e = bhdVar;
        this.f = tLObject;
        this.c = z2;
    }

    public /* synthetic */ ab7(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public /* synthetic */ ab7(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
