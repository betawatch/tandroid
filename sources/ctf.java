// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ctf implements uv7 {
    public static final js3 e = new js3("wallpaperMaskQueue", true);
    public static final ctf[] f = new ctf[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public ctf(int i) {
        this.a = i;
    }

    public static String b(s1d s1dVar) {
        if (!TextUtils.isEmpty(s1dVar.slug)) {
            return s1dVar.slug;
        }
        return "id" + s1dVar.id;
    }

    public final void a(btf btfVar, qsf qsfVar) {
        cp5 cp5Var = btfVar.a;
        ArrayList arrayList = btfVar.d;
        String a = cp5Var.a();
        HashMap hashMap = this.d;
        if (qsfVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((d8f) arrayList.get(i)).a(qsfVar);
        }
    }

    public final void c(btf btfVar) {
        int i = this.a;
        og4.I(i);
        File M = og4.M(btfVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new ocf(this, btfVar, M, (byte) 20));
            return;
        }
        String t = og4.t(null, btfVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            yv7.f(i).a(this, yv7.a2);
            yv7.f(i).a(this, yv7.b2);
        }
        hashMap.put(t, btfVar);
        og4 I = og4.I(i);
        yt5 b = yt5.b(btfVar.e);
        Object obj = btfVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, d8f d8fVar) {
        cp5 c = cp5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            d8fVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        btf btfVar = (btf) hashMap.get(a);
        if (btfVar != null) {
            btfVar.d.add(d8fVar);
            return;
        }
        btf btfVar2 = new btf(c, str);
        btfVar2.c = z ? str : null;
        btfVar2.e = document;
        btfVar2.f = obj;
        btfVar2.d.add(d8fVar);
        hashMap.put(a, btfVar2);
        e.postRunnable(new djf(this, str, c, btfVar2, (byte) 8));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.b2;
        int i4 = yv7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            btf btfVar = (btf) hashMap.remove(str);
            if (btfVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                yv7.f(i2).n(this, i4);
                yv7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(btfVar);
                return;
            }
            og4.I(i2);
            e.postRunnable(new ocf(this, btfVar, og4.M(btfVar.e, null, true, true), (byte) 20));
        }
    }

    public final void e(btf btfVar) {
        boolean z = btfVar.g;
        String str = btfVar.b;
        if (!z && str.equals(btfVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                btfVar.g = true;
                gld gldVar = new gld();
                l9c l9cVar = new l9c();
                l9cVar.slug = str;
                gldVar.wallpaper = l9cVar;
                ConnectionsManager.getInstance(this.a).sendRequest(gldVar, new xif(this, btfVar, (byte) 2));
                return;
            }
        }
        a(btfVar, null);
    }
}
