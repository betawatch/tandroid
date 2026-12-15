// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu7 b;

    public /* synthetic */ mu7(nu7 nu7Var, byte b) {
        this.a = b;
        this.b = nu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu7 nu7Var = this.b;
        switch (b) {
            case 0:
                nu7Var.f = null;
                Utilities.e.b(new cl7(nu7Var, new ArrayList(nu7Var.b.entrySet()), (byte) 17));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = nu7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            ou7 ou7Var = new ou7();
                            ou7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            ou7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, ou7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.f3(new cl7(nu7Var, linkedHashMap, (byte) 18));
                break;
        }
    }
}
