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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class qyc implements kp7 {
    public static final bq3 e = new bq3("wallpaperMaskQueue", true);
    public static final qyc[] f = new qyc[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public qyc(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(pyc pycVar, fyc fycVar) {
        jk5 jk5Var = pycVar.a;
        ArrayList arrayList = pycVar.d;
        String a = jk5Var.a();
        HashMap hashMap = this.d;
        if (fycVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((rfc) arrayList.get(i)).a(fycVar);
        }
    }

    public final void c(pyc pycVar) {
        int i = this.a;
        ad4.G(i);
        File J = ad4.J(pycVar.e, null, true, true);
        if (J.exists()) {
            e.postRunnable(new c9c(this, pycVar, J, (byte) 29));
            return;
        }
        String r = ad4.r(null, pycVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            op7.f(i).a(this, op7.Y1);
            op7.f(i).a(this, op7.Z1);
        }
        hashMap.put(r, pycVar);
        ad4 G = ad4.G(i);
        ep5 b = ep5.b(pycVar.e);
        Object obj = pycVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        G.V(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, rfc rfcVar) {
        jk5 c = jk5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            rfcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        pyc pycVar = (pyc) hashMap.get(a);
        if (pycVar != null) {
            pycVar.d.add(rfcVar);
            return;
        }
        pyc pycVar2 = new pyc(c, str);
        pycVar2.c = z ? str : null;
        pycVar2.e = document;
        pycVar2.f = obj;
        pycVar2.d.add(rfcVar);
        hashMap.put(a, pycVar2);
        e.postRunnable(new msc(this, str, c, pycVar2, (byte) 5));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.Z1;
        int i4 = op7.Y1;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            pyc pycVar = (pyc) hashMap.remove(str);
            if (pycVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                op7.f(i2).n(this, i4);
                op7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(pycVar);
                return;
            }
            ad4.G(i2);
            e.postRunnable(new c9c(this, pycVar, ad4.J(pycVar.e, null, true, true), (byte) 29));
        }
    }

    public final void e(pyc pycVar) {
        boolean z = pycVar.g;
        String str = pycVar.b;
        if (!z && str.equals(pycVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                pycVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new dva(this, pycVar, (byte) 27));
                return;
            }
        }
        a(pycVar, null);
    }
}
