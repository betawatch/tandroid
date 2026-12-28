// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dlc extends TLObject {
    public int flags;
    public clc messages_notify_from;
    public clc poll_votes_notify_from;
    public boolean show_previews;
    public pgc sound;
    public clc stories_notify_from;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "reactionsNotifySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.messages_notify_from = clc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stories_notify_from = clc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.poll_votes_notify_from = clc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.sound = pgc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.show_previews = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1910827608);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.messages_notify_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stories_notify_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.poll_votes_notify_from.serializeToStream(outputSerializedData);
        }
        this.sound.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.show_previews);
    }
}
