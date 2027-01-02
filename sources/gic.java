// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gic extends cic {
    public ylc peer;
    public int top_msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "notifyForumTopic";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_msg_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(577659656);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.top_msg_id);
    }
}
