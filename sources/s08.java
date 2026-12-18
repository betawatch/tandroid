// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class s08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t08 b;

    public /* synthetic */ s08(t08 t08Var, byte b) {
        this.a = b;
        this.b = t08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t08 t08Var = this.b;
        switch (b) {
            case 0:
                t08Var.f = null;
                Utilities.e.b(new dq7(t08Var, new ArrayList(t08Var.b.entrySet()), (byte) 28));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = t08Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            u08 u08Var = new u08();
                            u08Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            u08Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, u08Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                cm.f3(new dq7(t08Var, linkedHashMap, (byte) 29));
                break;
        }
    }
}
