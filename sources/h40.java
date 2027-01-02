// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h40 implements ori {
    public long a;
    public Object b;
    public Object c;

    public h40(byte b) {
        switch (b) {
            case 3:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.a = -1L;
                break;
            default:
                this.a = 0L;
                this.b = dze.a;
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

    public static h40 f(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new h40(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new h40(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public static boolean g(yad yadVar, yad yadVar2) {
        qqc qqcVar;
        if (yadVar == null || yadVar2 == null) {
            return yadVar == yadVar2;
        }
        qqc qqcVar2 = yadVar.rect;
        return qqcVar2 != null && (qqcVar = yadVar2.rect) != null && qqcVar2.x == qqcVar.x && qqcVar2.y == qqcVar.y && qqcVar2.w == qqcVar.w && qqcVar2.h == qqcVar.h;
    }

    public static boolean h(bbd bbdVar, bbd bbdVar2) {
        if ((bbdVar instanceof gbd) && (bbdVar2 instanceof gbd)) {
            gbd gbdVar = (gbd) bbdVar;
            gbd gbdVar2 = (gbd) bbdVar2;
            return g(gbdVar.primary, gbdVar2.primary) && g(gbdVar.secondary, gbdVar2.secondary);
        }
        if ((bbdVar instanceof cbd) && (bbdVar2 instanceof cbd)) {
            cbd cbdVar = (cbd) bbdVar;
            cbd cbdVar2 = (cbd) bbdVar2;
            return cbdVar.swapped == cbdVar2.swapped && cbdVar.pip == cbdVar2.pip;
        }
        if ((bbdVar instanceof fbd) && (bbdVar2 instanceof fbd)) {
            zad zadVar = ((fbd) bbdVar).shape;
            return zadVar != null && zadVar == ((fbd) bbdVar2).shape;
        }
        if ((bbdVar instanceof dbd) && (bbdVar2 instanceof dbd)) {
            dbd dbdVar = (dbd) bbdVar;
            dbd dbdVar2 = (dbd) bbdVar2;
            return dbdVar.left == dbdVar2.left && dbdVar.bottom == dbdVar2.bottom;
        }
        if (!(bbdVar instanceof ebd) || !(bbdVar2 instanceof ebd)) {
            return false;
        }
        ebd ebdVar = (ebd) bbdVar;
        ebd ebdVar2 = (ebd) bbdVar2;
        return ebdVar.x == ebdVar2.x && ebdVar.y == ebdVar2.y;
    }

    public final i40 a() {
        Object obj;
        if (!((dze) this.b).p() && (obj = this.c) != null) {
            d7i.f(((dze) this.b).b(obj) != -1);
        }
        return new i40(this);
    }

    public final synchronized xad b(int i, int i2) {
        ArrayList arrayList = new ArrayList((ArrayList) this.c);
        Collections.sort(arrayList, new pe7((byte) 27));
        bbd[] bbdVarArr = new bbd[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            gn9 gn9Var = (gn9) arrayList.get(i3);
            bbd bbdVar = gn9Var.d;
            char c = bbdVar instanceof gbd ? (char) 0 : bbdVar instanceof cbd ? (char) 1 : bbdVar instanceof fbd ? (char) 2 : (char) 3;
            bbd bbdVar2 = bbdVarArr[c];
            bbd bbdVar3 = bbdVar2;
            if (bbdVar2 == null) {
                if (c == 1) {
                    bbdVar3 = new cbd();
                } else if (c != 2) {
                    bbdVar3 = c != 3 ? null : new dbd();
                } else {
                    fbd fbdVar = new fbd();
                    fbdVar.shape = zad.a;
                    bbdVar3 = fbdVar;
                }
            }
            if (bbdVar3 == null || !h(bbdVar3, gn9Var.d) || (gn9Var.c && bbdVarArr[c] != null && !zArr[c])) {
                bbdVarArr[c] = gn9Var.d;
                zArr[c] = gn9Var.c;
                arrayList2.add(gn9Var);
                if (c == 0) {
                    gbd gbdVar = (gbd) gn9Var.d;
                    yad yadVar = gbdVar.primary;
                    qqc qqcVar = yadVar != null ? yadVar.rect : null;
                    if (gbdVar.secondary == null && qqcVar != null && qqcVar.x == 0 && qqcVar.y == 0 && qqcVar.w == i * 10 && qqcVar.h == i2 * 10) {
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
                if (((gn9) arrayList2.get(i4)).d instanceof ebd) {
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
        xad xadVar = new xad();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            gn9 gn9Var2 = (gn9) arrayList2.get(i5);
            abd abdVar = new abd();
            abdVar.pts = (gn9Var2.b * 90000) / 1000000;
            abdVar.instant = gn9Var2.c;
            abdVar.data = gn9Var2.d;
            xadVar.events.add(abdVar);
        }
        return xadVar;
    }

    public final synchronized void d(long j, long j2) {
        ArrayList arrayList;
        ((ArrayList) this.b).clear();
        Collections.sort((ArrayList) this.c, new pe7((byte) 27));
        gn9[] gn9VarArr = new gn9[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = ((ArrayList) this.c).size();
            arrayList = (ArrayList) this.c;
            char c = 1;
            if (i >= size) {
                break;
            }
            gn9 gn9Var = (gn9) arrayList.get(i);
            long j3 = gn9Var.b;
            if (j3 <= j) {
                bbd bbdVar = gn9Var.d;
                if (bbdVar instanceof gbd) {
                    c = 0;
                } else if (!(bbdVar instanceof cbd)) {
                    c = bbdVar instanceof fbd ? (char) 2 : (char) 3;
                }
                gn9VarArr[c] = gn9Var;
            } else if (j3 < j2) {
                gn9Var.b = j3 - j;
                arrayList2.add(gn9Var);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            gn9 gn9Var2 = gn9VarArr[i2];
            if (gn9Var2 != null) {
                ((ArrayList) this.c).add(new gn9(0L, true, gn9Var2.d));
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
                gn9 gn9Var = (gn9) ((ArrayList) this.b).get(i);
                if (gn9Var.a <= j) {
                    gn9Var.b = min;
                    ((ArrayList) this.c).add(gn9Var);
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

    @Override // ori
    public final xy zza() {
        xzh xzhVar = (xzh) this.b;
        oii oiiVar = (oii) this.c;
        long j = this.a;
        s4f s4fVar = new s4f((byte) 4);
        s4fVar.d = xhi.b;
        mlf mlfVar = new mlf((byte) 28);
        mlfVar.d = xzhVar.e.a();
        mlfVar.b = oiiVar;
        mlfVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        s4fVar.f = new koi(mlfVar);
        return new xy(s4fVar, 0);
    }

    public /* synthetic */ h40(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }

    public h40(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }
}
