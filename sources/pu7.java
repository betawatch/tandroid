// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu7 b;

    public /* synthetic */ pu7(qu7 qu7Var, byte b) {
        this.a = b;
        this.b = qu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qu7 qu7Var = this.b;
        switch (b) {
            case 0:
                qu7Var.f = null;
                Utilities.e.b(new fl7(qu7Var, new ArrayList(qu7Var.b.entrySet()), (byte) 18));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = qu7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            ru7 ru7Var = new ru7();
                            ru7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            ru7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, ru7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                bm.f3(new fl7(qu7Var, linkedHashMap, (byte) 19));
                break;
        }
    }
}
