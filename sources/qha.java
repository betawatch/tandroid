// default package

import android.text.TextUtils;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qha {
    public yz8 a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;

    public qha(yz8 yz8Var) {
        this.a = yz8Var;
    }

    public static qha a(int i, SerializedData serializedData) {
        long j;
        long j2;
        k86 a = yz8.a();
        String readString = serializedData.readString(false);
        if (readString == null) {
            readString = "";
        }
        a.c = readString;
        a.b = serializedData.readInt32(false);
        String readString2 = serializedData.readString(false);
        if (readString2 == null) {
            readString2 = "";
        }
        a.d = readString2;
        String readString3 = serializedData.readString(false);
        if (readString3 == null) {
            readString3 = "";
        }
        a.e = readString3;
        String readString4 = serializedData.readString(false);
        a.f = readString4 != null ? readString4 : "";
        if (i >= 2) {
            j = serializedData.readInt64(false);
            j2 = serializedData.readInt64(false);
        } else {
            j = 0;
            j2 = 0;
        }
        if (i >= 3) {
            a.o(yz8.f(serializedData.readInt32(false)));
        } else {
            a.o(TextUtils.isEmpty(readString4) ? 1 : 2);
        }
        qha qhaVar = new qha(a.c());
        qhaVar.e = j2;
        qhaVar.b = j;
        qhaVar.d = j > 0;
        return qhaVar;
    }
}
