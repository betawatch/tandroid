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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kjd implements f38 {
    public static final qv3 e = new qv3("wallpaperMaskQueue", true);
    public static final kjd[] f = new kjd[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public kjd(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(jjd jjdVar, xid xidVar) {
        av5 av5Var = jjdVar.a;
        ArrayList arrayList = jjdVar.d;
        String a = av5Var.a();
        HashMap hashMap = this.d;
        if (xidVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((kyc) arrayList.get(i)).a(xidVar);
        }
    }

    public final void c(jjd jjdVar) {
        int i = this.a;
        ok4.I(i);
        File M = ok4.M(jjdVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new d0d(this, jjdVar, M, (byte) 23));
            return;
        }
        String t = ok4.t(null, jjdVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            j38.f(i).a(this, j38.a2);
            j38.f(i).a(this, j38.b2);
        }
        hashMap.put(t, jjdVar);
        ok4 I = ok4.I(i);
        xz5 b = xz5.b(jjdVar.e);
        Object obj = jjdVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, kyc kycVar) {
        av5 c = av5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            kycVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        jjd jjdVar = (jjd) hashMap.get(a);
        if (jjdVar != null) {
            jjdVar.d.add(kycVar);
            return;
        }
        jjd jjdVar2 = new jjd(c, str);
        jjdVar2.c = z ? str : null;
        jjdVar2.e = document;
        jjdVar2.f = obj;
        jjdVar2.d.add(kycVar);
        hashMap.put(a, jjdVar2);
        e.postRunnable(new h9d(this, str, c, jjdVar2, (byte) 8));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.b2;
        int i4 = j38.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            jjd jjdVar = (jjd) hashMap.remove(str);
            if (jjdVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                j38.f(i2).n(this, i4);
                j38.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(jjdVar);
                return;
            }
            ok4.I(i2);
            e.postRunnable(new d0d(this, jjdVar, ok4.M(jjdVar.e, null, true, true), (byte) 23));
        }
    }

    public final void e(jjd jjdVar) {
        boolean z = jjdVar.g;
        String str = jjdVar.b;
        if (!z && str.equals(jjdVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                jjdVar.g = true;
                TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_getWallPaper, new e9d(this, jjdVar, (byte) 2));
                return;
            }
        }
        a(jjdVar, null);
    }
}
