// default package

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp7 b;

    public /* synthetic */ gp7(hp7 hp7Var, byte b) {
        this.a = b;
        this.b = hp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hp7 hp7Var = this.b;
        switch (b) {
            case 0:
                hp7Var.f = null;
                Utilities.e.b(new qo7(hp7Var, new ArrayList(hp7Var.b.entrySet()), (byte) 3));
                break;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File a = hp7Var.a();
                    if (a.exists()) {
                        SerializedData serializedData = new SerializedData(a);
                        int readInt32 = serializedData.readInt32(false) == 1 ? serializedData.readInt32(false) : 0;
                        for (int i = 0; i < readInt32; i++) {
                            String readString = serializedData.readString(false);
                            ip7 ip7Var = new ip7();
                            ip7Var.a = serializedData.readString(false);
                            h1d a2 = h1d.a(serializedData, serializedData.readInt32(false), false);
                            ip7Var.b = a2;
                            if (readString != null && a2 != null) {
                                linkedHashMap.put(readString, ip7Var);
                            }
                        }
                        serializedData.cleanup();
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                pm.h3(new qo7(hp7Var, linkedHashMap, (byte) 4));
                break;
        }
    }
}
