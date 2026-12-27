// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class c1f implements m28 {
    public static final jv3 e = new jv3("wallpaperMaskQueue", true);
    public static final c1f[] f = new c1f[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public c1f(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(b1f b1fVar, q0f q0fVar) {
        pu5 pu5Var = b1fVar.a;
        ArrayList arrayList = b1fVar.d;
        String a = pu5Var.a();
        HashMap hashMap = this.d;
        if (q0fVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ege) arrayList.get(i)).a(q0fVar);
        }
    }

    public final void c(b1f b1fVar) {
        int i = this.a;
        gk4.I(i);
        File M = gk4.M(b1fVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new nke(this, b1fVar, M, (byte) 20));
            return;
        }
        String t = gk4.t(null, b1fVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            q28.f(i).a(this, q28.a2);
            q28.f(i).a(this, q28.b2);
        }
        hashMap.put(t, b1fVar);
        gk4 I = gk4.I(i);
        mz5 b = mz5.b(b1fVar.e);
        Object obj = b1fVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, ege egeVar) {
        pu5 c = pu5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            egeVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        b1f b1fVar = (b1f) hashMap.get(a);
        if (b1fVar != null) {
            b1fVar.d.add(egeVar);
            return;
        }
        b1f b1fVar2 = new b1f(c, str);
        b1fVar2.c = z ? str : null;
        b1fVar2.e = document;
        b1fVar2.f = obj;
        b1fVar2.d.add(egeVar);
        hashMap.put(a, b1fVar2);
        e.postRunnable(new zqe(this, str, c, b1fVar2, (byte) 8));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.b2;
        int i4 = q28.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            b1f b1fVar = (b1f) hashMap.remove(str);
            if (b1fVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                q28.f(i2).n(this, i4);
                q28.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(b1fVar);
                return;
            }
            gk4.I(i2);
            e.postRunnable(new nke(this, b1fVar, gk4.M(b1fVar.e, null, true, true), (byte) 20));
        }
    }

    public final void e(b1f b1fVar) {
        boolean z = b1fVar.g;
        String str = b1fVar.b;
        if (!z && str.equals(b1fVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                b1fVar.g = true;
                trc trcVar = new trc();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                trcVar.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(trcVar, new wqe(this, b1fVar, (byte) 2));
                return;
            }
        }
        a(b1fVar, null);
    }
}
