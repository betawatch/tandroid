// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pqc extends TLObject {
    public int count;
    public String shortcut;
    public int shortcut_id;
    public int top_message;

    public static pqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (pqc) TLObject.TLdeserialize("quickReply", 110563371 != i ? null : new pqc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "quickReply";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.shortcut = inputSerializedData.readString(z);
        this.top_message = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(110563371);
        outputSerializedData.writeInt32(this.shortcut_id);
        outputSerializedData.writeString(this.shortcut);
        outputSerializedData.writeInt32(this.top_message);
        outputSerializedData.writeInt32(this.count);
    }
}
