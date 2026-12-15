// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru7 b;

    public /* synthetic */ qu7(ru7 ru7Var, byte b) {
        this.a = b;
        this.b = ru7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
                ru7Var.f = null;
                Utilities.e.b(new gl7(ru7Var, new ArrayList(ru7Var.b.entrySet()), (byte) 18));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = ru7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            su7 su7Var = new su7();
                            su7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            su7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, su7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new gl7(ru7Var, linkedHashMap, (byte) 19));
                break;
        }
    }
}
