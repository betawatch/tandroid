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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class qc {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = pk7.u1(i).S1().b;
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

    public static pc b(int i, long j) {
        pc pcVar;
        if (j == 0) {
            return null;
        }
        if (!qi3.B(j)) {
            uz6 e0 = uz6.e0(i);
            e0.l();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) e0.r1.f(j);
            if (inputaicomposestyle != null) {
                pc pcVar2 = new pc();
                pcVar2.c = TextUtils.isEmpty(inputaicomposestyle.to_lang) ? null : inputaicomposestyle.to_lang;
                TL_aicompose.InputAiComposeTone d = d(inputaicomposestyle.tone);
                pcVar2.d = d;
                pcVar2.b = inputaicomposestyle.emojify;
                pcVar2.f = pcVar2.c == null ? 1 : 0;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = pcVar2.c;
                if (str2 != null) {
                    String B0 = qgc.B0(qgc.G0(str2, null, null));
                    if (str != null) {
                        B0 = ho4.x(str, " ", B0);
                    }
                    pcVar2.e = B0;
                } else {
                    if (str == null) {
                        str = wi6.M0(2131754960, null);
                    }
                    pcVar2.e = str;
                }
                if (pcVar2.b) {
                    pcVar2.e = o40.l(new StringBuilder(), pcVar2.e, " + Emoji");
                }
                return pcVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            pcVar = (pc) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    pcVar = new pc();
                    serializedData.readInt32(false);
                    pcVar.f = serializedData.readInt32(false);
                    pcVar.a = serializedData.readBool(false);
                    pcVar.b = serializedData.readBool(false);
                    pcVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    pcVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        pcVar.d = TL_aicompose.InputAiComposeTone.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, pcVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            pcVar = null;
            longSparseArray.put(j2, pcVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (pcVar == null) {
            return null;
        }
        if (pcVar.a || qi3.B(j)) {
            return pcVar;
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

    public static void e(int i, long j, pc pcVar) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (j != 0) {
            byte b2 = 0;
            boolean z = pcVar != null && (pcVar.a || qi3.B(j));
            pc pcVar2 = z ? pcVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (pcVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, pcVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (pcVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(pcVar2.f);
                    serializedData.writeBool(pcVar2.a);
                    serializedData.writeBool(pcVar2.b);
                    serializedData.writeBool(pcVar2.c != null);
                    String str = pcVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = pcVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    TL_aicompose.InputAiComposeTone d = d(pcVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (qi3.B(j)) {
                return;
            }
            uz6 e0 = uz6.e0(i);
            if (pcVar == null || z) {
                inputaicomposestyle = null;
            } else {
                inputaicomposestyle = new TL_aicompose.inputAiComposeStyle();
                inputaicomposestyle.tone = d(pcVar.d);
                inputaicomposestyle.to_lang = TextUtils.isEmpty(pcVar.c) ? null : pcVar.c;
                inputaicomposestyle.emojify = pcVar.b;
            }
            if (qi3.B(j)) {
                return;
            }
            TLRPC.InputPeer l1 = e0.getMessagesController().l1(j);
            e0.l();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) e0.r1.f(j);
            TL_aicompose.inputAiComposeStyle inputaicomposestyle3 = uz6.B0(inputaicomposestyle) ? null : inputaicomposestyle;
            if (uz6.k(inputaicomposestyle2, inputaicomposestyle3)) {
                return;
            }
            e0.H1(j, inputaicomposestyle3);
            TLMethod_aicompose_setChatStyle tLMethod_aicompose_setChatStyle = new TLMethod_aicompose_setChatStyle();
            tLMethod_aicompose_setChatStyle.peer = l1;
            tLMethod_aicompose_setChatStyle.style = inputaicomposestyle3;
            e0.getConnectionsManager().sendRequestTyped(tLMethod_aicompose_setChatStyle, new tc(b2), new to3(e0, j, inputaicomposestyle3, inputaicomposestyle2));
        }
    }
}
