// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u18 b;

    public /* synthetic */ s18(u18 u18Var, byte b) {
        this.a = b;
        this.b = u18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        u18 u18Var = this.b;
        switch (b) {
            case 0:
                u18Var.f = null;
                Utilities.e.b(new t18(u18Var, new ArrayList(u18Var.b.entrySet()), b2));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                byte b3 = 1;
                try {
                    File a = u18Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            v18 v18Var = new v18();
                            v18Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            v18Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, v18Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                cn.g3(new t18(u18Var, linkedHashMap, b3));
                break;
        }
    }
}
