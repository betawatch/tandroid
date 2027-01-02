// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d5e extends TLMethod {
    public boolean delete_history;
    public boolean delete_message;
    private int flags;
    public int msg_id;
    public boolean report_spam;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.blockFromReplies";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(698914348);
        int flag = TLObject.setFlag(this.flags, 1, this.delete_message);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.delete_history);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.report_spam);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
