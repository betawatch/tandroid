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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class b1d implements jr7 {
    public static final bq3 e = new bq3("wallpaperMaskQueue", true);
    public static final b1d[] f = new b1d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public b1d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(a1d a1dVar, q0d q0dVar) {
        ql5 ql5Var = a1dVar.a;
        ArrayList arrayList = a1dVar.d;
        String a = ql5Var.a();
        HashMap hashMap = this.d;
        if (q0dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((shc) arrayList.get(i)).a(q0dVar);
        }
    }

    public final void c(a1d a1dVar) {
        int i = this.a;
        vd4.H(i);
        File L = vd4.L(a1dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new pxc(this, a1dVar, L, (byte) 4));
            return;
        }
        String s = vd4.s(null, a1dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            nr7.f(i).a(this, nr7.Y1);
            nr7.f(i).a(this, nr7.Z1);
        }
        hashMap.put(s, a1dVar);
        vd4 H = vd4.H(i);
        jq5 b = jq5.b(a1dVar.e);
        Object obj = a1dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, shc shcVar) {
        ql5 c = ql5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            shcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        a1d a1dVar = (a1d) hashMap.get(a);
        if (a1dVar != null) {
            a1dVar.d.add(shcVar);
            return;
        }
        a1d a1dVar2 = new a1d(c, str);
        a1dVar2.c = z ? str : null;
        a1dVar2.e = document;
        a1dVar2.f = obj;
        a1dVar2.d.add(shcVar);
        hashMap.put(a, a1dVar2);
        e.postRunnable(new puc(this, str, c, a1dVar2, (byte) 6));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.Z1;
        int i4 = nr7.Y1;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            a1d a1dVar = (a1d) hashMap.remove(str);
            if (a1dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                nr7.f(i2).n(this, i4);
                nr7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(a1dVar);
                return;
            }
            vd4.H(i2);
            e.postRunnable(new pxc(this, a1dVar, vd4.L(a1dVar.e, null, true, true), (byte) 4));
        }
    }

    public final void e(a1d a1dVar) {
        boolean z = a1dVar.g;
        String str = a1dVar.b;
        if (!z && str.equals(a1dVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                a1dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new fxa(this, a1dVar, (byte) 27));
                return;
            }
        }
        a(a1dVar, null);
    }
}
