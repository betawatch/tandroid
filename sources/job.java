// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class job extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static job a(InputSerializedData inputSerializedData, int i, boolean z) {
        kob kobVar;
        if (i == -1008731132) {
            kobVar = new kob();
        } else if (i != 878246344) {
            kobVar = null;
        } else {
            lob lobVar = new lob();
            lobVar.theme_settings = new ArrayList<>();
            kobVar = lobVar;
        }
        return (job) TLObject.TLdeserialize("ChatTheme", kobVar, inputSerializedData, i, z);
    }
}
