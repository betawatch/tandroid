// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u7d extends e2d {
    private int flags;
    public int msg_id;
    public ylc peer;
    public boolean pending;
    public String text;
    public ArrayList<d2d> timestamps;
    public long transcription_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateTranscribedAudio";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pending = TLObject.hasFlag(readInt32, 1);
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.transcription_id = inputSerializedData.readInt64(z);
        this.text = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.timestamps = Vector.deserialize(inputSerializedData, new ffb((byte) 3), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-272964338);
        int flag = TLObject.setFlag(this.flags, 1, this.pending);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.timestamps != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.transcription_id);
        outputSerializedData.writeString(this.text);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.timestamps);
        }
    }
}
