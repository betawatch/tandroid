// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rs7 b;

    public /* synthetic */ qs7(rs7 rs7Var, byte b) {
        this.a = b;
        this.b = rs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rs7 rs7Var = this.b;
        switch (b) {
            case 0:
                rs7Var.f = null;
                Utilities.e.b(new mj7(rs7Var, new ArrayList(rs7Var.b.entrySet()), (byte) 16));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = rs7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            ss7 ss7Var = new ss7();
                            ss7Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            ss7Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, ss7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                pl.e3(new mj7(rs7Var, linkedHashMap, (byte) 17));
                break;
        }
    }
}
