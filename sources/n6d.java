// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class n6d implements qv7 {
    public static final ur3 e = new ur3("wallpaperMaskQueue", true);
    public static final n6d[] f = new n6d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public n6d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(m6d m6dVar, b6d b6dVar) {
        bp5 bp5Var = m6dVar.a;
        ArrayList arrayList = m6dVar.d;
        String a = bp5Var.a();
        HashMap hashMap = this.d;
        if (b6dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cnc) arrayList.get(i)).a(b6dVar);
        }
    }

    public final void c(m6d m6dVar) {
        int i = this.a;
        xf4.H(i);
        File L = xf4.L(m6dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new f0d(this, m6dVar, L, (byte) 10));
            return;
        }
        String s = xf4.s(null, m6dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            uv7.f(i).a(this, uv7.a2);
            uv7.f(i).a(this, uv7.b2);
        }
        hashMap.put(s, m6dVar);
        xf4 H = xf4.H(i);
        vt5 b = vt5.b(m6dVar.e);
        Object obj = m6dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, cnc cncVar) {
        bp5 c = bp5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            cncVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        m6d m6dVar = (m6d) hashMap.get(a);
        if (m6dVar != null) {
            m6dVar.d.add(cncVar);
            return;
        }
        m6d m6dVar2 = new m6d(c, str);
        m6dVar2.c = z ? str : null;
        m6dVar2.e = document;
        m6dVar2.f = obj;
        m6dVar2.d.add(cncVar);
        hashMap.put(a, m6dVar2);
        e.postRunnable(new zzc(this, str, c, m6dVar2, (byte) 6));
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.b2;
        int i4 = uv7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            m6d m6dVar = (m6d) hashMap.remove(str);
            if (m6dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                uv7.f(i2).n(this, i4);
                uv7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(m6dVar);
                return;
            }
            xf4.H(i2);
            e.postRunnable(new f0d(this, m6dVar, xf4.L(m6dVar.e, null, true, true), (byte) 10));
        }
    }

    public final void e(m6d m6dVar) {
        boolean z = m6dVar.g;
        String str = m6dVar.b;
        if (!z && str.equals(m6dVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                m6dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new w2b(this, m6dVar, (byte) 26));
                return;
            }
        }
        a(m6dVar, null);
    }
}
