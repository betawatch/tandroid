// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt7 b;

    public /* synthetic */ qt7(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                rt7Var.f = null;
                Utilities.e.b(new fk7(rt7Var, new ArrayList(rt7Var.b.entrySet()), (byte) 18));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = rt7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            st7 st7Var = new st7();
                            st7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            st7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, st7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                am.f3(new fk7(rt7Var, linkedHashMap, (byte) 19));
                break;
        }
    }
}
