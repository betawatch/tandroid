// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class r1c extends c1c {
    public c1c attached_media;
    public aoc poll;
    public String solution;
    public c1c solution_media;
    public ArrayList<Integer> correct_answers = new ArrayList<>();
    public ArrayList<wcc> solution_entities = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaPoll";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.poll = aoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.correct_answers = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.attached_media = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.solution = inputSerializedData.readString(z);
            this.solution_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.solution_media = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2009448184);
        int flag = TLObject.setFlag(this.flags, 8, this.attached_media != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.solution_media != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.poll.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.correct_answers);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.attached_media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.solution);
            Vector.serialize(outputSerializedData, this.solution_entities);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.solution_media.serializeToStream(outputSerializedData);
        }
    }
}
