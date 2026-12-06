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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class v3d implements ut7 {
    public static final br3 e = new br3("wallpaperMaskQueue", true);
    public static final v3d[] f = new v3d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public v3d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(u3d u3dVar, j3d j3dVar) {
        ym5 ym5Var = u3dVar.a;
        ArrayList arrayList = u3dVar.d;
        String a = ym5Var.a();
        HashMap hashMap = this.d;
        if (j3dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mkc) arrayList.get(i)).a(j3dVar);
        }
    }

    public final void c(u3d u3dVar) {
        int i = this.a;
        df4.H(i);
        File L = df4.L(u3dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new azc(this, u3dVar, L, (byte) 7));
            return;
        }
        String s = df4.s(null, u3dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            yt7.f(i).a(this, yt7.a2);
            yt7.f(i).a(this, yt7.b2);
        }
        hashMap.put(s, u3dVar);
        df4 H = df4.H(i);
        sr5 b = sr5.b(u3dVar.e);
        Object obj = u3dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, mkc mkcVar) {
        ym5 c = ym5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            mkcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        u3d u3dVar = (u3d) hashMap.get(a);
        if (u3dVar != null) {
            u3dVar.d.add(mkcVar);
            return;
        }
        u3d u3dVar2 = new u3d(c, str);
        u3dVar2.c = z ? str : null;
        u3dVar2.e = document;
        u3dVar2.f = obj;
        u3dVar2.d.add(mkcVar);
        hashMap.put(a, u3dVar2);
        e.postRunnable(new jxc(this, str, c, u3dVar2, (byte) 6));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.b2;
        int i4 = yt7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            u3d u3dVar = (u3d) hashMap.remove(str);
            if (u3dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                yt7.f(i2).n(this, i4);
                yt7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(u3dVar);
                return;
            }
            df4.H(i2);
            e.postRunnable(new azc(this, u3dVar, df4.L(u3dVar.e, null, true, true), (byte) 7));
        }
    }

    public final void e(u3d u3dVar) {
        boolean z = u3dVar.g;
        String str = u3dVar.b;
        if (!z && str.equals(u3dVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                u3dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new xza(this, u3dVar, (byte) 27));
                return;
            }
        }
        a(u3dVar, null);
    }
}
