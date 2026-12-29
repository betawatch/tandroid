// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v3c extends TLObject {
    public int audio_source;
    public String endpoint;
    public int flags;
    public boolean paused;
    public ArrayList<w3c> source_groups = new ArrayList<>();

    public static v3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (v3c) TLObject.TLdeserialize("groupCallParticipantVideo", 1735736008 != i ? null : new v3c(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "groupCallParticipantVideo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.paused = TLObject.hasFlag(readInt32, 1);
        this.endpoint = inputSerializedData.readString(z);
        this.source_groups = Vector.deserialize(inputSerializedData, new xrb((byte) 7), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.audio_source = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1735736008);
        int flag = TLObject.setFlag(this.flags, 1, this.paused);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.endpoint);
        Vector.serialize(outputSerializedData, this.source_groups);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.audio_source);
        }
    }
}
