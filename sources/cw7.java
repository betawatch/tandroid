// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw7 b;

    public /* synthetic */ cw7(dw7 dw7Var, byte b) {
        this.a = b;
        this.b = dw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dw7 dw7Var = this.b;
        switch (b) {
            case 0:
                dw7Var.f = null;
                Utilities.e.b(new lv7(dw7Var, new ArrayList(dw7Var.b.entrySet()), (byte) 3));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = dw7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            ew7 ew7Var = new ew7();
                            ew7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            ew7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, ew7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                nm.h3(new lv7(dw7Var, linkedHashMap, (byte) 4));
                break;
        }
    }
}
