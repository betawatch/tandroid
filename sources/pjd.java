// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pjd extends ojd {
    public boolean can_not_skip;
    public dsb document;
    public ArrayList<wcc> entities;
    private int flags;
    public int id;
    public dsb sticker;
    public String text;
    public String url;
    public String version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.appUpdate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_not_skip = TLObject.hasFlag(readInt32, 1);
        this.id = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readString(z);
        this.text = inputSerializedData.readString(z);
        this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.sticker = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-860107216);
        int flag = TLObject.setFlag(this.flags, 1, this.can_not_skip);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.document != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.url != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.sticker != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.version);
        outputSerializedData.writeString(this.text);
        Vector.serialize(outputSerializedData, this.entities);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.sticker.serializeToStream(outputSerializedData);
        }
    }
}
