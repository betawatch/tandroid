// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class q4g implements ss7 {
    public static final uq3 e = new uq3("wallpaperMaskQueue", true);
    public static final q4g[] f = new q4g[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public q4g(int i) {
        this.a = i;
    }

    public static String b(ibd ibdVar) {
        if (!TextUtils.isEmpty(ibdVar.slug)) {
            return ibdVar.slug;
        }
        return "id" + ibdVar.id;
    }

    public final void a(p4g p4gVar, e4g e4gVar) {
        am5 am5Var = p4gVar.a;
        ArrayList arrayList = p4gVar.d;
        String a = am5Var.a();
        HashMap hashMap = this.d;
        if (e4gVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((yjf) arrayList.get(i)).a(e4gVar);
        }
    }

    public final void c(p4g p4gVar) {
        int i = this.a;
        le4.I(i);
        File M = le4.M(p4gVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new gmf(this, p4gVar, M, (byte) 22));
            return;
        }
        String t = le4.t(null, p4gVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ws7.f(i).a(this, ws7.a2);
            ws7.f(i).a(this, ws7.b2);
        }
        hashMap.put(t, p4gVar);
        le4 I = le4.I(i);
        tq5 c = tq5.c(p4gVar.e);
        Object obj = p4gVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(c, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, yjf yjfVar) {
        am5 c = am5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            yjfVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        p4g p4gVar = (p4g) hashMap.get(a);
        if (p4gVar != null) {
            p4gVar.d.add(yjfVar);
            return;
        }
        p4g p4gVar2 = new p4g(c, str);
        p4gVar2.c = z ? str : null;
        p4gVar2.e = document;
        p4gVar2.f = obj;
        p4gVar2.d.add(yjfVar);
        hashMap.put(a, p4gVar2);
        e.postRunnable(new ouf((Object) this, (Object) str, (Object) c, (Object) p4gVar2, (byte) 10));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.b2;
        int i4 = ws7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            p4g p4gVar = (p4g) hashMap.remove(str);
            if (p4gVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ws7.f(i2).n(this, i4);
                ws7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(p4gVar);
                return;
            }
            le4.I(i2);
            e.postRunnable(new gmf(this, p4gVar, le4.M(p4gVar.e, null, true, true), (byte) 22));
        }
    }

    public final void e(p4g p4gVar) {
        boolean z = p4gVar.g;
        String str = p4gVar.b;
        if (!z && str.equals(p4gVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                p4gVar.g = true;
                dxd dxdVar = new dxd();
                g8c g8cVar = new g8c();
                g8cVar.slug = str;
                dxdVar.wallpaper = g8cVar;
                ConnectionsManager.getInstance(this.a).sendRequest(dxdVar, new juf(this, p4gVar, (byte) 3));
                return;
            }
        }
        a(p4gVar, null);
    }
}
