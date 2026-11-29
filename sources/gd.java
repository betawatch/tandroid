// default package

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class gd {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone == null) {
            return null;
        }
        ArrayList arrayList = ye7.t1(i).R1().b;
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

    public static fd b(int i, long j) {
        fd fdVar;
        if (j == 0) {
            return null;
        }
        if (!fh3.B(j)) {
            iu6 d0 = iu6.d0(i);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            if (inputaicomposestyle != null) {
                fd fdVar2 = new fd();
                fdVar2.c = TextUtils.isEmpty(inputaicomposestyle.to_lang) ? null : inputaicomposestyle.to_lang;
                TL_aicompose.InputAiComposeTone d = d(inputaicomposestyle.tone);
                fdVar2.d = d;
                fdVar2.b = inputaicomposestyle.emojify;
                fdVar2.f = fdVar2.c == null ? 1 : 0;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                String str = (a2 == null || TextUtils.isEmpty(a2.title)) ? null : a2.title;
                String str2 = fdVar2.c;
                if (str2 != null) {
                    String F0 = s6c.F0(s6c.K0(str2, null, null));
                    if (str != null) {
                        F0 = te4.y(str, " ", F0);
                    }
                    fdVar2.e = F0;
                } else {
                    if (str == null) {
                        str = nd6.M0(2131754960, null);
                    }
                    fdVar2.e = str;
                }
                if (fdVar2.b) {
                    fdVar2.e = b10.k(new StringBuilder(), fdVar2.e, " + Emoji");
                }
                return fdVar2;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            fdVar = (fd) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    fdVar = new fd();
                    serializedData.readInt32(false);
                    fdVar.f = serializedData.readInt32(false);
                    fdVar.a = serializedData.readBool(false);
                    fdVar.b = serializedData.readBool(false);
                    fdVar.c = serializedData.readBool(false) ? serializedData.readString(false) : null;
                    fdVar.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        fdVar.d = TL_aicompose.InputAiComposeTone.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, fdVar);
                longSparseArray2.put(j2, Boolean.TRUE);
            }
            fdVar = null;
            longSparseArray.put(j2, fdVar);
            longSparseArray2.put(j2, Boolean.TRUE);
        }
        if (fdVar == null) {
            return null;
        }
        if (fdVar.a || fh3.B(j)) {
            return fdVar;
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

    public static void e(int i, long j, fd fdVar) {
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        if (j != 0) {
            byte b2 = 0;
            boolean z = fdVar != null && (fdVar.a || fh3.B(j));
            fd fdVar2 = z ? fdVar : null;
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (fdVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, fdVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (fdVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(fdVar2.f);
                    serializedData.writeBool(fdVar2.a);
                    serializedData.writeBool(fdVar2.b);
                    serializedData.writeBool(fdVar2.c != null);
                    String str = fdVar2.c;
                    if (str != null) {
                        serializedData.writeString(str);
                    }
                    String str2 = fdVar2.e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    serializedData.writeString(str2);
                    TL_aicompose.InputAiComposeTone d = d(fdVar2.d);
                    serializedData.writeBool(d != null);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (fh3.B(j)) {
                return;
            }
            iu6 d0 = iu6.d0(i);
            if (fdVar == null || z) {
                inputaicomposestyle = null;
            } else {
                inputaicomposestyle = new TL_aicompose.inputAiComposeStyle();
                inputaicomposestyle.tone = d(fdVar.d);
                inputaicomposestyle.to_lang = TextUtils.isEmpty(fdVar.c) ? null : fdVar.c;
                inputaicomposestyle.emojify = fdVar.b;
            }
            if (fh3.B(j)) {
                return;
            }
            TLRPC.InputPeer k1 = d0.getMessagesController().k1(j);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            TL_aicompose.inputAiComposeStyle inputaicomposestyle3 = iu6.A0(inputaicomposestyle) ? null : inputaicomposestyle;
            if (iu6.j(inputaicomposestyle2, inputaicomposestyle3)) {
                return;
            }
            d0.G1(j, inputaicomposestyle3);
            TL_aicompose.setChatStyle setchatstyle = new TL_aicompose.setChatStyle();
            setchatstyle.peer = k1;
            setchatstyle.style = inputaicomposestyle3;
            d0.getConnectionsManager().sendRequestTyped(setchatstyle, new lc(b2), new hn3(d0, j, inputaicomposestyle3, inputaicomposestyle2));
        }
    }
}
