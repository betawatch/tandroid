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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fj2 extends ii0 {
    public static volatile jv3 s = new jv3("chatThemeQueue");
    public static final fj2[] w = new fj2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final ej2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public fj2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new ej2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static fj2 e(int i) {
        fj2 fj2Var;
        fj2[] fj2VarArr = w;
        fj2 fj2Var2 = fj2VarArr[i];
        if (fj2Var2 != null) {
            return fj2Var2;
        }
        synchronized (fj2.class) {
            fj2Var = fj2VarArr[i];
            if (fj2Var == null) {
                fj2Var = new fj2(i);
                fj2VarArr[i] = fj2Var;
            }
        }
        return fj2Var;
    }

    public static String h(TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            return null;
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return (wallPaperSettings == null || TextUtils.isEmpty(wallPaperSettings.emoticon)) ? "" : wallPaper.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).c0(oz5.b(q57.e0(mfe.w0).W(str)), "50_50", null, null, null, 0);
        p24.k(str);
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
        kbd kbdVar = new kbd();
        int i = this.currentAccount;
        byte b = 0;
        if (j >= 0) {
            kbdVar.peer = kq7.r1(kq7.w1(i).b2(Long.valueOf(j)));
            kbdVar.revert = z2;
            if (!z2) {
                TLRPC.UserFull c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().q2(c2, false);
                }
                p(j, null);
                if (z) {
                    e38.f(this.currentAccount).k(e38.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            kbdVar.peer = kq7.p1(kq7.w1(i).O0(Long.valueOf(j2)));
            TLRPC.ChatFull P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().T1(P0, false);
            }
            p(j, null);
            if (z) {
                e38 f = e38.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(e38.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(kbdVar, new cj2(b));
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
                    arrayList.add(new b64(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                mk4.g(th, true);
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
                mk4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((b64) arrayList3.get(0)).a)) {
            b64 b64Var = new b64(this.currentAccount);
            b64Var.e = "❌";
            b64Var.c = vsd.d("❌");
            b64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            b64Var.a = true;
            a64 a64Var = new a64();
            a64Var.a = b64.d(true);
            ArrayList arrayList4 = b64Var.f;
            arrayList4.add(a64Var);
            a64 a64Var2 = new a64();
            a64Var2.a = b64.d(false);
            arrayList4.add(a64Var2);
            arrayList3.add(0, b64Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((b64) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return xr1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final b64 g(vsd vsdVar) {
        if (vsdVar == null) {
            return null;
        }
        String str = vsdVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (b64) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b64 b64Var = (b64) obj;
            if (vsdVar.equals(b64Var.c)) {
                return b64Var;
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
            mk4.g(e2, true);
        }
        this.b = b();
        at7 messagesStorage = getMessagesStorage();
        int i = 0;
        yi2 yi2Var = new yi2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.K(new xd7(messagesStorage, yi2Var, (byte) 29));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((b64) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b64 b64Var = (b64) obj;
            if (b64Var.i(z ? 1 : 0) != 0) {
                TLRPC.WallPaper k = b64Var.k(z ? 1 : 0);
                if (!((k == null || k.document == null) ? true : k.pattern ? t2f.b(ru5.c(r2f.b(k))).exists() : hbh.a(hbh.c(k.id)).exists())) {
                    b64Var.o(z ? 1 : 0, null);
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
            b64 b64Var = (b64) obj;
            long i2 = b64Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                b64Var.q(z ? 1 : 0, new ue1((Object) this, (byte) 26));
            }
        }
    }

    public final void m(pdc pdcVar) {
        byte b = 0;
        if (!(pdcVar.peer instanceof TLRPC.TL_peerUser)) {
            TLRPC.ChatFull P0 = getMessagesController().P0(-dm3.n(pdcVar.peer));
            if (P0 == null || t(P0.wallpaper, pdcVar.wallpaper)) {
                return;
            }
            long j = -P0.id;
            TLRPC.WallPaper wallPaper = pdcVar.wallpaper;
            if (wallPaper != null) {
                P0.wallpaper = wallPaper;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().T1(P0, false);
            p(j, P0.wallpaper);
            an.h3(new aj2(this, P0, b));
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(pdcVar.peer.user_id);
        if (c2 == null || t(c2.wallpaper, pdcVar.wallpaper)) {
            return;
        }
        long j2 = c2.id;
        TLRPC.WallPaper wallPaper2 = pdcVar.wallpaper;
        if (wallPaper2 != null) {
            c2.wallpaper_overridden = pdcVar.wallpaper_overridden;
            c2.wallpaper = wallPaper2;
            c2.flags |= 16777216;
        } else {
            c2.wallpaper_overridden = false;
            c2.wallpaper = null;
            c2.flags &= -16777217;
        }
        getMessagesStorage().q2(c2, false);
        p(j2, c2.wallpaper);
        an.h3(new zi2((Object) this, j2, (Object) c2, (byte) 0));
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            b64 b64Var = new b64(this.currentAccount, tL_chatThemeUniqueGift);
            b64Var.l();
            hashMap.put(tL_chatThemeUniqueGift.gift.slug, b64Var);
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.K(new vq7(messagesStorage, Collections.singletonList(chatTheme), (byte) 9));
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
            gsc gscVar = new gsc();
            gscVar.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            jv3 jv3Var = s;
            Objects.requireNonNull(jv3Var);
            connectionsManager.sendRequestTyped(gscVar, new ui2(jv3Var, b), new xi2(this, resultCallback, z, b));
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
    public final void q(long j, vsd vsdVar, TLRPC.ChatTheme chatTheme, boolean z) {
        String str;
        String str2;
        y3c y3cVar;
        LongSparseArray longSparseArray = this.h;
        if (vsd.a((vsd) longSparseArray.get(j), vsdVar)) {
            return;
        }
        if (vsdVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, vsdVar);
            str = vsdVar.b;
        }
        r(j, str);
        if (j >= 0) {
            TLRPC.UserFull c2 = getMessagesController().c2(j);
            if (c2 != null && (vsdVar == null || vsdVar.b() || chatTheme != null)) {
                c2.theme = chatTheme;
                getMessagesStorage().q2(c2, true);
            }
        } else {
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                P0.theme_emoticon = vsdVar != null ? vsdVar.a : null;
                getMessagesStorage().T1(P0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (vsdVar != null) {
            String str4 = vsdVar.a;
            String str5 = vsdVar.b;
            if (str5 != null) {
                str2 = "gift_".concat(str5);
            } else if (str4 != null) {
                str2 = "emoticon_".concat(str4);
            }
            edit.putString(str3, str2).apply();
            if (z) {
                return;
            }
            jbd jbdVar = new jbd();
            if (vsdVar != null) {
                String str6 = vsdVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = vsdVar.b;
                    if (!TextUtils.isEmpty(str7)) {
                        z3c z3cVar = new z3c();
                        z3cVar.slug = str7;
                        y3cVar = z3cVar;
                    }
                } else {
                    x3c x3cVar = new x3c();
                    x3cVar.emoticon = str6;
                    y3cVar = x3cVar;
                }
                jbdVar.theme = y3cVar;
                jbdVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequestTyped(jbdVar, null, new hc2(this, (byte) 2));
                return;
            }
            y3cVar = new y3c();
            jbdVar.theme = y3cVar;
            jbdVar.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequestTyped(jbdVar, null, new hc2(this, (byte) 2));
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

    public final int s(long j, String str, jrd jrdVar, vh7 vh7Var, wd wdVar) {
        boolean z;
        TLRPC.ChatFull P0;
        TLRPC.UserFull userFull;
        String str2;
        kbd kbdVar = new kbd();
        int i = this.currentAccount;
        if (j >= 0) {
            kbdVar.peer = kq7.r1(kq7.w1(i).b2(Long.valueOf(j)));
        } else {
            kbdVar.peer = kq7.p1(kq7.w1(i).O0(Long.valueOf(-j)));
        }
        kbdVar.for_both = jrdVar.o;
        if (vh7Var == null || !(vh7Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            kbdVar.flags |= 1;
            kbdVar.wallpaper = kq7.v1(jrdVar);
            z = true;
        } else {
            kbdVar.flags |= 2;
            kbdVar.id = vh7Var.i1();
            int i2 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = kq7.w1(i2).c2(j);
                P0 = null;
            } else {
                P0 = kq7.w1(i2).P0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) vh7Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (jrdVar.k * 100.0f);
            tL_wallPaperSettings.motion = jrdVar.j;
            tL_wallPaperSettings.blur = jrdVar.i;
            tL_wallPaperSettings.background_color = jrdVar.d;
            tL_wallPaperSettings.second_background_color = jrdVar.e;
            tL_wallPaperSettings.third_background_color = jrdVar.f;
            tL_wallPaperSettings.fourth_background_color = jrdVar.g;
            tL_wallPaperSettings.rotation = jrdVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (P0 != null) {
                wallPaper = P0.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= e38.F1;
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
                e38.f(this.currentAccount).k(e38.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().T1(chatFull, false);
                e38 f = e38.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(e38.V, chatFull, 0, bool, bool);
            }
        }
        kbdVar.flags |= 4;
        kbdVar.settings = kq7.h2(jrdVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(kbdVar, new jv0(this, j, z, str, wdVar));
    }
}
