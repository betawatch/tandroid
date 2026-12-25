// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_aicompose_setChatStyle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class sd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = cq7.w1(i).U1().b;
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
        if (!im3.B(j)) {
            i57 e0 = i57.e0(i);
            e0.l();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) e0.u1.f(j);
            if (inputaicomposestyle != null) {
                rd rdVar2 = new rd();
                rdVar2.c = TextUtils.isEmpty(inputaicomposestyle.to_lang) ? null : inputaicomposestyle.to_lang;
                TL_aicompose.InputAiComposeTone d = d(inputaicomposestyle.tone);
                rdVar2.d = d;
                rdVar2.b = inputaicomposestyle.emojify;
                rdVar2.f = rdVar2.c == null ? 1 : 0;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = rdVar2.c;
                if (str2 != null) {
                    String B0 = onc.B0(onc.G0(str2, null, null));
                    if (str != null) {
                        B0 = jz6.n(str, " ", B0);
                    }
                    rdVar2.e = B0;
                } else {
                    if (str == null) {
                        str = uo6.M0(2131754960, null);
                    }
                    rdVar2.e = str;
                }
                if (rdVar2.b) {
                    rdVar2.e = y50.k(new StringBuilder(), rdVar2.e, " + Emoji");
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
        if (rdVar.a || im3.B(j)) {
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
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (j != 0) {
            byte b2 = 0;
            boolean z = rdVar != null && (rdVar.a || im3.B(j));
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
            if (im3.B(j)) {
                return;
            }
            i57 e0 = i57.e0(i);
            if (rdVar == null || z) {
                inputaicomposestyle = null;
            } else {
                inputaicomposestyle = new TL_aicompose.inputAiComposeStyle();
                inputaicomposestyle.tone = d(rdVar.d);
                inputaicomposestyle.to_lang = TextUtils.isEmpty(rdVar.c) ? null : rdVar.c;
                inputaicomposestyle.emojify = rdVar.b;
            }
            if (im3.B(j)) {
                return;
            }
            TLRPC.InputPeer n1 = e0.getMessagesController().n1(j);
            e0.l();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) e0.u1.f(j);
            TL_aicompose.inputAiComposeStyle inputaicomposestyle3 = i57.B0(inputaicomposestyle) ? null : inputaicomposestyle;
            if (i57.k(inputaicomposestyle2, inputaicomposestyle3)) {
                return;
            }
            e0.H1(j, inputaicomposestyle3);
            TLMethod_aicompose_setChatStyle tLMethod_aicompose_setChatStyle = new TLMethod_aicompose_setChatStyle();
            tLMethod_aicompose_setChatStyle.peer = n1;
            tLMethod_aicompose_setChatStyle.style = inputaicomposestyle3;
            e0.getConnectionsManager().sendRequestTyped(tLMethod_aicompose_setChatStyle, new oc(b2), new js3(e0, j, inputaicomposestyle3, inputaicomposestyle2));
        }
    }
}
