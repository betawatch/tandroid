// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class su7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu7 b;

    public /* synthetic */ su7(tu7 tu7Var, byte b) {
        this.a = b;
        this.b = tu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu7 tu7Var = this.b;
        switch (b) {
            case 0:
                tu7Var.f = null;
                Utilities.e.b(new il7(tu7Var, new ArrayList(tu7Var.b.entrySet()), (byte) 18));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = tu7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            uu7 uu7Var = new uu7();
                            uu7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            uu7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, uu7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new il7(tu7Var, linkedHashMap, (byte) 19));
                break;
        }
    }
}
