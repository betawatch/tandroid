// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c50 implements jqh {
    public long a;
    public Object b;
    public Object c;

    public c50(byte b) {
        switch (b) {
            case 3:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.a = -1L;
                break;
            default:
                this.a = 0L;
                this.b = awd.a;
                this.c = null;
                break;
        }
    }

    public static String c(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static c50 f(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new c50(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new c50(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public static boolean g(egc egcVar, egc egcVar2) {
        l7c l7cVar;
        if (egcVar == null || egcVar2 == null) {
            return egcVar == egcVar2;
        }
        l7c l7cVar2 = egcVar.rect;
        return l7cVar2 != null && (l7cVar = egcVar2.rect) != null && l7cVar2.x == l7cVar.x && l7cVar2.y == l7cVar.y && l7cVar2.w == l7cVar.w && l7cVar2.h == l7cVar.h;
    }

    public static boolean h(hgc hgcVar, hgc hgcVar2) {
        if ((hgcVar instanceof mgc) && (hgcVar2 instanceof mgc)) {
            mgc mgcVar = (mgc) hgcVar;
            mgc mgcVar2 = (mgc) hgcVar2;
            return g(mgcVar.primary, mgcVar2.primary) && g(mgcVar.secondary, mgcVar2.secondary);
        }
        if ((hgcVar instanceof igc) && (hgcVar2 instanceof igc)) {
            igc igcVar = (igc) hgcVar;
            igc igcVar2 = (igc) hgcVar2;
            return igcVar.swapped == igcVar2.swapped && igcVar.pip == igcVar2.pip;
        }
        if ((hgcVar instanceof lgc) && (hgcVar2 instanceof lgc)) {
            fgc fgcVar = ((lgc) hgcVar).shape;
            return fgcVar != null && fgcVar == ((lgc) hgcVar2).shape;
        }
        if ((hgcVar instanceof jgc) && (hgcVar2 instanceof jgc)) {
            jgc jgcVar = (jgc) hgcVar;
            jgc jgcVar2 = (jgc) hgcVar2;
            return jgcVar.left == jgcVar2.left && jgcVar.bottom == jgcVar2.bottom;
        }
        if (!(hgcVar instanceof kgc) || !(hgcVar2 instanceof kgc)) {
            return false;
        }
        kgc kgcVar = (kgc) hgcVar;
        kgc kgcVar2 = (kgc) hgcVar2;
        return kgcVar.x == kgcVar2.x && kgcVar.y == kgcVar2.y;
    }

    public final d50 a() {
        Object obj;
        if (!((awd) this.b).p() && (obj = this.c) != null) {
            i4h.f(((awd) this.b).b(obj) != -1);
        }
        return new d50(this);
    }

    public final synchronized dgc b(int i, int i2) {
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new sv7((byte) 23));
        hgc[] hgcVarArr = new hgc[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            a5a a5aVar = (a5a) arrayList.get(i3);
            hgc hgcVar = a5aVar.d;
            char c = hgcVar instanceof mgc ? (char) 0 : hgcVar instanceof igc ? (char) 1 : hgcVar instanceof lgc ? (char) 2 : (char) 3;
            hgc hgcVar2 = hgcVarArr[c];
            hgc hgcVar3 = hgcVar2;
            if (hgcVar2 == null) {
                if (c == 1) {
                    hgcVar3 = new igc();
                } else if (c != 2) {
                    hgcVar3 = c != 3 ? null : new jgc();
                } else {
                    lgc lgcVar = new lgc();
                    lgcVar.shape = fgc.a;
                    hgcVar3 = lgcVar;
                }
            }
            if (hgcVar3 == null || !h(hgcVar3, a5aVar.d) || (a5aVar.c && hgcVarArr[c] != null && !zArr[c])) {
                hgcVarArr[c] = a5aVar.d;
                zArr[c] = a5aVar.c;
                arrayList2.add(a5aVar);
                if (c == 0) {
                    mgc mgcVar = (mgc) a5aVar.d;
                    egc egcVar = mgcVar.primary;
                    l7c l7cVar = egcVar != null ? egcVar.rect : null;
                    if (mgcVar.secondary == null && l7cVar != null && l7cVar.x == 0 && l7cVar.y == 0 && l7cVar.w == i * 10 && l7cVar.h == i2 * 10) {
                    }
                }
                z = false;
            }
            i3++;
        }
        if (z) {
            return null;
        }
        while (arrayList2.size() > 1024) {
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            while (i4 < arrayList2.size() && arrayList2.size() > 1024) {
                if (((a5a) arrayList2.get(i4)).d instanceof kgc) {
                    if (z3) {
                        arrayList2.remove(i4);
                        i4--;
                        z2 = true;
                    }
                    z3 = !z3;
                }
                i4++;
            }
            if (!z2) {
                break;
            }
        }
        dgc dgcVar = new dgc();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            a5a a5aVar2 = (a5a) arrayList2.get(i5);
            ggc ggcVar = new ggc();
            ggcVar.pts = (a5aVar2.b * 90000) / 1000000;
            ggcVar.instant = a5aVar2.c;
            ggcVar.data = a5aVar2.d;
            dgcVar.events.add(ggcVar);
        }
        return dgcVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new sv7((byte) 23));
        a5a[] a5aVarArr = new a5a[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            a5a a5aVar = (a5a) arrayList.get(i);
            long j3 = a5aVar.b;
            if (j3 <= j) {
                hgc hgcVar = a5aVar.d;
                if (hgcVar instanceof mgc) {
                    c = 0;
                } else if (!(hgcVar instanceof igc)) {
                    c = hgcVar instanceof lgc ? (char) 2 : (char) 3;
                }
                a5aVarArr[c] = a5aVar;
            } else if (j3 < j2) {
                a5aVar.b = j3 - j;
                arrayList2.add(a5aVar);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            a5a a5aVar2 = a5aVarArr[i2];
            if (a5aVar2 != null) {
                ((ArrayList) this.c).add(new a5a(0L, true, a5aVar2.d));
            }
        }
        ((ArrayList) this.c).addAll(arrayList2);
    }

    public final synchronized void e(long j, long j2) {
        if (!((ArrayList) this.b).isEmpty()) {
            long j3 = this.a;
            long min = (j3 < 0 || j2 <= j3) ? j2 : j2 - Math.min((j2 - j3) / 2, 8000L);
            int i = 0;
            while (i < ((ArrayList) this.b).size()) {
                a5a a5aVar = (a5a) ((ArrayList) this.b).get(i);
                if (a5aVar.a <= j) {
                    a5aVar.b = min;
                    ((ArrayList) this.c).add(a5aVar);
                    ((ArrayList) this.b).remove(i);
                    i--;
                }
                i++;
            }
        }
        this.a = j2;
    }

    public final synchronized void i() {
        ((ArrayList) this.b).clear();
        this.a = -1L;
    }

    public final synchronized void j() {
        ((ArrayList) this.b).clear();
    }

    @Override // jqh
    public final rz zza() {
        pyg pygVar = (pyg) this.b;
        ghh ghhVar = (ghh) this.c;
        long j = this.a;
        r1e r1eVar = new r1e((byte) 4);
        r1eVar.d = pgh.b;
        nof nofVar = new nof((byte) 17);
        nofVar.d = pygVar.e.a();
        nofVar.b = ghhVar;
        nofVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        r1eVar.f = new enh(nofVar);
        return new rz(r1eVar, 0);
    }

    public /* synthetic */ c50(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }

    public c50(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }
}
