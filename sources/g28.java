// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h28 b;

    public /* synthetic */ g28(h28 h28Var, byte b) {
        this.a = b;
        this.b = h28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        h28 h28Var = this.b;
        switch (b) {
            case 0:
                h28Var.f = null;
                Utilities.e.b(new d28(h28Var, new ArrayList(h28Var.b.entrySet()), b2));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = h28Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            i28 i28Var = new i28();
                            i28Var.a = serializedData.readString(false);
                            TLRPC.TL_textWithEntities TLdeserialize = TLRPC.TL_textWithEntities.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                            i28Var.b = TLdeserialize;
                            if (readString != null && TLdeserialize != null) {
                                linkedHashMap.put(readString, i28Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                cn.g3(new d28(h28Var, linkedHashMap, (byte) 2));
                break;
        }
    }
}
