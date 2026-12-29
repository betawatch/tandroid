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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tg2 extends ph0 {
    public static volatile js3 s = new js3("chatThemeQueue");
    public static final tg2[] w = new tg2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final sg2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public tg2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new sg2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static tg2 e(int i) {
        tg2 tg2Var;
        tg2[] tg2VarArr = w;
        tg2 tg2Var2 = tg2VarArr[i];
        if (tg2Var2 != null) {
            return tg2Var2;
        }
        synchronized (tg2.class) {
            tg2Var = tg2VarArr[i];
            if (tg2Var == null) {
                tg2Var = new tg2(i);
                tg2VarArr[i] = tg2Var;
            }
        }
        return tg2Var;
    }

    public static String h(m4d m4dVar) {
        if (m4dVar == null) {
            return null;
        }
        n4d n4dVar = m4dVar.settings;
        return (n4dVar == null || TextUtils.isEmpty(n4dVar.emoticon)) ? "" : m4dVar.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).b0(au5.b(zz6.e0(t9f.w0).W(str)), "50_50", null, null, null, 0);
        oz3.k(str);
    }

    public static boolean t(m4d m4dVar, m4d m4dVar2) {
        if (m4dVar == null && m4dVar2 == null) {
            return true;
        }
        if ((m4dVar instanceof q4d) && (m4dVar2 instanceof q4d)) {
            return m4dVar.id == m4dVar2.id;
        }
        if ((m4dVar instanceof r4d) && (m4dVar2 instanceof r4d)) {
            if (m4dVar.settings != null && m4dVar2.settings != null) {
                return TextUtils.equals(h(m4dVar), h(m4dVar2));
            }
            if (m4dVar.id == m4dVar2.id) {
                return true;
            }
        }
        return false;
    }

    public final void a(long j, boolean z, boolean z2) {
        f6e f6eVar = new f6e();
        int i = this.currentAccount;
        byte b = 2;
        if (j >= 0) {
            f6eVar.peer = mk7.q1(mk7.w1(i).b2(Long.valueOf(j)));
            f6eVar.revert = z2;
            if (!z2) {
                l2d c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().r2(c2, false);
                }
                p(j, null);
                if (z) {
                    ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            f6eVar.peer = mk7.o1(mk7.w1(i).O0(Long.valueOf(j2)));
            dxb P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().U1(P0, false);
            }
            p(j, null);
            if (z) {
                ex7 f = ex7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(ex7.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(f6eVar, new bg1(b));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.w(f.getString("theme_" + i2, "")));
            try {
                TLRPC.TL_theme TLdeserialize = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(new y24(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        return arrayList;
    }

    public final m4d c(long j) {
        if (j >= 0) {
            l2d c2 = getMessagesController().c2(j);
            if (c2 != null) {
                return c2.wallpaper;
            }
        } else {
            dxb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                return P0.wallpaper;
            }
        }
        String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                return m4d.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                ug4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((y24) arrayList3.get(0)).a)) {
            y24 y24Var = new y24(this.currentAccount);
            y24Var.e = "❌";
            y24Var.c = fne.d("❌");
            y24Var.d = b3i.a("❌");
            y24Var.a = true;
            x24 x24Var = new x24();
            x24Var.a = y24.d(true);
            ArrayList arrayList4 = y24Var.f;
            arrayList4.add(x24Var);
            x24 x24Var2 = new x24();
            x24Var2.a = y24.d(false);
            arrayList4.add(x24Var2);
            arrayList3.add(0, y24Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((y24) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return oq1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final y24 g(fne fneVar) {
        if (fneVar == null) {
            return null;
        }
        String str = fneVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (y24) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y24 y24Var = (y24) obj;
            if (fneVar.equals(y24Var.c)) {
                return y24Var;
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
        byte b = 1;
        try {
            this.c = f.getLong("hash", 0L);
            this.d = f.getLong("lastReload", 0L);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        this.b = b();
        cn7 messagesStorage = getMessagesStorage();
        int i = 0;
        ng2 ng2Var = new ng2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.L(new fk7(messagesStorage, ng2Var, b));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((y24) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y24 y24Var = (y24) obj;
            if (y24Var.i(z ? 1 : 0) != 0) {
                m4d k = y24Var.k(z ? 1 : 0);
                if (!((k == null || k.document == null) ? true : k.pattern ? zwf.b(ep5.c(wwf.b(k))).exists() : f6i.a(f6i.c(k.id)).exists())) {
                    y24Var.o(z ? 1 : 0, null);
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
            y24 y24Var = (y24) obj;
            long i2 = y24Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                y24Var.q(z ? 1 : 0, new md1((Object) this, (byte) 26));
            }
        }
    }

    public final void m(kzc kzcVar) {
        byte b = 0;
        if (!(kzcVar.peer instanceof llc)) {
            dxb P0 = getMessagesController().P0(-gj3.n(kzcVar.peer));
            if (P0 == null || t(P0.wallpaper, kzcVar.wallpaper)) {
                return;
            }
            long j = -P0.id;
            m4d m4dVar = kzcVar.wallpaper;
            if (m4dVar != null) {
                P0.wallpaper = m4dVar;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().U1(P0, false);
            p(j, P0.wallpaper);
            nm.h3(new pg2(this, P0, b));
            return;
        }
        l2d c2 = getMessagesController().c2(kzcVar.peer.user_id);
        if (c2 == null || t(c2.wallpaper, kzcVar.wallpaper)) {
            return;
        }
        long j2 = c2.id;
        m4d m4dVar2 = kzcVar.wallpaper;
        if (m4dVar2 != null) {
            c2.wallpaper_overridden = kzcVar.wallpaper_overridden;
            c2.wallpaper = m4dVar2;
            c2.flags |= 16777216;
        } else {
            c2.wallpaper_overridden = false;
            c2.wallpaper = null;
            c2.flags &= -16777217;
        }
        getMessagesStorage().r2(c2, false);
        p(j2, c2.wallpaper);
        nm.h3(new og2((Object) this, j2, (Object) c2, (byte) 0));
    }

    public final void n(czb czbVar) {
        if (czbVar instanceof ezb) {
            ezb ezbVar = (ezb) czbVar;
            String str = ezbVar.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            y24 y24Var = new y24(this.currentAccount, ezbVar);
            y24Var.l();
            hashMap.put(ezbVar.gift.slug, y24Var);
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.L(new fk7(messagesStorage, Collections.singletonList(czbVar), (byte) 11));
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
            jnd jndVar = new jnd();
            jndVar.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            js3 js3Var = s;
            Objects.requireNonNull(js3Var);
            connectionsManager.sendRequestTyped(jndVar, new jg2(js3Var, b), new mg2(this, resultCallback, z, b));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        resultCallback.onComplete(d((z ? 1 : 0) | 2));
    }

    public final void p(long j, m4d m4dVar) {
        if (m4dVar == null) {
            a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
            return;
        }
        if (m4dVar.document == null) {
            return;
        }
        SerializedData serializedData = new SerializedData(m4dVar.getObjectSize());
        m4dVar.serializeToStream(serializedData);
        String f = Utilities.f(serializedData.toByteArray());
        a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(long j, fne fneVar, czb czbVar, boolean z) {
        String str;
        String str2;
        k5c k5cVar;
        LongSparseArray longSparseArray = this.h;
        if (fne.a((fne) longSparseArray.get(j), fneVar)) {
            return;
        }
        if (fneVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, fneVar);
            str = fneVar.b;
        }
        r(j, str);
        if (j >= 0) {
            l2d c2 = getMessagesController().c2(j);
            if (c2 != null && (fneVar == null || fneVar.b() || czbVar != null)) {
                c2.theme = czbVar;
                getMessagesStorage().r2(c2, true);
            }
        } else {
            dxb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                P0.theme_emoticon = fneVar != null ? fneVar.a : null;
                getMessagesStorage().U1(P0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (fneVar != null) {
            String str4 = fneVar.a;
            String str5 = fneVar.b;
            if (str5 != null) {
                str2 = "gift_".concat(str5);
            } else if (str4 != null) {
                str2 = "emoticon_".concat(str4);
            }
            edit.putString(str3, str2).apply();
            if (z) {
                return;
            }
            e6e e6eVar = new e6e();
            if (fneVar != null) {
                String str6 = fneVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = fneVar.b;
                    if (!TextUtils.isEmpty(str7)) {
                        l5c l5cVar = new l5c();
                        l5cVar.slug = str7;
                        k5cVar = l5cVar;
                    }
                } else {
                    j5c j5cVar = new j5c();
                    j5cVar.emoticon = str6;
                    k5cVar = j5cVar;
                }
                e6eVar.theme = k5cVar;
                e6eVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequestTyped(e6eVar, null, new ga2(this, (byte) 2));
                return;
            }
            k5cVar = new k5c();
            e6eVar.theme = k5cVar;
            e6eVar.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequestTyped(e6eVar, null, new ga2(this, (byte) 2));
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

    public final int s(long j, String str, tle tleVar, dc7 dc7Var, sd sdVar) {
        boolean z;
        dxb P0;
        l2d l2dVar;
        String str2;
        f6e f6eVar = new f6e();
        int i = this.currentAccount;
        if (j >= 0) {
            f6eVar.peer = mk7.q1(mk7.w1(i).b2(Long.valueOf(j)));
        } else {
            f6eVar.peer = mk7.o1(mk7.w1(i).O0(Long.valueOf(-j)));
        }
        f6eVar.for_both = tleVar.o;
        if (dc7Var == null || !(dc7Var.k.action instanceof qgc)) {
            f6eVar.flags |= 1;
            f6eVar.wallpaper = mk7.v1(tleVar);
            z = true;
        } else {
            f6eVar.flags |= 2;
            f6eVar.id = dc7Var.j1();
            int i2 = this.currentAccount;
            m4d m4dVar = null;
            if (j >= 0) {
                l2dVar = mk7.w1(i2).c2(j);
                P0 = null;
            } else {
                P0 = mk7.w1(i2).P0(-j);
                l2dVar = null;
            }
            qgc qgcVar = (qgc) dc7Var.k.action;
            q4d q4dVar = new q4d();
            m4d m4dVar2 = qgcVar.wallpaper;
            q4dVar.id = m4dVar2.id;
            q4dVar.document = m4dVar2.document;
            o4d o4dVar = new o4d();
            q4dVar.settings = o4dVar;
            o4dVar.intensity = (int) (tleVar.k * 100.0f);
            o4dVar.motion = tleVar.j;
            o4dVar.blur = tleVar.i;
            o4dVar.background_color = tleVar.d;
            o4dVar.second_background_color = tleVar.e;
            o4dVar.third_background_color = tleVar.f;
            o4dVar.fourth_background_color = tleVar.g;
            o4dVar.rotation = tleVar.h;
            q4dVar.uploadingImage = str;
            if (l2dVar != null) {
                m4dVar = l2dVar.wallpaper;
            } else if (P0 != null) {
                m4dVar = P0.wallpaper;
            }
            if (m4dVar != null && (str2 = m4dVar.uploadingImage) != null && str2.equals(str)) {
                q4dVar.stripedThumb = m4dVar.stripedThumb;
            }
            q4dVar.settings.flags |= ex7.F1;
            q4d q4dVar2 = new q4d();
            m4d m4dVar3 = qgcVar.wallpaper;
            q4dVar2.pattern = m4dVar3.pattern;
            q4dVar2.id = m4dVar3.id;
            q4dVar2.document = m4dVar3.document;
            int i3 = m4dVar3.flags;
            q4dVar2.creator = m4dVar3.creator;
            q4dVar2.dark = m4dVar3.dark;
            q4dVar2.isDefault = m4dVar3.isDefault;
            q4dVar2.slug = m4dVar3.slug;
            dxb dxbVar = P0;
            q4dVar2.access_hash = m4dVar3.access_hash;
            q4dVar2.stripedThumb = m4dVar3.stripedThumb;
            q4dVar2.settings = q4dVar.settings;
            q4dVar2.flags = i3 | 4;
            z = false;
            if (l2dVar != null) {
                l2dVar.wallpaper = q4dVar2;
                l2dVar.flags |= 16777216;
                getMessagesStorage().r2(l2dVar, false);
                ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(j), l2dVar);
            } else if (dxbVar != null) {
                dxbVar.wallpaper = q4dVar2;
                dxbVar.flags2 |= 128;
                getMessagesStorage().U1(dxbVar, false);
                ex7 f = ex7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(ex7.V, dxbVar, 0, bool, bool);
            }
        }
        f6eVar.flags |= 4;
        f6eVar.settings = mk7.h2(tleVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(f6eVar, new ju0(this, j, z, str, sdVar));
    }
}
