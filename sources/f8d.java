// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f8d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String emoji;
    public long emoji_document_id;
    private int flags;
    public int id;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.interestCategory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.emoji = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.emoji_document_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1816553187);
        int flag = TLObject.setFlag(this.flags, 1, this.emoji != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.emoji_document_id != 0);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.emoji);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.emoji_document_id);
        }
    }
}
