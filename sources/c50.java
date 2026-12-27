// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c50 implements uoh {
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
                this.b = nud.a;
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

    public static boolean g(wec wecVar, wec wecVar2) {
        d6c d6cVar;
        if (wecVar == null || wecVar2 == null) {
            return wecVar == wecVar2;
        }
        d6c d6cVar2 = wecVar.rect;
        return d6cVar2 != null && (d6cVar = wecVar2.rect) != null && d6cVar2.x == d6cVar.x && d6cVar2.y == d6cVar.y && d6cVar2.w == d6cVar.w && d6cVar2.h == d6cVar.h;
    }

    public static boolean h(zec zecVar, zec zecVar2) {
        if ((zecVar instanceof efc) && (zecVar2 instanceof efc)) {
            efc efcVar = (efc) zecVar;
            efc efcVar2 = (efc) zecVar2;
            return g(efcVar.primary, efcVar2.primary) && g(efcVar.secondary, efcVar2.secondary);
        }
        if ((zecVar instanceof afc) && (zecVar2 instanceof afc)) {
            afc afcVar = (afc) zecVar;
            afc afcVar2 = (afc) zecVar2;
            return afcVar.swapped == afcVar2.swapped && afcVar.pip == afcVar2.pip;
        }
        if ((zecVar instanceof dfc) && (zecVar2 instanceof dfc)) {
            xec xecVar = ((dfc) zecVar).shape;
            return xecVar != null && xecVar == ((dfc) zecVar2).shape;
        }
        if ((zecVar instanceof bfc) && (zecVar2 instanceof bfc)) {
            bfc bfcVar = (bfc) zecVar;
            bfc bfcVar2 = (bfc) zecVar2;
            return bfcVar.left == bfcVar2.left && bfcVar.bottom == bfcVar2.bottom;
        }
        if (!(zecVar instanceof cfc) || !(zecVar2 instanceof cfc)) {
            return false;
        }
        cfc cfcVar = (cfc) zecVar;
        cfc cfcVar2 = (cfc) zecVar2;
        return cfcVar.x == cfcVar2.x && cfcVar.y == cfcVar2.y;
    }

    public final d50 a() {
        Object obj;
        if (!((nud) this.b).p() && (obj = this.c) != null) {
            v2h.f(((nud) this.b).b(obj) != -1);
        }
        return new d50(this);
    }

    public final synchronized vec b(int i, int i2) {
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new ev7((byte) 23));
        zec[] zecVarArr = new zec[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            b4a b4aVar = (b4a) arrayList.get(i3);
            zec zecVar = b4aVar.d;
            char c = zecVar instanceof efc ? (char) 0 : zecVar instanceof afc ? (char) 1 : zecVar instanceof dfc ? (char) 2 : (char) 3;
            zec zecVar2 = zecVarArr[c];
            zec zecVar3 = zecVar2;
            if (zecVar2 == null) {
                if (c == 1) {
                    zecVar3 = new afc();
                } else if (c != 2) {
                    zecVar3 = c != 3 ? null : new bfc();
                } else {
                    dfc dfcVar = new dfc();
                    dfcVar.shape = xec.a;
                    zecVar3 = dfcVar;
                }
            }
            if (zecVar3 == null || !h(zecVar3, b4aVar.d) || (b4aVar.c && zecVarArr[c] != null && !zArr[c])) {
                zecVarArr[c] = b4aVar.d;
                zArr[c] = b4aVar.c;
                arrayList2.add(b4aVar);
                if (c == 0) {
                    efc efcVar = (efc) b4aVar.d;
                    wec wecVar = efcVar.primary;
                    d6c d6cVar = wecVar != null ? wecVar.rect : null;
                    if (efcVar.secondary == null && d6cVar != null && d6cVar.x == 0 && d6cVar.y == 0 && d6cVar.w == i * 10 && d6cVar.h == i2 * 10) {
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
                if (((b4a) arrayList2.get(i4)).d instanceof cfc) {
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
        vec vecVar = new vec();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            b4a b4aVar2 = (b4a) arrayList2.get(i5);
            yec yecVar = new yec();
            yecVar.pts = (b4aVar2.b * 90000) / 1000000;
            yecVar.instant = b4aVar2.c;
            yecVar.data = b4aVar2.d;
            vecVar.events.add(yecVar);
        }
        return vecVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new ev7((byte) 23));
        b4a[] b4aVarArr = new b4a[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            b4a b4aVar = (b4a) arrayList.get(i);
            long j3 = b4aVar.b;
            if (j3 <= j) {
                zec zecVar = b4aVar.d;
                if (zecVar instanceof efc) {
                    c = 0;
                } else if (!(zecVar instanceof afc)) {
                    c = zecVar instanceof dfc ? (char) 2 : (char) 3;
                }
                b4aVarArr[c] = b4aVar;
            } else if (j3 < j2) {
                b4aVar.b = j3 - j;
                arrayList2.add(b4aVar);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            b4a b4aVar2 = b4aVarArr[i2];
            if (b4aVar2 != null) {
                ((ArrayList) this.c).add(new b4a(0L, true, b4aVar2.d));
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
                b4a b4aVar = (b4a) ((ArrayList) this.b).get(i);
                if (b4aVar.a <= j) {
                    b4aVar.b = min;
                    ((ArrayList) this.c).add(b4aVar);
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

    @Override // uoh
    public final rz zza() {
        axg axgVar = (axg) this.b;
        rfh rfhVar = (rfh) this.c;
        long j = this.a;
        f0e f0eVar = new f0e((byte) 4);
        f0eVar.d = afh.b;
        ymf ymfVar = new ymf((byte) 17);
        ymfVar.d = axgVar.e.a();
        ymfVar.b = rfhVar;
        ymfVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        f0eVar.f = new plh(ymfVar);
        return new rz(f0eVar, 0);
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
