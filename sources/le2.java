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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class le2 extends ih0 {
    public static volatile kp3 s = new kp3("chatThemeQueue");
    public static final le2[] w = new le2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final ke2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public le2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new ke2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static le2 e(int i) {
        le2 le2Var;
        le2[] le2VarArr = w;
        le2 le2Var2 = le2VarArr[i];
        if (le2Var2 != null) {
            return le2Var2;
        }
        synchronized (le2.class) {
            le2Var = le2VarArr[i];
            if (le2Var == null) {
                le2Var = new le2(i);
                le2VarArr[i] = le2Var;
            }
        }
        return le2Var;
    }

    public static String h(mbd mbdVar) {
        if (mbdVar == null) {
            return null;
        }
        nbd nbdVar = mbdVar.settings;
        return (nbdVar == null || TextUtils.isEmpty(nbdVar.emoticon)) ? "" : mbdVar.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).b0(vo5.b(ut6.e0(yhf.w0).W(str)), "50_50", null, null, null, 0);
        lw3.k(str);
    }

    public static boolean t(mbd mbdVar, mbd mbdVar2) {
        if (mbdVar == null && mbdVar2 == null) {
            return true;
        }
        if ((mbdVar instanceof qbd) && (mbdVar2 instanceof qbd)) {
            return mbdVar.id == mbdVar2.id;
        }
        if ((mbdVar instanceof rbd) && (mbdVar2 instanceof rbd)) {
            if (mbdVar.settings != null && mbdVar2.settings != null) {
                return TextUtils.equals(h(mbdVar), h(mbdVar2));
            }
            if (mbdVar.id == mbdVar2.id) {
                return true;
            }
        }
        return false;
    }

    public final void a(long j, boolean z, boolean z2) {
        ofe ofeVar = new ofe();
        int i = this.currentAccount;
        byte b = 2;
        if (j >= 0) {
            ofeVar.peer = rd7.q1(rd7.w1(i).b2(Long.valueOf(j)));
            ofeVar.revert = z2;
            if (!z2) {
                x8d c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    c2.wallpaper = null;
                    c2.flags &= -16777217;
                    getMessagesStorage().r2(c2, false);
                }
                p(j, null);
                if (z) {
                    jq7.f(this.currentAccount).k(jq7.G0, Long.valueOf(j), c2);
                }
            }
        } else {
            long j2 = -j;
            ofeVar.peer = rd7.o1(rd7.w1(i).O0(Long.valueOf(j2)));
            nlb P0 = getMessagesController().P0(j2);
            if (P0 != null) {
                P0.wallpaper = null;
                P0.flags2 &= -129;
                getMessagesStorage().U1(P0, false);
            }
            p(j, null);
            if (z) {
                jq7 f = jq7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(jq7.V, P0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(ofeVar, new gf1(b));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.w(f.getString("theme_" + i2, "")));
            try {
                i1d a = i1d.a(serializedData, serializedData.readInt32(true), true);
                if (a != null) {
                    arrayList.add(new oz3(this.currentAccount, a));
                }
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        return arrayList;
    }

    public final mbd c(long j) {
        if (j >= 0) {
            x8d c2 = getMessagesController().c2(j);
            if (c2 != null) {
                return c2.wallpaper;
            }
        } else {
            nlb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                return P0.wallpaper;
            }
        }
        String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                return mbd.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                xc4.g(th, true);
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
        if (hasFlag && (arrayList3.isEmpty() || !((oz3) arrayList3.get(0)).a)) {
            oz3 oz3Var = new oz3(this.currentAccount);
            oz3Var.e = "❌";
            oz3Var.c = kwe.d("❌");
            oz3Var.d = eci.a("❌");
            oz3Var.a = true;
            nz3 nz3Var = new nz3();
            nz3Var.a = oz3.d(true);
            ArrayList arrayList4 = oz3Var.f;
            arrayList4.add(nz3Var);
            nz3 nz3Var2 = new nz3();
            nz3Var2.a = oz3.d(false);
            arrayList4.add(nz3Var2);
            arrayList3.add(0, oz3Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((oz3) obj).l();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return op1.l(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final oz3 g(kwe kweVar) {
        if (kweVar == null) {
            return null;
        }
        String str = kweVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (oz3) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oz3 oz3Var = (oz3) obj;
            if (kweVar.equals(oz3Var.c)) {
                return oz3Var;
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
            xc4.g(e2, true);
        }
        this.b = b();
        hg7 messagesStorage = getMessagesStorage();
        int i = 0;
        fe2 fe2Var = new fe2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.L(new kd7(messagesStorage, fe2Var, b));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((oz3) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oz3 oz3Var = (oz3) obj;
            if (oz3Var.i(z ? 1 : 0) != 0) {
                mbd k = oz3Var.k(z ? 1 : 0);
                if (!((k == null || k.document == null) ? true : k.pattern ? q4g.b(ck5.c(n4g.b(k))).exists() : nfi.a(nfi.c(k.id)).exists())) {
                    oz3Var.o(z ? 1 : 0, null);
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
            oz3 oz3Var = (oz3) obj;
            long i2 = oz3Var.i(z ? 1 : 0);
            if (i2 != 0 && !this.a.containsKey(Long.valueOf(i2))) {
                oz3Var.q(z ? 1 : 0, new rc1((Object) this, (byte) 26));
            }
        }
    }

    public final void m(w5d w5dVar) {
        byte b = 0;
        if (!(w5dVar.peer instanceof umc)) {
            nlb P0 = getMessagesController().P0(-pth.n(w5dVar.peer));
            if (P0 == null || t(P0.wallpaper, w5dVar.wallpaper)) {
                return;
            }
            long j = -P0.id;
            mbd mbdVar = w5dVar.wallpaper;
            if (mbdVar != null) {
                P0.wallpaper = mbdVar;
                P0.flags2 |= 128;
            } else {
                P0.wallpaper = null;
                P0.flags2 &= -129;
            }
            getMessagesStorage().U1(P0, false);
            p(j, P0.wallpaper);
            pm.h3(new he2(this, P0, b));
            return;
        }
        x8d c2 = getMessagesController().c2(w5dVar.peer.user_id);
        if (c2 == null || t(c2.wallpaper, w5dVar.wallpaper)) {
            return;
        }
        long j2 = c2.id;
        mbd mbdVar2 = w5dVar.wallpaper;
        if (mbdVar2 != null) {
            c2.wallpaper_overridden = w5dVar.wallpaper_overridden;
            c2.wallpaper = mbdVar2;
            c2.flags |= 16777216;
        } else {
            c2.wallpaper_overridden = false;
            c2.wallpaper = null;
            c2.flags &= -16777217;
        }
        getMessagesStorage().r2(c2, false);
        p(j2, c2.wallpaper);
        pm.h3(new ge2((Object) this, j2, (Object) c2, (byte) 0));
    }

    public final void n(job jobVar) {
        if (jobVar instanceof lob) {
            lob lobVar = (lob) jobVar;
            String str = lobVar.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            oz3 oz3Var = new oz3(this.currentAccount, lobVar);
            oz3Var.l();
            hashMap.put(lobVar.gift.slug, oz3Var);
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.L(new kd7(messagesStorage, Collections.singletonList(jobVar), (byte) 10));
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
            qwd qwdVar = new qwd();
            qwdVar.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            kp3 kp3Var = s;
            Objects.requireNonNull(kp3Var);
            connectionsManager.sendRequestTyped(qwdVar, new ce2(kp3Var, b), new ee2(this, resultCallback, z, b));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        resultCallback.onComplete(d((z ? 1 : 0) | 2));
    }

    public final void p(long j, mbd mbdVar) {
        if (mbdVar == null) {
            a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
            return;
        }
        if (mbdVar.document == null) {
            return;
        }
        SerializedData serializedData = new SerializedData(mbdVar.getObjectSize());
        mbdVar.serializeToStream(serializedData);
        String f = Utilities.f(serializedData.toByteArray());
        a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(long j, kwe kweVar, job jobVar, boolean z) {
        String str;
        String str2;
        tyb tybVar;
        LongSparseArray longSparseArray = this.h;
        if (kwe.a((kwe) longSparseArray.get(j), kweVar)) {
            return;
        }
        if (kweVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, kweVar);
            str = kweVar.b;
        }
        r(j, str);
        if (j >= 0) {
            x8d c2 = getMessagesController().c2(j);
            if (c2 != null && (kweVar == null || kweVar.b() || jobVar != null)) {
                c2.theme = jobVar;
                getMessagesStorage().r2(c2, true);
            }
        } else {
            nlb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                P0.theme_emoticon = kweVar != null ? kweVar.a : null;
                getMessagesStorage().U1(P0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (kweVar != null) {
            String str4 = kweVar.a;
            String str5 = kweVar.b;
            if (str5 != null) {
                str2 = "gift_".concat(str5);
            } else if (str4 != null) {
                str2 = "emoticon_".concat(str4);
            }
            edit.putString(str3, str2).apply();
            if (z) {
                return;
            }
            nfe nfeVar = new nfe();
            if (kweVar != null) {
                String str6 = kweVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = kweVar.b;
                    if (!TextUtils.isEmpty(str7)) {
                        uyb uybVar = new uyb();
                        uybVar.slug = str7;
                        tybVar = uybVar;
                    }
                } else {
                    syb sybVar = new syb();
                    sybVar.emoticon = str6;
                    tybVar = sybVar;
                }
                nfeVar.theme = tybVar;
                nfeVar.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequestTyped(nfeVar, null, new i82(this, (byte) 2));
                return;
            }
            tybVar = new tyb();
            nfeVar.theme = tybVar;
            nfeVar.peer = getMessagesController().n1(j);
            getConnectionsManager().sendRequestTyped(nfeVar, null, new i82(this, (byte) 2));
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

    public final int s(long j, String str, zue zueVar, n57 n57Var, ud udVar) {
        boolean z;
        nlb P0;
        x8d x8dVar;
        String str2;
        ofe ofeVar = new ofe();
        int i = this.currentAccount;
        if (j >= 0) {
            ofeVar.peer = rd7.q1(rd7.w1(i).b2(Long.valueOf(j)));
        } else {
            ofeVar.peer = rd7.o1(rd7.w1(i).O0(Long.valueOf(-j)));
        }
        ofeVar.for_both = zueVar.o;
        if (n57Var == null || !(n57Var.k.action instanceof xbc)) {
            ofeVar.wallpaper = rd7.v1(zueVar);
            z = true;
        } else {
            ofeVar.flags |= 2;
            ofeVar.id = n57Var.j1();
            int i2 = this.currentAccount;
            mbd mbdVar = null;
            if (j >= 0) {
                x8dVar = rd7.w1(i2).c2(j);
                P0 = null;
            } else {
                P0 = rd7.w1(i2).P0(-j);
                x8dVar = null;
            }
            xbc xbcVar = (xbc) n57Var.k.action;
            qbd qbdVar = new qbd();
            mbd mbdVar2 = xbcVar.wallpaper;
            qbdVar.id = mbdVar2.id;
            qbdVar.document = mbdVar2.document;
            obd obdVar = new obd();
            qbdVar.settings = obdVar;
            obdVar.intensity = (int) (zueVar.k * 100.0f);
            obdVar.motion = zueVar.j;
            obdVar.blur = zueVar.i;
            obdVar.background_color = zueVar.d;
            obdVar.second_background_color = zueVar.e;
            obdVar.third_background_color = zueVar.f;
            obdVar.fourth_background_color = zueVar.g;
            obdVar.rotation = zueVar.h;
            qbdVar.uploadingImage = str;
            if (x8dVar != null) {
                mbdVar = x8dVar.wallpaper;
            } else if (P0 != null) {
                mbdVar = P0.wallpaper;
            }
            if (mbdVar != null && (str2 = mbdVar.uploadingImage) != null && str2.equals(str)) {
                qbdVar.stripedThumb = mbdVar.stripedThumb;
            }
            qbdVar.settings.flags |= jq7.F1;
            qbd qbdVar2 = new qbd();
            mbd mbdVar3 = xbcVar.wallpaper;
            qbdVar2.pattern = mbdVar3.pattern;
            qbdVar2.id = mbdVar3.id;
            qbdVar2.document = mbdVar3.document;
            int i3 = mbdVar3.flags;
            qbdVar2.creator = mbdVar3.creator;
            qbdVar2.dark = mbdVar3.dark;
            qbdVar2.isDefault = mbdVar3.isDefault;
            qbdVar2.slug = mbdVar3.slug;
            qbdVar2.access_hash = mbdVar3.access_hash;
            qbdVar2.stripedThumb = mbdVar3.stripedThumb;
            qbdVar2.settings = qbdVar.settings;
            qbdVar2.flags = i3 | 4;
            if (x8dVar != null) {
                x8dVar.wallpaper = qbdVar2;
                x8dVar.flags |= 16777216;
                getMessagesStorage().r2(x8dVar, false);
                jq7.f(this.currentAccount).k(jq7.G0, Long.valueOf(j), x8dVar);
            } else if (P0 != null) {
                P0.wallpaper = qbdVar2;
                P0.flags2 |= 128;
                getMessagesStorage().U1(P0, false);
                jq7 f = jq7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(jq7.V, P0, 0, bool, bool);
            }
            z = false;
        }
        ofeVar.settings = rd7.h2(zueVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(ofeVar, new vt0(this, j, z, str, udVar));
    }
}
