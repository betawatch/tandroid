// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static ikb a(int i, lzb lzbVar) {
        if (lzbVar == null) {
            return null;
        }
        ArrayList arrayList = gg7.w1(i).U1().b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ikb ikbVar = (ikb) obj;
            if ((lzbVar instanceof nzb) && (ikbVar instanceof kkb) && ((nzb) lzbVar).id == ((kkb) ikbVar).id) {
                return ikbVar;
            }
            if ((lzbVar instanceof pzb) && (ikbVar instanceof kkb) && TextUtils.equals(((pzb) lzbVar).slug, ((kkb) ikbVar).slug)) {
                return ikbVar;
            }
            if ((lzbVar instanceof mzb) && (ikbVar instanceof lkb) && TextUtils.equals(((mzb) lzbVar).tone, ((lkb) ikbVar).tone)) {
                return ikbVar;
            }
        }
        return null;
    }

    public static pd b(int i, long j) {
        pd pdVar;
        if (j == 0) {
            return null;
        }
        if (!nth.B(j)) {
            cw6 e0 = cw6.e0(i);
            e0.l();
            kzb kzbVar = (kzb) e0.u1.f(j);
            if (kzbVar != null) {
                pd pdVar2 = new pd();
                pdVar2.c = TextUtils.isEmpty(kzbVar.to_lang) ? null : kzbVar.to_lang;
                lzb d = d(kzbVar.tone);
                pdVar2.d = d;
                pdVar2.b = kzbVar.emojify;
                pdVar2.f = pdVar2.c == null ? 1 : 0;
                ikb a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = pdVar2.c;
                if (str2 != null) {
                    String A0 = paf.A0(paf.H0(str2, null, null));
                    if (str != null) {
                        A0 = zo6.o(str, " ", A0);
                    }
                    pdVar2.e = A0;
                } else {
                    if (str == null) {
                        str = rf6.M0(2131754960, null);
                    }
                    pdVar2.e = str;
                }
                if (pdVar2.b) {
                    pdVar2.e = c50.k(new StringBuilder(), pdVar2.e, " + Emoji");
                }
                return pdVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            pdVar = (pd) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    pdVar = new pd();
                    serializedData.readInt32(false);
                    pdVar.f = serializedData.readInt32(false);
                    pdVar.a = serializedData.readBool(false);
                    pdVar.b = serializedData.readBool(false);
                    pdVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    pdVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        pdVar.d = lzb.a(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, pdVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            pdVar = null;
            longSparseArray.put(j2, pdVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (pdVar == null) {
            return null;
        }
        if (pdVar.a || nth.B(j)) {
            return pdVar;
        }
        return null;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static lzb d(lzb lzbVar) {
        if (((lzbVar instanceof mzb) && TextUtils.isEmpty(((mzb) lzbVar).tone)) || (lzbVar instanceof ozb)) {
            return null;
        }
        return lzbVar;
    }

    public static void e(int i, long j, pd pdVar) {
        kzb kzbVar;
        if (j != 0) {
            byte b2 = 0;
            boolean z = pdVar != null && (pdVar.a || nth.B(j));
            pd pdVar2 = z ? pdVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (pdVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, pdVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (pdVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(pdVar2.f);
                    serializedData.writeBool(pdVar2.a);
                    serializedData.writeBool(pdVar2.b);
                    serializedData.writeBool(pdVar2.c != null);
                    String str = pdVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = pdVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    lzb d = d(pdVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (nth.B(j)) {
                return;
            }
            cw6 e0 = cw6.e0(i);
            if (pdVar == null || z) {
                kzbVar = null;
            } else {
                kzbVar = new kzb();
                kzbVar.tone = d(pdVar.d);
                kzbVar.to_lang = TextUtils.isEmpty(pdVar.c) ? null : pdVar.c;
                kzbVar.emojify = pdVar.b;
            }
            if (nth.B(j)) {
                return;
            }
            h4c n1 = e0.getMessagesController().n1(j);
            e0.l();
            kzb kzbVar2 = (kzb) e0.u1.f(j);
            kzb kzbVar3 = cw6.B0(kzbVar) ? null : kzbVar;
            if (cw6.k(kzbVar2, kzbVar3)) {
                return;
            }
            e0.H1(j, kzbVar3);
            e0e e0eVar = new e0e();
            e0eVar.peer = n1;
            e0eVar.style = kzbVar3;
            e0.getConnectionsManager().sendRequestTyped(e0eVar, new mc(b2), new pn3(e0, j, kzbVar3, kzbVar2));
        }
    }
}
