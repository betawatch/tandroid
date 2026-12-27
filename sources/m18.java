// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o18 b;

    public /* synthetic */ m18(o18 o18Var, byte b) {
        this.a = b;
        this.b = o18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        o18 o18Var = this.b;
        switch (b) {
            case 0:
                o18Var.f = null;
                Utilities.e.b(new n18(o18Var, new ArrayList(o18Var.b.entrySet()), b2));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                byte b3 = 1;
                try {
                    File a = o18Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            p18 p18Var = new p18();
                            p18Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            p18Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, p18Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                an.h3(new n18(o18Var, linkedHashMap, b3));
                break;
        }
    }
}
