// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du7 b;

    public /* synthetic */ cu7(du7 du7Var, byte b) {
        this.a = b;
        this.b = du7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        du7 du7Var = this.b;
        switch (b) {
            case 0:
                du7Var.f = null;
                Utilities.e.b(new sk7(du7Var, new ArrayList(du7Var.b.entrySet()), (byte) 18));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = du7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            eu7 eu7Var = new eu7();
                            eu7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            eu7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, eu7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                bm.f3(new sk7(du7Var, linkedHashMap, (byte) 19));
                break;
        }
    }
}
