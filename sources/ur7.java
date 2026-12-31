// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vr7 b;

    public /* synthetic */ ur7(vr7 vr7Var, byte b) {
        this.a = b;
        this.b = vr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vr7 vr7Var = this.b;
        switch (b) {
            case 0:
                vr7Var.f = null;
                Utilities.e.b(new dr7(vr7Var, new ArrayList(vr7Var.b.entrySet()), (byte) 3));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = vr7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            wr7 wr7Var = new wr7();
                            wr7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            wr7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, wr7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                pm.h3(new dr7(vr7Var, linkedHashMap, (byte) 4));
                break;
        }
    }
}
