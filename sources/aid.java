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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class aid implements r28 {
    public static final ov3 e = new ov3("wallpaperMaskQueue", true);
    public static final aid[] f = new aid[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public aid(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(zhd zhdVar, ohd ohdVar) {
        wu5 wu5Var = zhdVar.a;
        ArrayList arrayList = zhdVar.d;
        String a = wu5Var.a();
        HashMap hashMap = this.d;
        if (ohdVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cxc) arrayList.get(i)).a(ohdVar);
        }
    }

    public final void c(zhd zhdVar) {
        int i = this.a;
        mk4.I(i);
        File M = mk4.M(zhdVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new l1d(this, zhdVar, M, (byte) 20));
            return;
        }
        String t = mk4.t(null, zhdVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            v28.f(i).a(this, v28.a2);
            v28.f(i).a(this, v28.b2);
        }
        hashMap.put(t, zhdVar);
        mk4 I = mk4.I(i);
        tz5 b = tz5.b(zhdVar.e);
        Object obj = zhdVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, cxc cxcVar) {
        wu5 c = wu5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            cxcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        zhd zhdVar = (zhd) hashMap.get(a);
        if (zhdVar != null) {
            zhdVar.d.add(cxcVar);
            return;
        }
        zhd zhdVar2 = new zhd(c, str);
        zhdVar2.c = z ? str : null;
        zhdVar2.e = document;
        zhdVar2.f = obj;
        zhdVar2.d.add(cxcVar);
        hashMap.put(a, zhdVar2);
        e.postRunnable(new u7d(this, str, c, zhdVar2, (byte) 9));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.b2;
        int i4 = v28.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            zhd zhdVar = (zhd) hashMap.remove(str);
            if (zhdVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                v28.f(i2).n(this, i4);
                v28.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(zhdVar);
                return;
            }
            mk4.I(i2);
            e.postRunnable(new l1d(this, zhdVar, mk4.M(zhdVar.e, null, true, true), (byte) 20));
        }
    }

    public final void e(zhd zhdVar) {
        boolean z = zhdVar.g;
        String str = zhdVar.b;
        if (!z && str.equals(zhdVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                zhdVar.g = true;
                TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_getWallPaper, new s7d(this, zhdVar, (byte) 2));
                return;
            }
        }
        a(zhdVar, null);
    }
}
