// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class eod extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static eod a(InputSerializedData inputSerializedData, int i, boolean z) {
        god godVar;
        if (i == -1334846497) {
            godVar = new god();
        } else if (i != -352454890) {
            godVar = null;
        } else {
            fod fodVar = new fod();
            fodVar.reactions = new ArrayList<>();
            godVar = fodVar;
        }
        return (eod) TLObject.TLdeserialize("messages.Reactions", godVar, inputSerializedData, i, z);
    }
}
