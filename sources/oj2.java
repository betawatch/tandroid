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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getChatThemes;
import org.telegram.tlgen.TLMethod_messages_setChatTheme;
import org.telegram.tlgen.TLMethod_messages_setChatWallPaper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oj2 extends li0 {
    public static volatile pv3 s = new pv3("chatThemeQueue");
    public static final oj2[] w = new oj2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final nj2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public oj2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new nj2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static oj2 e(int i) {
        oj2 oj2Var;
        oj2[] oj2VarArr = w;
        oj2 oj2Var2 = oj2VarArr[i];
        if (oj2Var2 != null) {
            return oj2Var2;
        }
        synchronized (oj2.class) {
            oj2Var = oj2VarArr[i];
            if (oj2Var == null) {
                oj2Var = new oj2(i);
                oj2VarArr[i] = oj2Var;
            }
        }
        return oj2Var;
    }

    public static String h(TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            return null;
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return (wallPaperSettings == null || TextUtils.isEmpty(wallPaperSettings.emoticon)) ? "" : wallPaper.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).c0(xz5.b(x57.e0(hwc.w0).W(str)), "50_50", null, null, null, 0);
        u24.k(str);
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
        TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
        int i = this.currentAccount;
        byte b = 0;
        if (j >= 0) {
            tLMethod_messages_setChatWallPaper.peer = pq7.q1(pq7.v1(i).a2(Long.valueOf(j)));
            tLMethod_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull b2 = getMessagesController().b2(j);
                if (b2 != null) {
                    b2.wallpaper = null;
                    b2.flags &= -16777217;
                    getMessagesStorage().p2(b2, false);
                }
                p(j, null);
                if (z) {
                    j38.f(this.currentAccount).k(j38.G0, Long.valueOf(j), b2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod_messages_setChatWallPaper.peer = pq7.o1(pq7.v1(i).N0(Long.valueOf(j2)));
            TLRPC.ChatFull O0 = getMessagesController().O0(j2);
            if (O0 != null) {
                O0.wallpaper = null;
                O0.flags2 &= -129;
                getMessagesStorage().S1(O0, false);
            }
            p(j, null);
            if (z) {
                j38 f = j38.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(j38.V, O0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new lj2(b));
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
                    arrayList.add(new h64(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull b2 = getMessagesController().b2(j);
            if (b2 != null) {
                return b2.wallpaper;
            }
        } else {
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 != null) {
                return O0.wallpaper;
            }
        }
        String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                return TLRPC.WallPaper.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                tk4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((h64) arrayList3.get(0)).a)) {
            h64 h64Var = new h64(this.currentAccount);
            h64Var.e = "❌";
            h64Var.c = s9c.d("❌");
            h64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            h64Var.a = true;
            g64 g64Var = new g64();
            g64Var.a = h64.d(true);
            ArrayList arrayList4 = h64Var.f;
            arrayList4.add(g64Var);
            g64 g64Var2 = new g64();
            g64Var2.a = h64.d(false);
            arrayList4.add(g64Var2);
            arrayList3.add(0, h64Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((h64) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return ds1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final h64 g(s9c s9cVar) {
        if (s9cVar == null) {
            return null;
        }
        String str = s9cVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (h64) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h64 h64Var = (h64) obj;
            if (s9cVar.equals(h64Var.c)) {
                return h64Var;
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
            tk4.g(e2, true);
        }
        this.b = b();
        et7 messagesStorage = getMessagesStorage();
        int i = 0;
        hj2 hj2Var = new hj2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.J(new fe7(messagesStorage, hj2Var, (byte) 29));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((h64) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h64 h64Var = (h64) obj;
            if (h64Var.i(z ? 1 : 0) != 0) {
                TLRPC.WallPaper k = h64Var.k(z ? 1 : 0);
                if (!((k == null || k.document == null) ? true : k.pattern ? mjd.b(av5.c(kjd.b(k))).exists() : srf.a(srf.c(k.id)).exists())) {
                    h64Var.o(z ? 1 : 0, null);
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
            h64 h64Var = (h64) obj;
            long i2 = h64Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                h64Var.q(z ? 1 : 0, new af1((Object) this, (byte) 26));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        byte b = 0;
        if (!(tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser)) {
            TLRPC.ChatFull O0 = getMessagesController().O0(-km3.n(tL_updatePeerWallpaper.peer));
            if (O0 == null || t(O0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                return;
            }
            long j = -O0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                O0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                O0.flags2 |= 128;
            } else {
                O0.wallpaper = null;
                O0.flags2 &= -129;
            }
            getMessagesStorage().S1(O0, false);
            p(j, O0.wallpaper);
            cn.g3(new jj2(this, O0, b));
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(tL_updatePeerWallpaper.peer.user_id);
        if (b2 == null || t(b2.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            return;
        }
        long j2 = b2.id;
        if ((tL_updatePeerWallpaper.flags & 1) != 0) {
            b2.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
            b2.wallpaper = tL_updatePeerWallpaper.wallpaper;
            b2.flags |= 16777216;
        } else {
            b2.wallpaper_overridden = false;
            b2.wallpaper = null;
            b2.flags &= -16777217;
        }
        getMessagesStorage().p2(b2, false);
        p(j2, b2.wallpaper);
        cn.g3(new ij2((Object) this, j2, (Object) b2, (byte) 0));
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            h64 h64Var = new h64(this.currentAccount, tL_chatThemeUniqueGift);
            h64Var.l();
            hashMap.put(tL_chatThemeUniqueGift.gift.slug, h64Var);
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.J(new ar7(messagesStorage, Collections.singletonList(chatTheme), (byte) 9));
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
            TLMethod_account_getChatThemes tLMethod_account_getChatThemes = new TLMethod_account_getChatThemes();
            tLMethod_account_getChatThemes.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            pv3 pv3Var = s;
            Objects.requireNonNull(pv3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getChatThemes, new dj2(pv3Var, b), new gj2(this, resultCallback, z, b));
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
    public final void q(long j, s9c s9cVar, TLRPC.ChatTheme chatTheme, boolean z) {
        String str;
        String str2;
        TLRPC.Tl_inputChatThemeEmpty tl_inputChatThemeEmpty;
        LongSparseArray longSparseArray = this.h;
        if (s9c.a((s9c) longSparseArray.get(j), s9cVar)) {
            return;
        }
        if (s9cVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, s9cVar);
            str = s9cVar.b;
        }
        r(j, str);
        if (j >= 0) {
            TLRPC.UserFull b2 = getMessagesController().b2(j);
            if (b2 != null && (s9cVar == null || s9cVar.b() || chatTheme != null)) {
                b2.theme = chatTheme;
                getMessagesStorage().p2(b2, true);
            }
        } else {
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 != null) {
                O0.theme_emoticon = s9cVar != null ? s9cVar.a : null;
                getMessagesStorage().S1(O0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (s9cVar != null) {
            String str4 = s9cVar.a;
            String str5 = s9cVar.b;
            if (str5 != null) {
                str2 = "gift_".concat(str5);
            } else if (str4 != null) {
                str2 = "emoticon_".concat(str4);
            }
            edit.putString(str3, str2).apply();
            if (z) {
                return;
            }
            TLMethod_messages_setChatTheme tLMethod_messages_setChatTheme = new TLMethod_messages_setChatTheme();
            if (s9cVar != null) {
                String str6 = s9cVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = s9cVar.b;
                    if (!TextUtils.isEmpty(str7)) {
                        TLRPC.Tl_inputChatThemeUniqueGift tl_inputChatThemeUniqueGift = new TLRPC.Tl_inputChatThemeUniqueGift();
                        tl_inputChatThemeUniqueGift.slug = str7;
                        tl_inputChatThemeEmpty = tl_inputChatThemeUniqueGift;
                    }
                } else {
                    TLRPC.Tl_inputChatTheme tl_inputChatTheme = new TLRPC.Tl_inputChatTheme();
                    tl_inputChatTheme.emoticon = str6;
                    tl_inputChatThemeEmpty = tl_inputChatTheme;
                }
                tLMethod_messages_setChatTheme.theme = tl_inputChatThemeEmpty;
                tLMethod_messages_setChatTheme.peer = getMessagesController().m1(j);
                getConnectionsManager().sendRequestTyped(tLMethod_messages_setChatTheme, null, new pc2(this, (byte) 2));
                return;
            }
            tl_inputChatThemeEmpty = new TLRPC.Tl_inputChatThemeEmpty();
            tLMethod_messages_setChatTheme.theme = tl_inputChatThemeEmpty;
            tLMethod_messages_setChatTheme.peer = getMessagesController().m1(j);
            getConnectionsManager().sendRequestTyped(tLMethod_messages_setChatTheme, null, new pc2(this, (byte) 2));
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

    public final int s(long j, String str, g8c g8cVar, fi7 fi7Var, wd wdVar) {
        boolean z;
        TLRPC.ChatFull O0;
        TLRPC.UserFull userFull;
        String str2;
        TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
        int i = this.currentAccount;
        if (j >= 0) {
            tLMethod_messages_setChatWallPaper.peer = pq7.q1(pq7.v1(i).a2(Long.valueOf(j)));
        } else {
            tLMethod_messages_setChatWallPaper.peer = pq7.o1(pq7.v1(i).N0(Long.valueOf(-j)));
        }
        tLMethod_messages_setChatWallPaper.for_both = g8cVar.o;
        if (fi7Var == null || !(fi7Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tLMethod_messages_setChatWallPaper.flags |= 1;
            tLMethod_messages_setChatWallPaper.wallpaper = pq7.u1(g8cVar);
            z = true;
        } else {
            tLMethod_messages_setChatWallPaper.flags |= 2;
            tLMethod_messages_setChatWallPaper.id = fi7Var.i1();
            int i2 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = pq7.v1(i2).b2(j);
                O0 = null;
            } else {
                O0 = pq7.v1(i2).O0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) fi7Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (g8cVar.k * 100.0f);
            tL_wallPaperSettings.motion = g8cVar.j;
            tL_wallPaperSettings.blur = g8cVar.i;
            tL_wallPaperSettings.background_color = g8cVar.d;
            tL_wallPaperSettings.second_background_color = g8cVar.e;
            tL_wallPaperSettings.third_background_color = g8cVar.f;
            tL_wallPaperSettings.fourth_background_color = g8cVar.g;
            tL_wallPaperSettings.rotation = g8cVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (O0 != null) {
                wallPaper = O0.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= j38.F1;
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
            TLRPC.ChatFull chatFull = O0;
            tL_wallPaper2.access_hash = wallPaper3.access_hash;
            tL_wallPaper2.stripedThumb = wallPaper3.stripedThumb;
            tL_wallPaper2.settings = tL_wallPaper.settings;
            tL_wallPaper2.flags = i3 | 4;
            z = false;
            if (userFull != null) {
                userFull.wallpaper = tL_wallPaper2;
                userFull.flags |= 16777216;
                getMessagesStorage().p2(userFull, false);
                j38.f(this.currentAccount).k(j38.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().S1(chatFull, false);
                j38 f = j38.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(j38.V, chatFull, 0, bool, bool);
            }
        }
        tLMethod_messages_setChatWallPaper.flags |= 4;
        tLMethod_messages_setChatWallPaper.settings = pq7.g2(g8cVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_setChatWallPaper, new ov0(this, j, z, str, wdVar));
    }
}
