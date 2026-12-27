// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ej2 extends ii0 {
    public static volatile iv3 s = new iv3("chatThemeQueue");
    public static final ej2[] w = new ej2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final dj2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public ej2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new dj2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static ej2 e(int i) {
        ej2 ej2Var;
        ej2[] ej2VarArr = w;
        ej2 ej2Var2 = ej2VarArr[i];
        if (ej2Var2 != null) {
            return ej2Var2;
        }
        synchronized (ej2.class) {
            ej2Var = ej2VarArr[i];
            if (ej2Var == null) {
                ej2Var = new ej2(i);
                ej2VarArr[i] = ej2Var;
            }
        }
        return ej2Var;
    }

    public static String h(TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            return null;
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return (wallPaperSettings == null || TextUtils.isEmpty(wallPaperSettings.emoticon)) ? "" : wallPaper.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).c0(mz5.b(c57.e0(aee.w0).W(str)), "50_50", null, null, null, 0);
        o24.k(str);
    }

    public static boolean t(TLRPC.WallPaper wallPaper, TLRPC.WallPaper wallPaper2) {
        if (wallPaper == null && wallPaper2 == null) {
            return true;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaper) && (wallPaper2 instanceof TLRPC.TL_wallPaper)) {
            return wallPaper.id == wallPaper2.id;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaperNoFile) && (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile)) {
            if (wallPaper.settings != null && wallPaper2.settings != null) {
                return TextUtils.equals(h(wallPaper), h(wallPaper2));
            }
            if (wallPaper.id == wallPaper2.id) {
                return true;
            }
        }
        return false;
    }

    public final void a(long j, boolean z, boolean z2) {
        aad aadVar = new aad();
        int i = this.currentAccount;
        byte b = 0;
        if (j >= 0) {
            aadVar.peer = wp7.r1(wp7.w1(i).b2(Long.valueOf(j)));
            aadVar.revert = z2;
            if (!z2) {
                TLRPC.UserFull c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().q2(c2, false);
                }
                p(j, null);
                if (z) {
                    q28.f(this.currentAccount).k(q28.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            aadVar.peer = wp7.p1(wp7.w1(i).O0(Long.valueOf(j2)));
            TLRPC.ChatFull P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().T1(P0, false);
            }
            p(j, null);
            if (z) {
                q28 f = q28.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(q28.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(aadVar, new bj2(b));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.v(f.getString("theme_" + i2, "")));
            try {
                TLRPC.TL_theme TLdeserialize = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(new a64(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull c2 = getMessagesController().c2(j);
            if (c2 != null) {
                return c2.wallpaper;
            }
        } else {
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                return P0.wallpaper;
            }
        }
        String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                return TLRPC.WallPaper.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        return null;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean hasFlag = TLObject.hasFlag(i, 1);
        boolean hasFlag2 = TLObject.hasFlag(i, 2);
        boolean hasFlag3 = TLObject.hasFlag(i, 4);
        ArrayList arrayList3 = new ArrayList();
        if (hasFlag3 && (arrayList2 = (ArrayList) this.f.d) != null) {
            arrayList3.addAll(arrayList2);
        }
        if (hasFlag2 && (arrayList = this.b) != null) {
            arrayList3.addAll(arrayList);
        }
        int i2 = 0;
        if (hasFlag && (arrayList3.isEmpty() || !((a64) arrayList3.get(0)).a)) {
            a64 a64Var = new a64(this.currentAccount);
            a64Var.e = "❌";
            a64Var.c = mrd.d("❌");
            a64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            a64Var.a = true;
            z54 z54Var = new z54();
            z54Var.a = a64.d(true);
            ArrayList arrayList4 = a64Var.f;
            arrayList4.add(z54Var);
            z54 z54Var2 = new z54();
            z54Var2.a = a64.d(false);
            arrayList4.add(z54Var2);
            arrayList3.add(0, a64Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((a64) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return wr1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final a64 g(mrd mrdVar) {
        if (mrdVar == null) {
            return null;
        }
        String str = mrdVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (a64) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a64 a64Var = (a64) obj;
            if (mrdVar.equals(a64Var.c)) {
                return a64Var;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        SharedPreferences f = f();
        this.c = 0L;
        this.d = 0L;
        long e = getUserConfig().e();
        if (e != 0 && f.getLong("userId", 0L) != e) {
            f.edit().clear().apply();
        }
        try {
            this.c = f.getLong("hash", 0L);
            this.d = f.getLong("lastReload", 0L);
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        this.b = b();
        ms7 messagesStorage = getMessagesStorage();
        int i = 0;
        xi2 xi2Var = new xi2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.K(new md7(messagesStorage, xi2Var, (byte) 28));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((a64) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a64 a64Var = (a64) obj;
            if (a64Var.i(z ? 1 : 0) != 0) {
                TLRPC.WallPaper k = a64Var.k(z ? 1 : 0);
                if (!((k == null || k.document == null) ? true : k.pattern ? e1f.b(pu5.c(c1f.b(k))).exists() : t9h.a(t9h.c(k.id)).exists())) {
                    a64Var.o(z ? 1 : 0, null);
                }
            }
        }
    }

    public final void k(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a64 a64Var = (a64) obj;
            long i2 = a64Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                a64Var.q(z ? 1 : 0, new te1((Object) this, (byte) 26));
            }
        }
    }

    public final void m(hcc hccVar) {
        byte b = 0;
        if (!(hccVar.peer instanceof TLRPC.TL_peerUser)) {
            TLRPC.ChatFull P0 = getMessagesController().P0(-cm3.n(hccVar.peer));
            if (P0 == null || t(P0.wallpaper, hccVar.wallpaper)) {
                return;
            }
            long j = -P0.id;
            TLRPC.WallPaper wallPaper = hccVar.wallpaper;
            if (wallPaper != null) {
                P0.wallpaper = wallPaper;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().T1(P0, false);
            p(j, P0.wallpaper);
            an.h3(new zi2(this, P0, b));
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(hccVar.peer.user_id);
        if (c2 == null || t(c2.wallpaper, hccVar.wallpaper)) {
            return;
        }
        long j2 = c2.id;
        TLRPC.WallPaper wallPaper2 = hccVar.wallpaper;
        if (wallPaper2 != null) {
            c2.wallpaper_overridden = hccVar.wallpaper_overridden;
            c2.wallpaper = wallPaper2;
            c2.flags |= 16777216;
        } else {
            c2.wallpaper_overridden = false;
            c2.wallpaper = null;
            c2.flags &= -16777217;
        }
        getMessagesStorage().q2(c2, false);
        p(j2, c2.wallpaper);
        an.h3(new yi2((Object) this, j2, (Object) c2, (byte) 0));
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            a64 a64Var = new a64(this.currentAccount, tL_chatThemeUniqueGift);
            a64Var.l();
            hashMap.put(tL_chatThemeUniqueGift.gift.slug, a64Var);
            ms7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.K(new qq7(messagesStorage, Collections.singletonList(chatTheme), (byte) 8));
        }
    }

    public final void o(ResultCallback resultCallback, boolean z) {
        if (this.c == 0 || this.d == 0) {
            i();
        }
        byte b = 0;
        boolean z2 = System.currentTimeMillis() - this.d > 7200000;
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty() || z2) {
            yqc yqcVar = new yqc();
            yqcVar.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            iv3 iv3Var = s;
            Objects.requireNonNull(iv3Var);
            connectionsManager.sendRequestTyped(yqcVar, new ti2(iv3Var, b), new wi2(this, resultCallback, z, b));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        resultCallback.onComplete(d((z ? 1 : 0) | 2));
    }

    public final void p(long j, TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
            return;
        }
        if (wallPaper.document == null) {
            return;
        }
        SerializedData serializedData = new SerializedData(wallPaper.getObjectSize());
        wallPaper.serializeToStream(serializedData);
        String f = Utilities.f(serializedData.toByteArray());
        a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(long j, mrd mrdVar, TLRPC.ChatTheme chatTheme, boolean z) {
        String str;
        String str2;
        r2c r2cVar;
        LongSparseArray longSparseArray = this.h;
        if (mrd.a((mrd) longSparseArray.get(j), mrdVar)) {
            return;
        }
        if (mrdVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, mrdVar);
            str = mrdVar.b;
        }
        r(j, str);
        if (j >= 0) {
            TLRPC.UserFull c2 = getMessagesController().c2(j);
            if (c2 != null && (mrdVar == null || mrdVar.b() || chatTheme != null)) {
                c2.theme = chatTheme;
                getMessagesStorage().q2(c2, true);
            }
        } else {
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                P0.theme_emoticon = mrdVar != null ? mrdVar.a : null;
                getMessagesStorage().T1(P0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (mrdVar != null) {
            String str4 = mrdVar.a;
            String str5 = mrdVar.b;
            if (str5 != null) {
                str2 = "gift_".concat(str5);
            } else if (str4 != null) {
                str2 = "emoticon_".concat(str4);
            }
            edit.putString(str3, str2).apply();
            if (z) {
                return;
            }
            z9d z9dVar = new z9d();
            if (mrdVar != null) {
                String str6 = mrdVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = mrdVar.b;
                    if (!TextUtils.isEmpty(str7)) {
                        s2c s2cVar = new s2c();
                        s2cVar.slug = str7;
                        r2cVar = s2cVar;
                    }
                } else {
                    q2c q2cVar = new q2c();
                    q2cVar.emoticon = str6;
                    r2cVar = q2cVar;
                }
                z9dVar.theme = r2cVar;
                z9dVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequestTyped(z9dVar, null, new gc2(this, (byte) 2));
                return;
            }
            r2cVar = new r2c();
            z9dVar.theme = r2cVar;
            z9dVar.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequestTyped(z9dVar, null, new gc2(this, (byte) 2));
            return;
        }
        str2 = null;
        edit.putString(str3, str2).apply();
        if (z) {
        }
    }

    public final void r(long j, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.r;
        HashMap hashMap2 = this.n;
        if (isEmpty) {
            String str2 = (String) hashMap2.remove(Long.valueOf(j));
            if (str2 != null) {
                hashMap.remove(str2);
                return;
            }
            return;
        }
        if (j == 0) {
            Long l = (Long) hashMap.remove(str);
            if (l != null) {
                hashMap2.remove(l);
                return;
            }
            return;
        }
        String str3 = (String) hashMap2.put(Long.valueOf(j), str);
        Long l2 = (Long) hashMap.put(str, Long.valueOf(j));
        if (str3 != null && !TextUtils.equals(str, str3)) {
            hashMap.remove(str3);
        }
        if (l2 == null || l2.longValue() == j) {
            return;
        }
        hashMap2.remove(l2);
    }

    public final int s(long j, String str, aqd aqdVar, hh7 hh7Var, wd wdVar) {
        boolean z;
        TLRPC.ChatFull P0;
        TLRPC.UserFull userFull;
        String str2;
        aad aadVar = new aad();
        int i = this.currentAccount;
        if (j >= 0) {
            aadVar.peer = wp7.r1(wp7.w1(i).b2(Long.valueOf(j)));
        } else {
            aadVar.peer = wp7.p1(wp7.w1(i).O0(Long.valueOf(-j)));
        }
        aadVar.for_both = aqdVar.o;
        if (hh7Var == null || !(hh7Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            aadVar.flags |= 1;
            aadVar.wallpaper = wp7.v1(aqdVar);
            z = true;
        } else {
            aadVar.flags |= 2;
            aadVar.id = hh7Var.i1();
            int i2 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = wp7.w1(i2).c2(j);
                P0 = null;
            } else {
                P0 = wp7.w1(i2).P0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) hh7Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (aqdVar.k * 100.0f);
            tL_wallPaperSettings.motion = aqdVar.j;
            tL_wallPaperSettings.blur = aqdVar.i;
            tL_wallPaperSettings.background_color = aqdVar.d;
            tL_wallPaperSettings.second_background_color = aqdVar.e;
            tL_wallPaperSettings.third_background_color = aqdVar.f;
            tL_wallPaperSettings.fourth_background_color = aqdVar.g;
            tL_wallPaperSettings.rotation = aqdVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (P0 != null) {
                wallPaper = P0.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= q28.F1;
            TLRPC.TL_wallPaper tL_wallPaper2 = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper2.pattern = wallPaper3.pattern;
            tL_wallPaper2.id = wallPaper3.id;
            tL_wallPaper2.document = wallPaper3.document;
            int i3 = wallPaper3.flags;
            tL_wallPaper2.creator = wallPaper3.creator;
            tL_wallPaper2.dark = wallPaper3.dark;
            tL_wallPaper2.isDefault = wallPaper3.isDefault;
            tL_wallPaper2.slug = wallPaper3.slug;
            TLRPC.ChatFull chatFull = P0;
            tL_wallPaper2.access_hash = wallPaper3.access_hash;
            tL_wallPaper2.stripedThumb = wallPaper3.stripedThumb;
            tL_wallPaper2.settings = tL_wallPaper.settings;
            tL_wallPaper2.flags = i3 | 4;
            z = false;
            if (userFull != null) {
                userFull.wallpaper = tL_wallPaper2;
                userFull.flags |= 16777216;
                getMessagesStorage().q2(userFull, false);
                q28.f(this.currentAccount).k(q28.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().T1(chatFull, false);
                q28 f = q28.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(q28.V, chatFull, 0, bool, bool);
            }
        }
        aadVar.flags |= 4;
        aadVar.settings = wp7.h2(aqdVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(aadVar, new jv0(this, j, z, str, wdVar));
    }
}
