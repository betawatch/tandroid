// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class od {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static lpb a(int i, r1c r1cVar) {
        if (r1cVar == null) {
            return null;
        }
        ArrayList arrayList = gj7.w1(i).U1().b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lpb lpbVar = (lpb) obj;
            if ((r1cVar instanceof t1c) && (lpbVar instanceof npb) && ((t1c) r1cVar).id == ((npb) lpbVar).id) {
                return lpbVar;
            }
            if ((r1cVar instanceof v1c) && (lpbVar instanceof npb) && TextUtils.equals(((v1c) r1cVar).slug, ((npb) lpbVar).slug)) {
                return lpbVar;
            }
            if ((r1cVar instanceof s1c) && (lpbVar instanceof opb) && TextUtils.equals(((s1c) r1cVar).tone, ((opb) lpbVar).tone)) {
                return lpbVar;
            }
        }
        return null;
    }

    public static nd b(int i, long j) {
        nd ndVar;
        if (j == 0) {
            return null;
        }
        if (!fj3.B(j)) {
            sy6 e0 = sy6.e0(i);
            e0.l();
            q1c q1cVar = (q1c) e0.u1.f(j);
            if (q1cVar != null) {
                nd ndVar2 = new nd();
                ndVar2.c = TextUtils.isEmpty(q1cVar.to_lang) ? null : q1cVar.to_lang;
                r1c d = d(q1cVar.tone);
                ndVar2.d = d;
                ndVar2.b = q1cVar.emojify;
                ndVar2.f = ndVar2.c == null ? 1 : 0;
                lpb a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = ndVar2.c;
                if (str2 != null) {
                    String B0 = yye.B0(yye.G0(str2, null, null));
                    if (str != null) {
                        B0 = ss6.o(str, " ", B0);
                    }
                    ndVar2.e = B0;
                } else {
                    if (str == null) {
                        str = ki6.M0(2131754960, null);
                    }
                    ndVar2.e = str;
                }
                if (ndVar2.b) {
                    ndVar2.e = h50.k(new StringBuilder(), ndVar2.e, " + Emoji");
                }
                return ndVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            ndVar = (nd) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    ndVar = new nd();
                    serializedData.readInt32(false);
                    ndVar.f = serializedData.readInt32(false);
                    ndVar.a = serializedData.readBool(false);
                    ndVar.b = serializedData.readBool(false);
                    ndVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    ndVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        ndVar.d = r1c.a(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, ndVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            ndVar = null;
            longSparseArray.put(j2, ndVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (ndVar == null) {
            return null;
        }
        if (ndVar.a || fj3.B(j)) {
            return ndVar;
        }
        return null;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static r1c d(r1c r1cVar) {
        if (((r1cVar instanceof s1c) && TextUtils.isEmpty(((s1c) r1cVar).tone)) || (r1cVar instanceof u1c)) {
            return null;
        }
        return r1cVar;
    }

    public static void e(int i, long j, nd ndVar) {
        q1c q1cVar;
        if (j != 0) {
            byte b2 = 0;
            boolean z = ndVar != null && (ndVar.a || fj3.B(j));
            nd ndVar2 = z ? ndVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (ndVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, ndVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (ndVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(ndVar2.f);
                    serializedData.writeBool(ndVar2.a);
                    serializedData.writeBool(ndVar2.b);
                    serializedData.writeBool(ndVar2.c != null);
                    String str = ndVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = ndVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    r1c d = d(ndVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (fj3.B(j)) {
                return;
            }
            sy6 e0 = sy6.e0(i);
            if (ndVar == null || z) {
                q1cVar = null;
            } else {
                q1cVar = new q1c();
                q1cVar.tone = d(ndVar.d);
                q1cVar.to_lang = TextUtils.isEmpty(ndVar.c) ? null : ndVar.c;
                q1cVar.emojify = ndVar.b;
            }
            if (fj3.B(j)) {
                return;
            }
            p5c n1 = e0.getMessagesController().n1(j);
            e0.l();
            q1c q1cVar2 = (q1c) e0.u1.f(j);
            q1c q1cVar3 = sy6.B0(q1cVar) ? null : q1cVar;
            if (sy6.k(q1cVar2, q1cVar3)) {
                return;
            }
            e0.H1(j, q1cVar3);
            hod hodVar = new hod();
            hodVar.peer = n1;
            hodVar.style = q1cVar3;
            e0.getConnectionsManager().sendRequestTyped(hodVar, new lc(b2), new ep3(e0, j, q1cVar3, q1cVar2));
        }
    }
}
