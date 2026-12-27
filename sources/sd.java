// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class sd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = wp7.w1(i).U1().b;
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
        if (!cm3.B(j)) {
            c57 e0 = c57.e0(i);
            e0.l();
            j2c j2cVar = (j2c) e0.u1.f(j);
            if (j2cVar != null) {
                rd rdVar2 = new rd();
                rdVar2.c = TextUtils.isEmpty(j2cVar.to_lang) ? null : j2cVar.to_lang;
                TL_aicompose.InputAiComposeTone d = d(j2cVar.tone);
                rdVar2.d = d;
                rdVar2.b = j2cVar.emojify;
                rdVar2.f = rdVar2.c == null ? 1 : 0;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = rdVar2.c;
                if (str2 != null) {
                    String B0 = o6e.B0(o6e.G0(str2, null, null));
                    if (str != null) {
                        B0 = cz6.n(str, " ", B0);
                    }
                    rdVar2.e = B0;
                } else {
                    if (str == null) {
                        str = oo6.M0(2131754960, null);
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
        if (rdVar.a || cm3.B(j)) {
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
        j2c j2cVar;
        if (j != 0) {
            byte b2 = 0;
            boolean z = rdVar != null && (rdVar.a || cm3.B(j));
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
            if (cm3.B(j)) {
                return;
            }
            c57 e0 = c57.e0(i);
            if (rdVar == null || z) {
                j2cVar = null;
            } else {
                j2cVar = new j2c();
                j2cVar.tone = d(rdVar.d);
                j2cVar.to_lang = TextUtils.isEmpty(rdVar.c) ? null : rdVar.c;
                j2cVar.emojify = rdVar.b;
            }
            if (cm3.B(j)) {
                return;
            }
            TLRPC.InputPeer n1 = e0.getMessagesController().n1(j);
            e0.l();
            j2c j2cVar2 = (j2c) e0.u1.f(j);
            j2c j2cVar3 = c57.B0(j2cVar) ? null : j2cVar;
            if (c57.k(j2cVar2, j2cVar3)) {
                return;
            }
            e0.H1(j, j2cVar3);
            vuc vucVar = new vuc();
            vucVar.peer = n1;
            vucVar.style = j2cVar3;
            e0.getConnectionsManager().sendRequestTyped(vucVar, new oc(b2), new es3(e0, j, j2cVar3, j2cVar2));
        }
    }
}
