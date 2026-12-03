// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class nc {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = ah7.s1(i).Q1().b;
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

    public static mc b(int i, long j) {
        mc mcVar;
        if (j == 0) {
            return null;
        }
        if (!vh3.B(j)) {
            iw6 d0 = iw6.d0(i);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            if (inputaicomposestyle != null) {
                mc mcVar2 = new mc();
                mcVar2.c = TextUtils.isEmpty(inputaicomposestyle.to_lang) ? null : inputaicomposestyle.to_lang;
                TL_aicompose.InputAiComposeTone d = d(inputaicomposestyle.tone);
                mcVar2.d = d;
                mcVar2.b = inputaicomposestyle.emojify;
                mcVar2.f = mcVar2.c == null ? 1 : 0;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = mcVar2.c;
                if (str2 != null) {
                    String z0 = p9c.z0(p9c.E0(str2, null, null));
                    if (str != null) {
                        z0 = en4.x(str, " ", z0);
                    }
                    mcVar2.e = z0;
                } else {
                    if (str == null) {
                        str = qf6.M0(2131754960, null);
                    }
                    mcVar2.e = str;
                }
                if (mcVar2.b) {
                    mcVar2.e = a10.k(new StringBuilder(), mcVar2.e, " + Emoji");
                }
                return mcVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            mcVar = (mc) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    mcVar = new mc();
                    serializedData.readInt32(false);
                    mcVar.f = serializedData.readInt32(false);
                    mcVar.a = serializedData.readBool(false);
                    mcVar.b = serializedData.readBool(false);
                    mcVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    mcVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        mcVar.d = TL_aicompose.InputAiComposeTone.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, mcVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            mcVar = null;
            longSparseArray.put(j2, mcVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (mcVar == null) {
            return null;
        }
        if (mcVar.a || vh3.B(j)) {
            return mcVar;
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

    public static void e(int i, long j, mc mcVar) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (j != 0) {
            byte b2 = 0;
            boolean z = mcVar != null && (mcVar.a || vh3.B(j));
            mc mcVar2 = z ? mcVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (mcVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, mcVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (mcVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(mcVar2.f);
                    serializedData.writeBool(mcVar2.a);
                    serializedData.writeBool(mcVar2.b);
                    serializedData.writeBool(mcVar2.c != null);
                    String str = mcVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = mcVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    TL_aicompose.InputAiComposeTone d = d(mcVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (vh3.B(j)) {
                return;
            }
            iw6 d0 = iw6.d0(i);
            if (mcVar == null || z) {
                inputaicomposestyle = null;
            } else {
                inputaicomposestyle = new TL_aicompose.inputAiComposeStyle();
                inputaicomposestyle.tone = d(mcVar.d);
                inputaicomposestyle.to_lang = TextUtils.isEmpty(mcVar.c) ? null : mcVar.c;
                inputaicomposestyle.emojify = mcVar.b;
            }
            if (vh3.B(j)) {
                return;
            }
            TLRPC.InputPeer j1 = d0.getMessagesController().j1(j);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            TL_aicompose.inputAiComposeStyle inputaicomposestyle3 = iw6.A0(inputaicomposestyle) ? null : inputaicomposestyle;
            if (iw6.j(inputaicomposestyle2, inputaicomposestyle3)) {
                return;
            }
            d0.G1(j, inputaicomposestyle3);
            TL_aicompose.setChatStyle setchatstyle = new TL_aicompose.setChatStyle();
            setchatstyle.peer = j1;
            setchatstyle.style = inputaicomposestyle3;
            d0.getConnectionsManager().sendRequestTyped(setchatstyle, new qc(b2), new yn3(d0, j, inputaicomposestyle3, inputaicomposestyle2));
        }
    }
}
