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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class c1d implements kr7 {
    public static final aq3 e = new aq3("wallpaperMaskQueue", true);
    public static final c1d[] f = new c1d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public c1d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(b1d b1dVar, r0d r0dVar) {
        pl5 pl5Var = b1dVar.a;
        ArrayList arrayList = b1dVar.d;
        String a = pl5Var.a();
        HashMap hashMap = this.d;
        if (r0dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((vhc) arrayList.get(i)).a(r0dVar);
        }
    }

    public final void c(b1d b1dVar) {
        int i = this.a;
        ud4.H(i);
        File L = ud4.L(b1dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new pxc(this, b1dVar, L, (byte) 5));
            return;
        }
        String s = ud4.s(null, b1dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            or7.f(i).a(this, or7.Y1);
            or7.f(i).a(this, or7.Z1);
        }
        hashMap.put(s, b1dVar);
        ud4 H = ud4.H(i);
        iq5 b = iq5.b(b1dVar.e);
        Object obj = b1dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, vhc vhcVar) {
        pl5 c = pl5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            vhcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        b1d b1dVar = (b1d) hashMap.get(a);
        if (b1dVar != null) {
            b1dVar.d.add(vhcVar);
            return;
        }
        b1d b1dVar2 = new b1d(c, str);
        b1dVar2.c = z ? str : null;
        b1dVar2.e = document;
        b1dVar2.f = obj;
        b1dVar2.d.add(vhcVar);
        hashMap.put(a, b1dVar2);
        e.postRunnable(new ruc(this, str, c, b1dVar2, (byte) 6));
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.Z1;
        int i4 = or7.Y1;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            b1d b1dVar = (b1d) hashMap.remove(str);
            if (b1dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                or7.f(i2).n(this, i4);
                or7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(b1dVar);
                return;
            }
            ud4.H(i2);
            e.postRunnable(new pxc(this, b1dVar, ud4.L(b1dVar.e, null, true, true), (byte) 5));
        }
    }

    public final void e(b1d b1dVar) {
        boolean z = b1dVar.g;
        String str = b1dVar.b;
        if (!z && str.equals(b1dVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                b1dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new gxa(this, b1dVar, (byte) 27));
                return;
            }
        }
        a(b1dVar, null);
    }
}
