// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static afb a(int i, qxb qxbVar) {
        if (qxbVar == null) {
            return null;
        }
        ArrayList arrayList = rd7.w1(i).U1().b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            afb afbVar = (afb) obj;
            if ((qxbVar instanceof sxb) && (afbVar instanceof cfb) && ((sxb) qxbVar).id == ((cfb) afbVar).id) {
                return afbVar;
            }
            if ((qxbVar instanceof uxb) && (afbVar instanceof cfb) && TextUtils.equals(((uxb) qxbVar).slug, ((cfb) afbVar).slug)) {
                return afbVar;
            }
            if ((qxbVar instanceof rxb) && (afbVar instanceof dfb) && TextUtils.equals(((rxb) qxbVar).tone, ((dfb) afbVar).tone)) {
                return afbVar;
            }
        }
        return null;
    }

    public static pd b(int i, long j) {
        pd pdVar;
        if (j == 0) {
            return null;
        }
        if (!pth.B(j)) {
            ut6 e0 = ut6.e0(i);
            e0.l();
            pxb pxbVar = (pxb) e0.u1.f(j);
            if (pxbVar != null) {
                pd pdVar2 = new pd();
                pdVar2.c = TextUtils.isEmpty(pxbVar.to_lang) ? null : pxbVar.to_lang;
                qxb d = d(pxbVar.tone);
                pdVar2.d = d;
                pdVar2.b = pxbVar.emojify;
                pdVar2.f = pdVar2.c == null ? 1 : 0;
                afb a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = pdVar2.c;
                if (str2 != null) {
                    String B0 = qaf.B0(qaf.H0(str2, null, null));
                    if (str != null) {
                        B0 = tm6.p(str, " ", B0);
                    }
                    pdVar2.e = B0;
                } else {
                    if (str == null) {
                        str = md6.M0(2131754960, null);
                    }
                    pdVar2.e = str;
                }
                if (pdVar2.b) {
                    pdVar2.e = b50.k(new StringBuilder(), pdVar2.e, " + Emoji");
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
                        pdVar.d = qxb.a(serializedData, serializedData.readInt32(false), false);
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
        if (pdVar.a || pth.B(j)) {
            return pdVar;
        }
        return null;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static qxb d(qxb qxbVar) {
        if (((qxbVar instanceof rxb) && TextUtils.isEmpty(((rxb) qxbVar).tone)) || (qxbVar instanceof txb)) {
            return null;
        }
        return qxbVar;
    }

    public static void e(int i, long j, pd pdVar) {
        pxb pxbVar;
        if (j != 0) {
            byte b2 = 0;
            boolean z = pdVar != null && (pdVar.a || pth.B(j));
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
                    tm6.c(serializedData, pdVar2.a);
                    tm6.c(serializedData, pdVar2.b);
                    tm6.c(serializedData, pdVar2.c != null);
                    String str = pdVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = pdVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    qxb d = d(pdVar2.d);
                    tm6.c(serializedData, d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (pth.B(j)) {
                return;
            }
            ut6 e0 = ut6.e0(i);
            if (pdVar == null || z) {
                pxbVar = null;
            } else {
                pxbVar = new pxb();
                pxbVar.tone = d(pdVar.d);
                pxbVar.to_lang = TextUtils.isEmpty(pdVar.c) ? null : pdVar.c;
                pxbVar.emojify = pdVar.b;
            }
            if (pth.B(j)) {
                return;
            }
            r2c n1 = e0.getMessagesController().n1(j);
            e0.l();
            pxb pxbVar2 = (pxb) e0.u1.f(j);
            pxb pxbVar3 = ut6.B0(pxbVar) ? null : pxbVar;
            if (ut6.k(pxbVar2, pxbVar3)) {
                return;
            }
            e0.H1(j, pxbVar3);
            j0e j0eVar = new j0e();
            j0eVar.peer = n1;
            j0eVar.style = pxbVar3;
            e0.getConnectionsManager().sendRequestTyped(j0eVar, new mc(b2), new hm3(e0, j, pxbVar3, pxbVar2));
        }
    }
}
