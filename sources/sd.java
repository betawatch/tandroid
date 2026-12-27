// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class sd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = kq7.w1(i).U1().b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
            if ((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneID) && (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.inputAiComposeToneID) inputAiComposeTone).id == ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id) {
                return aiComposeTone;
            }
            if ((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSlug) && (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) && TextUtils.equals(((TL_aicompose.inputAiComposeToneSlug) inputAiComposeTone).slug, ((TL_aicompose.TL_aiComposeTone) aiComposeTone).slug)) {
                return aiComposeTone;
            }
            if ((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneDefault) && (aiComposeTone instanceof TL_aicompose.TL_aiComposeToneDefault) && TextUtils.equals(((TL_aicompose.inputAiComposeToneDefault) inputAiComposeTone).tone, ((TL_aicompose.TL_aiComposeToneDefault) aiComposeTone).tone)) {
                return aiComposeTone;
            }
        }
        return null;
    }

    public static rd b(int i, long j) {
        rd rdVar;
        if (j == 0) {
            return null;
        }
        if (!dm3.B(j)) {
            q57 e0 = q57.e0(i);
            e0.l();
            q3c q3cVar = (q3c) e0.u1.f(j);
            if (q3cVar != null) {
                rd rdVar2 = new rd();
                rdVar2.c = TextUtils.isEmpty(q3cVar.to_lang) ? null : q3cVar.to_lang;
                TL_aicompose.InputAiComposeTone d = d(q3cVar.tone);
                rdVar2.d = d;
                rdVar2.b = q3cVar.emojify;
                rdVar2.f = rdVar2.c == null ? 1 : 0;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = rdVar2.c;
                if (str2 != null) {
                    String B0 = a8e.B0(a8e.G0(str2, null, null));
                    if (str != null) {
                        B0 = qz6.n(str, " ", B0);
                    }
                    rdVar2.e = B0;
                } else {
                    if (str == null) {
                        str = qo6.M0(2131754960, null);
                    }
                    rdVar2.e = str;
                }
                if (rdVar2.b) {
                    rdVar2.e = w50.k(new StringBuilder(), rdVar2.e, " + Emoji");
                }
                return rdVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            rdVar = (rd) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    rdVar = new rd();
                    serializedData.readInt32(false);
                    rdVar.f = serializedData.readInt32(false);
                    rdVar.a = serializedData.readBool(false);
                    rdVar.b = serializedData.readBool(false);
                    rdVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    rdVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        rdVar.d = TL_aicompose.InputAiComposeTone.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, rdVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            rdVar = null;
            longSparseArray.put(j2, rdVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (rdVar == null) {
            return null;
        }
        if (rdVar.a || dm3.B(j)) {
            return rdVar;
        }
        return null;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static TL_aicompose.InputAiComposeTone d(TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneDefault) && TextUtils.isEmpty(((TL_aicompose.inputAiComposeToneDefault) inputAiComposeTone).tone)) || (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
            return null;
        }
        return inputAiComposeTone;
    }

    public static void e(int i, long j, rd rdVar) {
        q3c q3cVar;
        if (j != 0) {
            byte b2 = 0;
            boolean z = rdVar != null && (rdVar.a || dm3.B(j));
            rd rdVar2 = z ? rdVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (rdVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, rdVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (rdVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(rdVar2.f);
                    serializedData.writeBool(rdVar2.a);
                    serializedData.writeBool(rdVar2.b);
                    serializedData.writeBool(rdVar2.c != null);
                    String str = rdVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = rdVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    TL_aicompose.InputAiComposeTone d = d(rdVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (dm3.B(j)) {
                return;
            }
            q57 e0 = q57.e0(i);
            if (rdVar == null || z) {
                q3cVar = null;
            } else {
                q3cVar = new q3c();
                q3cVar.tone = d(rdVar.d);
                q3cVar.to_lang = TextUtils.isEmpty(rdVar.c) ? null : rdVar.c;
                q3cVar.emojify = rdVar.b;
            }
            if (dm3.B(j)) {
                return;
            }
            TLRPC.InputPeer n1 = e0.getMessagesController().n1(j);
            e0.l();
            q3c q3cVar2 = (q3c) e0.u1.f(j);
            q3c q3cVar3 = q57.B0(q3cVar) ? null : q3cVar;
            if (q57.k(q3cVar2, q3cVar3)) {
                return;
            }
            e0.H1(j, q3cVar3);
            dwc dwcVar = new dwc();
            dwcVar.peer = n1;
            dwcVar.style = q3cVar3;
            e0.getConnectionsManager().sendRequestTyped(dwcVar, new oc(b2), new fs3(e0, j, q3cVar3, q3cVar2));
        }
    }
}
