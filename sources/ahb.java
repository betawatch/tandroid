// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ahb extends sgb {
    public String address;
    public int flags;
    public String provider;
    public String venue_id;
    public String venue_type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineMessageMediaVenue";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.title = inputSerializedData.readString(z);
        this.address = inputSerializedData.readString(z);
        this.provider = inputSerializedData.readString(z);
        this.venue_id = inputSerializedData.readString(z);
        this.venue_type = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1970903652);
        int flag = TLObject.setFlag(this.flags, 4, this.reply_markup != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.geo.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.venue_id);
        outputSerializedData.writeString(this.venue_type);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
    }
}
