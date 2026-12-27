// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;

    public /* synthetic */ b28(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.f = null;
                Utilities.e.b(new y18(c28Var, new ArrayList(c28Var.b.entrySet()), b2));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = c28Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            d28 d28Var = new d28();
                            d28Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            d28Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, d28Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                an.h3(new y18(c28Var, linkedHashMap, (byte) 2));
                break;
        }
    }
}
