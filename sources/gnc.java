// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class gnc extends xmc {
    int flags;
    public int start_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phoneCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.p2p_allowed = TLObject.hasFlag(readInt32, 32);
        this.video = TLObject.hasFlag(this.flags, 64);
        this.conference_supported = TLObject.hasFlag(this.flags, 256);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.admin_id = inputSerializedData.readInt64(z);
        this.participant_id = inputSerializedData.readInt64(z);
        this.g_a_or_b = inputSerializedData.readByteArray(z);
        this.key_fingerprint = inputSerializedData.readInt64(z);
        this.protocol = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.connections = Vector.deserialize(inputSerializedData, new tbc((byte) 14), z);
        this.start_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.custom_parameters = vpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(810769141);
        int flag = TLObject.setFlag(this.flags, 32, this.p2p_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.video);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.conference_supported);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.custom_parameters != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.admin_id);
        outputSerializedData.writeInt64(this.participant_id);
        outputSerializedData.writeByteArray(this.g_a_or_b);
        outputSerializedData.writeInt64(this.key_fingerprint);
        this.protocol.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.connections);
        outputSerializedData.writeInt32(this.start_date);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.custom_parameters.serializeToStream(outputSerializedData);
        }
    }
}
