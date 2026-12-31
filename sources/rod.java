// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rod extends TLObject {
    public long hash;

    public static rod a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rod) TLObject.TLdeserialize("messages.SavedReactionTags", i != -2003084817 ? i != 844731658 ? null : new sod() : new tod(), inputSerializedData, i, z);
    }
}
