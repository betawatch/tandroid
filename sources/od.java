// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class od {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static srb a(int i, i4c i4cVar) {
        if (i4cVar == null) {
            return null;
        }
        ArrayList arrayList = mk7.w1(i).U1().b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            srb srbVar = (srb) obj;
            if ((i4cVar instanceof k4c) && (srbVar instanceof urb) && ((k4c) i4cVar).id == ((urb) srbVar).id) {
                return srbVar;
            }
            if ((i4cVar instanceof m4c) && (srbVar instanceof urb) && TextUtils.equals(((m4c) i4cVar).slug, ((urb) srbVar).slug)) {
                return srbVar;
            }
            if ((i4cVar instanceof j4c) && (srbVar instanceof vrb) && TextUtils.equals(((j4c) i4cVar).tone, ((vrb) srbVar).tone)) {
                return srbVar;
            }
        }
        return null;
    }

    public static nd b(int i, long j) {
        nd ndVar;
        if (j == 0) {
            return null;
        }
        if (!gj3.B(j)) {
            zz6 e0 = zz6.e0(i);
            e0.l();
            h4c h4cVar = (h4c) e0.u1.f(j);
            if (h4cVar != null) {
                nd ndVar2 = new nd();
                ndVar2.c = TextUtils.isEmpty(h4cVar.to_lang) ? null : h4cVar.to_lang;
                i4c d = d(h4cVar.tone);
                ndVar2.d = d;
                ndVar2.b = h4cVar.emojify;
                ndVar2.f = ndVar2.c == null ? 1 : 0;
                srb a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = ndVar2.c;
                if (str2 != null) {
                    String B0 = h2f.B0(h2f.H0(str2, null, null));
                    if (str != null) {
                        B0 = zt6.o(str, " ", B0);
                    }
                    ndVar2.e = B0;
                } else {
                    if (str == null) {
                        str = fj6.M0(2131754960, null);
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
                        ndVar.d = i4c.a(serializedData, serializedData.readInt32(false), false);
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
        if (ndVar.a || gj3.B(j)) {
            return ndVar;
        }
        return null;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static i4c d(i4c i4cVar) {
        if (((i4cVar instanceof j4c) && TextUtils.isEmpty(((j4c) i4cVar).tone)) || (i4cVar instanceof l4c)) {
            return null;
        }
        return i4cVar;
    }

    public static void e(int i, long j, nd ndVar) {
        h4c h4cVar;
        if (j != 0) {
            byte b2 = 0;
            boolean z = ndVar != null && (ndVar.a || gj3.B(j));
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
                    i4c d = d(ndVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (gj3.B(j)) {
                return;
            }
            zz6 e0 = zz6.e0(i);
            if (ndVar == null || z) {
                h4cVar = null;
            } else {
                h4cVar = new h4c();
                h4cVar.tone = d(ndVar.d);
                h4cVar.to_lang = TextUtils.isEmpty(ndVar.c) ? null : ndVar.c;
                h4cVar.emojify = ndVar.b;
            }
            if (gj3.B(j)) {
                return;
            }
            g8c n1 = e0.getMessagesController().n1(j);
            e0.l();
            h4c h4cVar2 = (h4c) e0.u1.f(j);
            h4c h4cVar3 = zz6.B0(h4cVar) ? null : h4cVar;
            if (zz6.k(h4cVar2, h4cVar3)) {
                return;
            }
            e0.H1(j, h4cVar3);
            crd crdVar = new crd();
            crdVar.peer = n1;
            crdVar.style = h4cVar3;
            e0.getConnectionsManager().sendRequestTyped(crdVar, new lc(b2), new fp3(e0, j, h4cVar3, h4cVar2));
        }
    }
}
