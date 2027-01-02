// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n4g implements fq7 {
    public static final lp3 e = new lp3("wallpaperMaskQueue", true);
    public static final n4g[] f = new n4g[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public n4g(int i) {
        this.a = i;
    }

    public static String b(mbd mbdVar) {
        if (!TextUtils.isEmpty(mbdVar.slug)) {
            return mbdVar.slug;
        }
        return "id" + mbdVar.id;
    }

    public final void a(m4g m4gVar, b4g b4gVar) {
        ck5 ck5Var = m4gVar.a;
        ArrayList arrayList = m4gVar.d;
        String a = ck5Var.a();
        HashMap hashMap = this.d;
        if (b4gVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((xjf) arrayList.get(i)).a(b4gVar);
        }
    }

    public final void c(m4g m4gVar) {
        int i = this.a;
        sc4.I(i);
        File M = sc4.M(m4gVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new gmf(this, m4gVar, M, (byte) 22));
            return;
        }
        String t = sc4.t(null, m4gVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            jq7.f(i).a(this, jq7.a2);
            jq7.f(i).a(this, jq7.b2);
        }
        hashMap.put(t, m4gVar);
        sc4 I = sc4.I(i);
        vo5 b = vo5.b(m4gVar.e);
        Object obj = m4gVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, dsb dsbVar, Object obj, xjf xjfVar) {
        ck5 c = ck5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            xjfVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        m4g m4gVar = (m4g) hashMap.get(a);
        if (m4gVar != null) {
            m4gVar.d.add(xjfVar);
            return;
        }
        m4g m4gVar2 = new m4g(c, str);
        m4gVar2.c = z ? str : null;
        m4gVar2.e = dsbVar;
        m4gVar2.f = obj;
        m4gVar2.d.add(xjfVar);
        hashMap.put(a, m4gVar2);
        e.postRunnable(new muf((Object) this, (Object) str, (Object) c, (Object) m4gVar2, (byte) 10));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.b2;
        int i4 = jq7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            m4g m4gVar = (m4g) hashMap.remove(str);
            if (m4gVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                jq7.f(i2).n(this, i4);
                jq7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(m4gVar);
                return;
            }
            sc4.I(i2);
            e.postRunnable(new gmf(this, m4gVar, sc4.M(m4gVar.e, null, true, true), (byte) 22));
        }
    }

    public final void e(m4g m4gVar) {
        boolean z = m4gVar.g;
        String str = m4gVar.b;
        if (!z && str.equals(m4gVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                m4gVar.g = true;
                ixd ixdVar = new ixd();
                q6c q6cVar = new q6c();
                q6cVar.slug = str;
                ixdVar.wallpaper = q6cVar;
                ConnectionsManager.getInstance(this.a).sendRequest(ixdVar, new huf(this, m4gVar, (byte) 3));
                return;
            }
        }
        a(m4gVar, null);
    }
}
