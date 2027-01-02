// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hqc extends TLObject {
    public int flags;
    public cqc messages_notify_from;
    public cqc poll_votes_notify_from;
    public boolean show_previews;
    public xhc sound;
    public cqc stories_notify_from;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "reactionsNotifySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.messages_notify_from = cqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stories_notify_from = cqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.poll_votes_notify_from = cqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.sound = xhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.show_previews = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1910827608);
        int flag = TLObject.setFlag(this.flags, 1, this.messages_notify_from != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.stories_notify_from != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.poll_votes_notify_from != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.messages_notify_from.constructor);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.stories_notify_from.constructor);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.poll_votes_notify_from.constructor);
        }
        this.sound.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.show_previews);
    }
}
