// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getWallPaper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class u9d implements tw7 {
    public static final xr3 e = new xr3("wallpaperMaskQueue", true);
    public static final u9d[] f = new u9d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public u9d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(t9d t9dVar, i9d i9dVar) {
        mp5 mp5Var = t9dVar.a;
        ArrayList arrayList = t9dVar.d;
        String a = mp5Var.a();
        HashMap hashMap = this.d;
        if (i9dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cqc) arrayList.get(i)).a(i9dVar);
        }
    }

    public final void c(t9d t9dVar) {
        int i = this.a;
        uf4.I(i);
        File M = uf4.M(t9dVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new ptc(this, t9dVar, M, (byte) 20));
            return;
        }
        String t = uf4.t(null, t9dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            xw7.f(i).a(this, xw7.a2);
            xw7.f(i).a(this, xw7.b2);
        }
        hashMap.put(t, t9dVar);
        uf4 I = uf4.I(i);
        gu5 b = gu5.b(t9dVar.e);
        Object obj = t9dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, cqc cqcVar) {
        mp5 c = mp5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            cqcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        t9d t9dVar = (t9d) hashMap.get(a);
        if (t9dVar != null) {
            t9dVar.d.add(cqcVar);
            return;
        }
        t9d t9dVar2 = new t9d(c, str);
        t9dVar2.c = z ? str : null;
        t9dVar2.e = document;
        t9dVar2.f = obj;
        t9dVar2.d.add(cqcVar);
        hashMap.put(a, t9dVar2);
        e.postRunnable(new wzc(this, str, c, t9dVar2, (byte) 7));
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.b2;
        int i4 = xw7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            t9d t9dVar = (t9d) hashMap.remove(str);
            if (t9dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                xw7.f(i2).n(this, i4);
                xw7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(t9dVar);
                return;
            }
            uf4.I(i2);
            e.postRunnable(new ptc(this, t9dVar, uf4.M(t9dVar.e, null, true, true), (byte) 20));
        }
    }

    public final void e(t9d t9dVar) {
        boolean z = t9dVar.g;
        String str = t9dVar.b;
        if (!z && str.equals(t9dVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                t9dVar.g = true;
                TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_getWallPaper, new qzc(this, t9dVar, (byte) 2));
                return;
            }
        }
        a(t9dVar, null);
    }
}
