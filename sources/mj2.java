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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mj2 extends li0 {
    public static volatile nv3 s = new nv3("chatThemeQueue");
    public static final mj2[] w = new mj2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final lj2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public mj2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new lj2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static mj2 e(int i) {
        mj2 mj2Var;
        mj2[] mj2VarArr = w;
        mj2 mj2Var2 = mj2VarArr[i];
        if (mj2Var2 != null) {
            return mj2Var2;
        }
        synchronized (mj2.class) {
            mj2Var = mj2VarArr[i];
            if (mj2Var == null) {
                mj2Var = new mj2(i);
                mj2VarArr[i] = mj2Var;
            }
        }
        return mj2Var;
    }

    public static String h(TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            return null;
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return (wallPaperSettings == null || TextUtils.isEmpty(wallPaperSettings.emoticon)) ? "" : wallPaper.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).c0(tz5.b(i57.e0(yuc.w0).W(str)), "50_50", null, null, null, 0);
        s24.k(str);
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
            tLMethod_messages_setChatWallPaper.peer = cq7.r1(cq7.w1(i).b2(Long.valueOf(j)));
            tLMethod_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().p2(c2, false);
                }
                p(j, null);
                if (z) {
                    v28.f(this.currentAccount).k(v28.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            tLMethod_messages_setChatWallPaper.peer = cq7.p1(cq7.w1(i).O0(Long.valueOf(j2)));
            TLRPC.ChatFull P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().S1(P0, false);
            }
            p(j, null);
            if (z) {
                v28 f = v28.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(v28.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tLMethod_messages_setChatWallPaper, new jj2(b));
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
                    arrayList.add(new f64(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                rk4.g(th, true);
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
                rk4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((f64) arrayList3.get(0)).a)) {
            f64 f64Var = new f64(this.currentAccount);
            f64Var.e = "❌";
            f64Var.c = k8c.d("❌");
            f64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            f64Var.a = true;
            e64 e64Var = new e64();
            e64Var.a = f64.d(true);
            ArrayList arrayList4 = f64Var.f;
            arrayList4.add(e64Var);
            e64 e64Var2 = new e64();
            e64Var2.a = f64.d(false);
            arrayList4.add(e64Var2);
            arrayList3.add(0, f64Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((f64) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return bs1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final f64 g(k8c k8cVar) {
        if (k8cVar == null) {
            return null;
        }
        String str = k8cVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (f64) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f64 f64Var = (f64) obj;
            if (k8cVar.equals(f64Var.c)) {
                return f64Var;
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
            rk4.g(e2, true);
        }
        this.b = b();
        qs7 messagesStorage = getMessagesStorage();
        int i = 0;
        fj2 fj2Var = new fj2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.J(new td7(messagesStorage, fj2Var, (byte) 28));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((f64) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f64 f64Var = (f64) obj;
            if (f64Var.i(z ? 1 : 0) != 0) {
                TLRPC.WallPaper k = f64Var.k(z ? 1 : 0);
                if (!((k == null || k.document == null) ? true : k.pattern ? did.b(wu5.c(aid.b(k))).exists() : kqf.a(kqf.c(k.id)).exists())) {
                    f64Var.o(z ? 1 : 0, null);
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
            f64 f64Var = (f64) obj;
            long i2 = f64Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                f64Var.q(z ? 1 : 0, new ye1((Object) this, (byte) 26));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        byte b = 0;
        if (!(tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser)) {
            TLRPC.ChatFull P0 = getMessagesController().P0(-im3.n(tL_updatePeerWallpaper.peer));
            if (P0 == null || t(P0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                return;
            }
            long j = -P0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                P0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().S1(P0, false);
            p(j, P0.wallpaper);
            cn.g3(new hj2(this, P0, b));
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(tL_updatePeerWallpaper.peer.user_id);
        if (c2 == null || t(c2.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            return;
        }
        long j2 = c2.id;
        if ((tL_updatePeerWallpaper.flags & 1) != 0) {
            c2.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
            c2.wallpaper = tL_updatePeerWallpaper.wallpaper;
            c2.flags |= 16777216;
        } else {
            c2.wallpaper_overridden = false;
            c2.wallpaper = null;
            c2.flags &= -16777217;
        }
        getMessagesStorage().p2(c2, false);
        p(j2, c2.wallpaper);
        cn.g3(new gj2((Object) this, j2, (Object) c2, (byte) 0));
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            f64 f64Var = new f64(this.currentAccount, tL_chatThemeUniqueGift);
            f64Var.l();
            hashMap.put(tL_chatThemeUniqueGift.gift.slug, f64Var);
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.J(new wq7(messagesStorage, Collections.singletonList(chatTheme), (byte) 8));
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
            nv3 nv3Var = s;
            Objects.requireNonNull(nv3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getChatThemes, new bj2(nv3Var, b), new ej2(this, resultCallback, z, b));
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
    public final void q(long j, k8c k8cVar, TLRPC.ChatTheme chatTheme, boolean z) {
        String str;
        String str2;
        TLRPC.Tl_inputChatThemeEmpty tl_inputChatThemeEmpty;
        LongSparseArray longSparseArray = this.h;
        if (k8c.a((k8c) longSparseArray.get(j), k8cVar)) {
            return;
        }
        if (k8cVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, k8cVar);
            str = k8cVar.b;
        }
        r(j, str);
        if (j >= 0) {
            TLRPC.UserFull c2 = getMessagesController().c2(j);
            if (c2 != null && (k8cVar == null || k8cVar.b() || chatTheme != null)) {
                c2.theme = chatTheme;
                getMessagesStorage().p2(c2, true);
            }
        } else {
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                P0.theme_emoticon = k8cVar != null ? k8cVar.a : null;
                getMessagesStorage().S1(P0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (k8cVar != null) {
            String str4 = k8cVar.a;
            String str5 = k8cVar.b;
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
            if (k8cVar != null) {
                String str6 = k8cVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = k8cVar.b;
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
                tLMethod_messages_setChatTheme.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequestTyped(tLMethod_messages_setChatTheme, null, new nc2(this, (byte) 2));
                return;
            }
            tl_inputChatThemeEmpty = new TLRPC.Tl_inputChatThemeEmpty();
            tLMethod_messages_setChatTheme.theme = tl_inputChatThemeEmpty;
            tLMethod_messages_setChatTheme.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequestTyped(tLMethod_messages_setChatTheme, null, new nc2(this, (byte) 2));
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

    public final int s(long j, String str, y6c y6cVar, qh7 qh7Var, wd wdVar) {
        boolean z;
        TLRPC.ChatFull P0;
        TLRPC.UserFull userFull;
        String str2;
        TLMethod_messages_setChatWallPaper tLMethod_messages_setChatWallPaper = new TLMethod_messages_setChatWallPaper();
        int i = this.currentAccount;
        if (j >= 0) {
            tLMethod_messages_setChatWallPaper.peer = cq7.r1(cq7.w1(i).b2(Long.valueOf(j)));
        } else {
            tLMethod_messages_setChatWallPaper.peer = cq7.p1(cq7.w1(i).O0(Long.valueOf(-j)));
        }
        tLMethod_messages_setChatWallPaper.for_both = y6cVar.o;
        if (qh7Var == null || !(qh7Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tLMethod_messages_setChatWallPaper.flags |= 1;
            tLMethod_messages_setChatWallPaper.wallpaper = cq7.v1(y6cVar);
            z = true;
        } else {
            tLMethod_messages_setChatWallPaper.flags |= 2;
            tLMethod_messages_setChatWallPaper.id = qh7Var.i1();
            int i2 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = cq7.w1(i2).c2(j);
                P0 = null;
            } else {
                P0 = cq7.w1(i2).P0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) qh7Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (y6cVar.k * 100.0f);
            tL_wallPaperSettings.motion = y6cVar.j;
            tL_wallPaperSettings.blur = y6cVar.i;
            tL_wallPaperSettings.background_color = y6cVar.d;
            tL_wallPaperSettings.second_background_color = y6cVar.e;
            tL_wallPaperSettings.third_background_color = y6cVar.f;
            tL_wallPaperSettings.fourth_background_color = y6cVar.g;
            tL_wallPaperSettings.rotation = y6cVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (P0 != null) {
                wallPaper = P0.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= v28.F1;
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
                getMessagesStorage().p2(userFull, false);
                v28.f(this.currentAccount).k(v28.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().S1(chatFull, false);
                v28 f = v28.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(v28.V, chatFull, 0, bool, bool);
            }
        }
        tLMethod_messages_setChatWallPaper.flags |= 4;
        tLMethod_messages_setChatWallPaper.settings = cq7.h2(y6cVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_setChatWallPaper, new nv0(this, j, z, str, wdVar));
    }
}
