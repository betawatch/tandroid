// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class pc {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = li7.s1(i).Q1().b;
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

    public static oc b(int i, long j) {
        oc ocVar;
        if (j == 0) {
            return null;
        }
        if (!fi3.B(j)) {
            rx6 d0 = rx6.d0(i);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            if (inputaicomposestyle != null) {
                oc ocVar2 = new oc();
                ocVar2.c = TextUtils.isEmpty(inputaicomposestyle.to_lang) ? null : inputaicomposestyle.to_lang;
                TL_aicompose.InputAiComposeTone d = d(inputaicomposestyle.tone);
                ocVar2.d = d;
                ocVar2.b = inputaicomposestyle.emojify;
                ocVar2.f = ocVar2.c != null ? 0 : 1;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = ocVar2.c;
                if (str2 != null) {
                    String A0 = xbc.A0(xbc.F0(str2, null, null, false));
                    if (str != null) {
                        A0 = ah4.y(str, " ", A0);
                    }
                    ocVar2.e = A0;
                } else {
                    if (str == null) {
                        str = jh6.M0(2131754960, null);
                    }
                    ocVar2.e = str;
                }
                if (ocVar2.b) {
                    ocVar2.e = j10.k(new StringBuilder(), ocVar2.e, " + Emoji");
                }
                return ocVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            ocVar = (oc) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    ocVar = new oc();
                    serializedData.readInt32(false);
                    ocVar.f = serializedData.readInt32(false);
                    ocVar.a = serializedData.readBool(false);
                    ocVar.b = serializedData.readBool(false);
                    ocVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    ocVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        ocVar.d = TL_aicompose.InputAiComposeTone.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, ocVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            ocVar = null;
            longSparseArray.put(j2, ocVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (ocVar == null) {
            return null;
        }
        if (ocVar.a || fi3.B(j)) {
            return ocVar;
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

    public static void e(int i, long j, oc ocVar) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (j != 0) {
            byte b2 = 0;
            boolean z = ocVar != null && (ocVar.a || fi3.B(j));
            oc ocVar2 = z ? ocVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (ocVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, ocVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (ocVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(ocVar2.f);
                    serializedData.writeBool(ocVar2.a);
                    serializedData.writeBool(ocVar2.b);
                    serializedData.writeBool(ocVar2.c != null);
                    String str = ocVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = ocVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    TL_aicompose.InputAiComposeTone d = d(ocVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (fi3.B(j)) {
                return;
            }
            rx6 d0 = rx6.d0(i);
            if (ocVar == null || z) {
                inputaicomposestyle = null;
            } else {
                inputaicomposestyle = new TL_aicompose.inputAiComposeStyle();
                inputaicomposestyle.tone = d(ocVar.d);
                inputaicomposestyle.to_lang = TextUtils.isEmpty(ocVar.c) ? null : ocVar.c;
                inputaicomposestyle.emojify = ocVar.b;
            }
            if (fi3.B(j)) {
                return;
            }
            TLRPC.InputPeer j1 = d0.getMessagesController().j1(j);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            TL_aicompose.inputAiComposeStyle inputaicomposestyle3 = rx6.A0(inputaicomposestyle) ? null : inputaicomposestyle;
            if (rx6.j(inputaicomposestyle2, inputaicomposestyle3)) {
                return;
            }
            d0.G1(j, inputaicomposestyle3);
            TL_aicompose.setChatStyle setchatstyle = new TL_aicompose.setChatStyle();
            setchatstyle.peer = j1;
            setchatstyle.style = inputaicomposestyle3;
            d0.getConnectionsManager().sendRequestTyped(setchatstyle, new sc(b2), new fo3(d0, j, inputaicomposestyle3, inputaicomposestyle2));
        }
    }
}
