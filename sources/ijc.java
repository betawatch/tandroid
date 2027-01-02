// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ijc extends oic {
    public String author;
    public long author_photo_id;
    public ArrayList<oic> blocks = new ArrayList<>();
    public int date;
    public String url;
    public long webpage_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockEmbedPost";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.webpage_id = inputSerializedData.readInt64(z);
        this.author_photo_id = inputSerializedData.readInt64(z);
        this.author = inputSerializedData.readString(z);
        this.date = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        this.caption = rkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-229005301);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.webpage_id);
        outputSerializedData.writeInt64(this.author_photo_id);
        outputSerializedData.writeString(this.author);
        outputSerializedData.writeInt32(this.date);
        Vector.serialize(outputSerializedData, this.blocks);
        this.caption.serializeToStream(outputSerializedData);
    }
}
