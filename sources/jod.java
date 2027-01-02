// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jod extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static jod a(InputSerializedData inputSerializedData, int i, boolean z) {
        lod lodVar;
        if (i == -1334846497) {
            lodVar = new lod();
        } else if (i != -352454890) {
            lodVar = null;
        } else {
            kod kodVar = new kod();
            kodVar.reactions = new ArrayList<>();
            lodVar = kodVar;
        }
        return (jod) TLObject.TLdeserialize("messages.Reactions", lodVar, inputSerializedData, i, z);
    }
}
